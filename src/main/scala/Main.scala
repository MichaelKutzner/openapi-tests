import org.openapitools.client.model.A

@main def hello(): Unit =
  val minimal = A(id = 1, requiredString = "A")
  val full = A(
    id = 2,
    requiredString = "B",
    stringWithDefault = Some("BB"),
    stringWithoutDefault = Some("CCC"),
  )
  println(s"Minimal A: ${minimal}")
  println(s"Full A: ${full}")
