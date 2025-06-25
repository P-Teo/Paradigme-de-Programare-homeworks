fun main() {
    val getReq = GetRequest("https://httpbin.org/get", mapOf("test" to "123"), 10.0) //Construiec un GetRequest //trimit cererea
    val cleanGet = CleanGetRequest(getReq)      //construiesc un CleanGetRequest care modifica get-ul cu control parental.

    val postReq = PostRequest("https://httpbin.org/post", mapOf("data" to "value"))

    val browser = KidsBrowser(cleanGet, postReq)    //Creeaz o instanță a browserului pentru copii folosind proxy-ul GET și cererea POST
    browser.start()
}
