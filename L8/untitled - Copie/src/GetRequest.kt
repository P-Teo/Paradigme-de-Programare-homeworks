// o cerere HTTP GET
class GetRequest(val url: String, val params: Map<String, String>?, val timeout: Double) : HTTPGet {
    val genericReq = GenericRequest(url, params)

    override fun getResponse(): khttp.responses.Response {
        return khttp.get(url, params = params ?: mapOf(), timeout = timeout)
    }
}
