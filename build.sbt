val scala3Version = "3.8.1"

lazy val scala_client = project
  .in(file("scala-client"))
  .enablePlugins(OpenApiGeneratorPlugin)
  .settings(
    name := "Scala Client",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    openApiInputSpec := "openapi.yaml",
    openApiConfigFile := "config.scala.yaml",
  )

lazy val cpp_client = project
  .in(file("cpp-client"))
  .enablePlugins(OpenApiGeneratorPlugin)
  .settings(
    name := "C++ Client",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    openApiInputSpec := "openapi.yaml",
    openApiConfigFile := "config.cpp.yaml",
  )

lazy val root = project
  .in(file("."))
  .dependsOn(scala_client)
  .settings(
    name := "OpenAPI Tests",
    version := "0.1.0-SNAPSHOT",
    scalaVersion := scala3Version,
    libraryDependencies += "org.scalameta" %% "munit" % "1.0.0" % Test,
  )
