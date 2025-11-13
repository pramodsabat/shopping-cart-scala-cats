package com.siriusxm.example.models

import io.circe.Decoder
import io.circe.generic.semiauto._

case class ProductInfo(title: String, price: Float)

object ProductInfo {
  /**
   * Used for converting case class to json
   * @return json string
   */
  implicit val decoder: Decoder[ProductInfo] = deriveDecoder[ProductInfo]
}


