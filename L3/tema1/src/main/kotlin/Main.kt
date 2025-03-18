import org.jsoup.Jsoup
import org.jsoup.nodes.Document

//ADT
data class RSSFeed(
    val title: String,
    val link: String,
    val description: String,
    val pubDate: String?,
    val items: List<RSSItem>
)

data class RSSItem(
    val title: String,
    val link: String,
    val description: String
)

fun main() {
    val url = "http://rss.cnn.com/rss/edition.rss"
    try {
        val doc = Jsoup.connect(url).get() //descarcam continutul rss ului
        val channel = doc.selectFirst("channel")

        //extragem datele pt rssfeed
        val title = channel?.selectFirst("title")?.text() ?: "N/A"
        val link = channel?.selectFirst("link")?.text() ?: "N/A"
        val description = channel?.selectFirst("description")?.text() ?: "N/A"
        val pubDate = channel?.selectFirst("pubDate")?.text()

        //extragem item-urile
        val items = channel?.select("item")?.map {
            RSSItem(
                it.selectFirst("title")?.text() ?: "No title",
                it.selectFirst("link")?.text() ?: "No link",
                it.selectFirst("description")?.text() ?: "No description"
            )
        } ?: emptyList()

        //construiesc un rssfeed cu datele extrase
        val feed = RSSFeed(title, link, description, pubDate, items)

        //afisez datele despre rssfeed
        println("Feed: ${feed.title}")
        println("Link: ${feed.link}")
        println("Description: ${feed.description}")
        println("Published: ${feed.pubDate}")

        //afisez titlul si link-ul fiecarui item
        feed.items.forEach {
            println("\nItem: ${it.title}")
            println("Link: ${it.link}")
        }
    }
    catch (e: Exception)
    {
        println("Error fetching RSS feed: ${e.message}")
    }
}



