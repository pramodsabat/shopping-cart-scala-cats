package com.siriusxm.example.service

import cats.effect.IO
import sttp.client4.{Request, ResponseException, UriContext, basicRequest}
import sttp.client4.circe.asJson
import sttp.client4.http4s.Http4sBackend

import com.siriusxm.example.models.{ProductInfo, SearchType}
import org.slf4j.{Logger, LoggerFactory}

/**
 * Implementation class to handle all product related services
 */
object ProductServiceImpl extends ProductService {
  val logger: Logger = LoggerFactory.getLogger(getClass)
  val DEFAULT_PRICE = 0f

  /**
   * Create the client once and keep alive
   */

  def findProductPrice(productName: String, searchType: String): IO[Float] = {
    if (productName == null || productName.isEmpty)
      logger.error("ProductName must be non-empty String")
      IO.raiseError(new IllegalArgumentException("ProductName must be non-empty String"))
    else
      searchType match {
        case SearchType.NAME =>
          val request: Request[Either[ResponseException[String], ProductInfo]] = basicRequest
            .get(uri"$productUrl/${productName.toLowerCase}.json")
            .response(asJson[ProductInfo])

          findProductPriceByName(request)
        case _ =>
          logger.error("No search type defined")
          IO.raiseError(new IllegalArgumentException("No search type defined"))
      }
  }

  /**
   * Find the product price based on the name
   * @param request with the body which need to be sent
   * @return product price or throw exception if not found
   */
  private def findProductPriceByName(request: Request[Either[ResponseException[String], ProductInfo]]): IO[Float] = {
    Http4sBackend.usingDefaultEmberClientBuilder[IO]().use { backend =>
      request.send(backend).flatMap { response =>
        response.body match {
          case Right(productInfo) =>
            IO(logger.info(s"Request URL - ${request.uri}, Response Code - ${response.code.code}"))
              *> IO.pure(productInfo.price)
          case Left(error) =>
            IO(logger.error(s"Unexpected status: $error"))
              *> IO.pure(DEFAULT_PRICE)
        }
      }
    }.handleErrorWith {
      case _: java.nio.channels.ClosedChannelException => IO.pure(DEFAULT_PRICE)
      case other =>
        IO(logger.error(s"Unexpected error: $other")) *> IO.pure(DEFAULT_PRICE)
    }
  }
}