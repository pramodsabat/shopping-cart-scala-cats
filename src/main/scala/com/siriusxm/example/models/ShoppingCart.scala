package com.siriusxm.example.models

import cats.effect.{IO, Ref}
import com.siriusxm.example.service.CartServiceImpl.Entries

/**
 * Shopping cart class holding the items in the entity reference
 * @param entries refers to the cart
 */
class ShoppingCart (val entries: Ref[IO, Entries])

object ShoppingCart {
  /**
   * Create instance of shopping cart
   * @return new cart instance
   */
  def newCart: IO[ShoppingCart] = Ref[IO].of(Map.empty).map(new ShoppingCart(_)) 
}