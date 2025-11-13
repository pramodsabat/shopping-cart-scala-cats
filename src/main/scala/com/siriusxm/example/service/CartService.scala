package com.siriusxm.example.service

import cats.effect.{IO, Ref}

trait CartService {
  protected val TAX_RATE = 0.125d // Tax payable, charged at 12.5% on the subtotal
  protected val DECIMAL_SCALE = 2 // Money rounded to 2 decimal places
  protected val RoundingMode: BigDecimal.RoundingMode.Value = BigDecimal.RoundingMode.UP

  type Entries = Map[String, (Float, Int)] // Cart holding all products

  /**
   * Add item by product name & quantity
   * @param data     refers to the cart where products are added
   * @param name     refers to the name/title of the product
   * @param quantity refers to number of products in the cart
   * @return
   */
  def addItem(data: Ref[IO, Entries], name: String, quantity: Int): IO[Unit]

  /**
   * Calculate number of items in the cart (Repeated items are ignored)
   * @param data refers to the cart where products are added
   * @return total items count
   */
  def itemCount(data: Ref[IO, Entries]): IO[Int]

  /**
   * Calculate number of line items in the cart
   * @param data refers to the cart where products are added
   * @return total items
   */
  def itemLineCount(data: Ref[IO, Entries]): IO[Int]

  /**
   * Calculate subtotal of products in the cart
   * @param data refers to the cart where products are added
   * @return
   */
  def subtotal(data: Ref[IO, Entries]): IO[BigDecimal]

  /**
   * Calculate the total tax payable
   * @param data refers to the cart where products are added
   * @return
   */
  def taxPayable(data: Ref[IO, Entries]): IO[BigDecimal]

  /**
   * Total Payable amount including all charges
   * @param data refers to the cart where products are added
   * @return
   */
  def totalPayable(data: Ref[IO, Entries]): IO[BigDecimal]
}