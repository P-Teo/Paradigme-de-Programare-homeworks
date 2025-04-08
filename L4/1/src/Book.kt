class Book(private val data: Content)
{
    fun getName(): String
    {
        return data.getName()
    }
    fun getAuthor(): String
    {
        return data.getAuthor()
    }
    fun getPublisher(): String
    {
        return data.getPublisher()
    }
    fun getContent(): String
    {
        return data.getText()
    }
    fun getPrice(): Double  //2
    {
        return data.getPrice()
    }
    fun hasAuthor(author: String): Boolean
    {
        return data.getAuthor() == author
    }
    fun hasTitle(title: String): Boolean
    {
        return data.getName() == title
    }
    fun isPublishedBy(publisher: String): Boolean
    {
        return data.getPublisher() == publisher
    }
    fun isPriceEqualTo(price: Double): Boolean //2
    {
        return data.getPrice() == price
    }
    override fun toString(): String
    {
        return "${data.getName()} scrisa de ${data.getAuthor()}, publicata de ${data.getPublisher()}, price: ${data.getPrice()}"
    }

}