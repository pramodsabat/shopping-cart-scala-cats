package com.siriusxm.example.service

import com.typesafe.config.{Config, ConfigFactory}
import cats.effect.IO

trait ProductService {
  private val config: Config = ConfigFactory.load()
  protected val productUrl: String = config.getString("config.productUrl")

  /**
   * Find product price based on search type
   * @param productName whose details need to be fetched
   * @param searchType  defines the type of search
   * @return product price of type float
   */
  def findProductPrice(productName: String, searchType: String): IO[Float]
}