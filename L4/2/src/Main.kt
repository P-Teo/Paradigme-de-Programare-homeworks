
fun main()
{
    val jsonCrawler = Crawler("https://jsonplaceholder.typicode.com/todos/1 ")
    val jsonData = jsonCrawler.processContent("json")
    println("JSON Data: $jsonData")

    val xmlCrawler = Crawler("https://www.w3schools.com/xml/note.xml")
    val xmlData = xmlCrawler.processContent("xml")
    println("XML Data: $xmlData")

    val yamlCrawler = Crawler("https://raw.githubusercontent.com/juanfont/headscale/main/config-example.yaml") // Link pentru YAML
    val yamlData = yamlCrawler.processContent("yaml")
    println("YAML Data: $yamlData")
}
