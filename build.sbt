ThisBuild / organization := "com.example"
ThisBuild / scalaVersion := "3.7.2"
ThisBuild / libraryDependencySchemes += "org.scala-lang.modules" %% "scala-xml" % VersionScheme.Always

val version = new {
  val cat = "3.6.3"
  val logback = "1.5.19"
  val config = "1.4.4"
  val sttp = "4.0.11"
  val http4sVersion = "0.23.23"
  val jsonCircle = "0.14.5"
  val scalatest = "1.7.0"
}

lazy val root = (project in file(".")).settings(
  name := "shopping-cart-scala-cats",

  // Other dependent library
  libraryDependencies ++= Seq(
    "ch.qos.logback" % "logback-classic" % version.logback,
    "org.typelevel" %% "cats-effect" % version.cat,
    "com.typesafe" % "config" % version.config,
    "org.http4s" %% "http4s-ember-client" % version.http4sVersion,
    "org.http4s" %% "http4s-ember-server" % version.http4sVersion,
    "com.softwaremill.sttp.client4" %% "core" % version.sttp,
    "com.softwaremill.sttp.client4" %% "circe" % version.sttp,
    "com.softwaremill.sttp.client4" %% "http4s-backend" % version.sttp,
    "io.circe"   %% "circe-core"          % version.jsonCircle,
    "io.circe"   %% "circe-generic"       % version.jsonCircle,
    "io.circe"   %% "circe-parser"        % version.jsonCircle
  ),

  // Test scope
  libraryDependencies ++= Seq(
    "org.typelevel" %% "cats-effect-testing-scalatest" % version.scalatest % Test,
    "org.scalatest" %% "scalatest" % "3.2.19" % Test
  ),
  testFrameworks += new TestFramework("zio.test.sbt.ZTestFramework")
)