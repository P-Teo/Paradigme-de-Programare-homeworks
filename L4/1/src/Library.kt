class Library
{
    private val books: MutableSet<Book> = mutableSetOf()

    fun getBooks(): Set<Book>
    {
        return books
    }
    fun addBook(book: Book)
    {
        books.add(book)
    }
    fun findAllByAuthor(author: String): Set<Book>
    {
        return books.filter { it.hasAuthor(author) }.toSet()
    }
    fun findAllByName(name: String): Set<Book>
    {
        return books.filter { it.hasTitle(name) }.toSet()
    }
    fun findAllByPublisher(publisher: String): Set<Book>
    {
        return books.filter { it.isPublishedBy(publisher) }.toSet()
    }
    fun findAllByPrice(price: Double): Set<Book>  //2
    {
        return books.filter { it.isPriceEqualTo(price) }.toSet()
    }
}