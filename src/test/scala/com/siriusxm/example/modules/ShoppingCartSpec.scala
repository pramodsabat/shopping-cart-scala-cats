package com.siriusxm.example.modules

import cats.effect.testing.scalatest.AsyncIOSpec
import org.scalatest.freespec.AsyncFreeSpec
import org.scalatest.matchers.should.Matchers

import com.siriusxm.example.models.{ProductInfo, ShoppingCart}
import com.siriusxm.example.service.CartServiceImpl

class ShoppingCartSpec extends AsyncFreeSpec with AsyncIOSpec with Matchers {
  val cheerios = ProductInfo("cheerios", 1.90f)
  val cornflakes = ProductInfo("cornflakes", 4.70f)
  val frosties = ProductInfo("frosties", 4.80f)

  val items = Map(
    cheerios.title -> (8.43f, 1),
    cornflakes.title -> (2.52f, 2),
    frosties.title -> (4.99f,3)
  )

  "test ShoppingCart" - {
    "should test newCart with empty cart" in {
      for {
        cart <- ShoppingCart.newCart
        entries <- cart.entries.get
      } yield {
        entries shouldBe Map.empty
      }
    }

    "should test addItem with 3 item, price and quantity set" in {
      for {
        cart <- ShoppingCart.newCart
        _ <- CartServiceImpl.addItem(cart.entries, cheerios.title, 1)
        _ <- CartServiceImpl.addItem(cart.entries, cornflakes.title, 2)
        _ <- CartServiceImpl.addItem(cart.entries, frosties.title, 3)
        result <- cart.entries.get
      } yield result shouldBe items
    }
  }
}