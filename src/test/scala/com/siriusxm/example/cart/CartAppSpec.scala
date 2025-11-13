package com.siriusxm.example.cart

import com.siriusxm.example.cart.CartApp
import cats.effect.IO

import org.scalatest.freespec.AsyncFreeSpec
import cats.effect.testing.scalatest.AsyncIOSpec
import org.scalatest.matchers.should.Matchers

import com.siriusxm.example.service.ProductService

class CartAppSpec extends AsyncFreeSpec with AsyncIOSpec with Matchers {
  val products = Set(
    "cheerios",
    "cornflakes",
    "frosties",
    "shreddies",
    "weetabix"
  )
  
  "test ProductService.run" - {
    "should run the application successfully" in {
      CartApp.run.attempt.map { result =>
        result shouldBe Right(())
      }
    }
  }

  "test ProductService.runApplication" - {
    "should complete successfully when product info is available" in {
      CartApp.runCart(products).attempt.map { result =>
        result shouldBe Right(())
      }
    }

    "should raise RuntimeException when product info is not available" in {
      CartApp.runCart(Set.empty).attempt.map { result =>
        result should matchPattern {
          case Left(e: RuntimeException) if e.getMessage == "No product info found" =>
        }
      }
    }
  }
}
