package com.siriusxm.example.service

import cats.effect.testing.scalatest.AsyncIOSpec
import org.scalatest.freespec.AsyncFreeSpec
import org.scalatest.matchers.should.Matchers

import com.siriusxm.example.models.{ProductInfo, ShoppingCart}

class CartServiceImplSpec extends AsyncFreeSpec with AsyncIOSpec with Matchers {
  val cornflakes = ProductInfo("cornflakes", 4.70f)
  val frosties = ProductInfo("frosties", 4.80f)
  val weetabix = ProductInfo("weetabix", 5.80f)

  "test CartServiceImpl" - {
    /*"test addItem, add 2 × cornflakes @ 2.52 each,\n" +
      "add 1 × weetabix @ 9.98 each,\n" +
      "subtotal = 15.02,\n" +
      "tax = 1.88,\n" +
      "total = 16.90,\n" +
      "total No. of items in cart = 3 (2 + 1),\n" +
      "total No. of products in cart = 2"*/
    "should correctly calculate totals after adding products" in {
      for {
        cart <- ShoppingCart.newCart
        _ <- CartServiceImpl.addItem(cart.entries, cornflakes.title, 2)
        _ <- CartServiceImpl.addItem(cart.entries, weetabix.title, 1)
        itemCount <- CartServiceImpl.itemCount(cart.entries)
        itemLineCount <- CartServiceImpl.itemLineCount(cart.entries)
        subtotal <- CartServiceImpl.subtotal(cart.entries)
        tax <- CartServiceImpl.taxPayable(cart.entries)
        total <- CartServiceImpl.totalPayable(cart.entries)
      } yield {
        (itemCount, itemLineCount, subtotal, tax, total) shouldBe
          ((3, 2, BigDecimal(15.02), BigDecimal(1.88), BigDecimal(16.90)))
      }
    }

    "should correctly calculate totals after adding new products" in {
      for {
        cart <- ShoppingCart.newCart
        _ <- CartServiceImpl.addItem(cart.entries, cornflakes.title, 2)
        _ <- CartServiceImpl.addItem(cart.entries, cornflakes.title, 2)
        _ <- CartServiceImpl.addItem(cart.entries, frosties.title, 2)
        itemCount <- CartServiceImpl.itemCount(cart.entries)
        itemLineCount <- CartServiceImpl.itemLineCount(cart.entries)
        subtotal <- CartServiceImpl.subtotal(cart.entries)
        tax <- CartServiceImpl.taxPayable(cart.entries)
        total <- CartServiceImpl.totalPayable(cart.entries)
      } yield {
        (itemCount, itemLineCount, subtotal, tax, total) shouldBe
          ((6, 2, BigDecimal(20.06), BigDecimal(2.51), BigDecimal(22.57)))
      }
    }
  }
}