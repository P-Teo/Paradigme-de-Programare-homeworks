// o cerere HTTP POST
class PostRequest(val url: String, val params: Map<String, String>?) {
    val genericReq = GenericRequest(url, params)

    fun postData(): khttp.responses.Response {
        return khttp.post(url, data = params ?: emptyMap<String, String>())
    }

}
