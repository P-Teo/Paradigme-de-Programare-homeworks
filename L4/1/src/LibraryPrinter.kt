class LibraryPrinter : BookPrinter
{
    override fun printBooksRaw(books: Set<Book>)
    {
        books.forEach { println(it) }
    }
    override fun printHTML(books: Set<Book>)
    {
        println("<html><body>")
        books.forEach { println("<p>${it}</p>") }
        println("</body></html>")
    }
    override fun printJSON(books: Set<Book>)
    {
        println(books.joinToString(prefix = "[", postfix = "]", separator = ",") { "{\"name\": \"${it.getName()}\", \"author\": \"${it.getAuthor()}\", \"publisher\": \"${it.getPublisher()}\", \"price\": ${it.getPrice()}}" })
    }
}