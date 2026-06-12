package cz.cvut.fit.sevcivo2.and_semestral_project.core.data.api

class HttpException(statusCode: Int, bodyAsText: String) : Exception() {

  override val message = "statusCode=$statusCode, bodyAsText=$bodyAsText"
}
