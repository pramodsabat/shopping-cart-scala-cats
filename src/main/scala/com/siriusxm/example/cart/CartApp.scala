package com.siriusxm.example.cart

import cats.effect.{IO, IOApp}
import cats.implicits.*
import org.slf4j.{Logger, LoggerFactory}

import com.siriusxm.example.models.SearchType
import com.siriusxm.example.service.ProductServiceImpl

/**
 * The starter object
 */
object CartApp extends IOApp.Simple {
  val logger: Logger = LoggerFactory.getLogger(getClass)
  /**
   * Static set of products a user wanted to add in a cart
   */
  val products = Set(
    "cheerios",
    "cornflakes",
    "frosties",
    "shreddies",
    "weetabix"
  )

  /**
   * @param products refers to product added in the cart
   * @return product and price key-value pair (product -> price) or throw exception when failed
   */
  private def getProductInfo(products: Set[String]): IO[Map[String, Float]] = {
    if(products.isEmpty)
      IO.raiseError(new RuntimeException("No products selected"))
    else
    products.toList.traverse { product =>
        ProductServiceImpl.findProductPrice(product, SearchType.NAME).map(price => product -> price)
      }.map(_.toMap)
  }

  /**
   * Run the cart service
   * @param products refers to product added in the cart
   * @return success when received product information or failure when no product found
   */
  def runCart(products: Set[String]): IO[Unit] = {
    getProductInfo(products).attempt.flatMap {
      case Left(value) => IO.raiseError(new RuntimeException("No product info found"))
      case Right(productInfo) =>
        logger.info(s"Product Info - $products and output - $productInfo")
        IO.pure(productInfo.mkString(" | "))
    }
  }

  /**
   * Starter function to run
    * @return
   */
  def run: IO[Unit] = {
    logger.info(s"products - $products")
    runCart(products)
  }
}