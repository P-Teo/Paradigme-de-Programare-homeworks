
//interfață simplă cu cereri GET și POST
//Facade
class KidsBrowser(
    private val cleanGet: CleanGetRequest, // primesc o cerere GET protejată prin CleanGetRequest
    private val postReq: PostRequest?    //// primesc opțional o cerere POST
) {
    fun start() {
        println("Starting KidsBrowser...")

        try {
            val response = cleanGet.getResponse()       ///fac cererea GET prin proxy-ul CleanGetRequest
            println("GET Response: ${response.text}")       //// Dacă cererea GET a avut succes, scriu răspunsul
        } catch (e: Exception) {
            println("Error during GET: ${e.message}")
        }

        postReq?.let {  //verific daca exista cererea post
            val response = it.postData() // trimit datele prin POST
            println("POST Response: ${response.text}")  //scriu raspunsul
        }
    }
}
