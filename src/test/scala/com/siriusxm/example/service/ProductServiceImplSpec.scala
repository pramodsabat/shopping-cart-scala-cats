package com.siriusxm.example.service

import cats.implicits._

import cats.effect.testing.scalatest.AsyncIOSpec
import org.scalatest.freespec.AsyncFreeSpec
import org.scalatest.matchers.should.Matchers
import com.siriusxm.example.models.{ProductInfo, SearchType}

class ProductServiceImplSpec extends AsyncFreeSpec with AsyncIOSpec with Matchers {
  val DEFAULT_VALUE = 0f
  val cornflakes = ProductInfo("cornflakes", 2.52)
  val frosties = ProductInfo("frosties", 4.80f)
  val weetabix = ProductInfo("weetabix", 5.80f)
  val cheerios = ProductInfo("cheerios", 2.80f)
  val shreddies = ProductInfo("shreddies", 1.80f)
  val invalidProduct = ProductInfo("shreddies", 1.80f)

  val validProducts = Set(cheerios.title, cornflakes.title, frosties.title, shreddies.title, weetabix.title)

  "test ProductService.findProductPrice" - {
    "should raise IllegalArgumentException when product info is not available" in {
      ProductServiceImpl.findProductPrice(null, SearchType.NAME).attempt.map { result =>
        result should matchPattern {
          case Left(e: IllegalArgumentException) if e.getMessage == "ProductName must be non-empty String" =>
        }
      }
    }

    "should raise IllegalArgumentException when a valid search type is not provided" in {
      ProductServiceImpl.findProductPrice(cornflakes.title, "").attempt.map { result =>
        result should matchPattern {
          case Left(e: IllegalArgumentException) if e.getMessage == "No search type defined" =>
        }
      }
    }

    "should return 0f for in-valid product from the API call" in {
      val invalidProducts = ProductInfo("tomato", 2.52)
      ProductServiceImpl.findProductPrice(invalidProducts.title, SearchType.NAME).attempt.map { result =>
        result.toOption.get shouldBe DEFAULT_VALUE
      }
    }

    "should return price > 0f for valid product from the API call" in {
      validProducts.toList.traverse_ { product =>
        ProductServiceImpl.findProductPrice(cornflakes.title, SearchType.NAME).attempt.map { result =>
          result.toOption.get should be > DEFAULT_VALUE
        }
      }
    }
  }
}