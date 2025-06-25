//un Proxy care controlează accesul la URL-uri

class CleanGetRequest(private val getRequest: GetRequest) : HTTPGet {
    private val parentalControlDisallow = listOf("facebook.com", "reddit.com") //listă de site-uri blocate

    override fun getResponse(): khttp.responses.Response {
        for (site in parentalControlDisallow) {
            if (getRequest.url.contains(site)) { //verific dacă URL-ul conține vreun site blocat
                throw Exception("Access to $site is restricted!")
            }
        }
        return getRequest.getResponse() //redirecționez cererea către GetRequest
    }
}
