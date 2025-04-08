import org.jsoup.Jsoup
class XmlParser : Parser {
    override fun parse(text: String): Map<String, Any> {
        val doc = Jsoup.parse(text, "", org.jsoup.parser.Parser.xmlParser())
        return doc.allElements.associate { it.tagName() to it.text() }
    }
}