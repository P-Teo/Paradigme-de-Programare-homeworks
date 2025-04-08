fun main() {
    //1
    //am adaugat interfata bookprinter pentru a avea principiul separarii interfetelor
    //avem principiul dependentei inverse pt ca libraryprinter depinde de bookprinter nu de book

    //2
    //
    val content1 = Content("Andrei", "text1", "iarna", "bookzone",10.53)
    val content2 = Content("Mihai", "text2", "vara", "litera",24.99)
    val content3 = Content("Ion", "text3", "toamna", "bookzone",34.53)
    val content4 = Content("Ana", "text4", "primavara", "bookzone",45.74)
    val content5 = Content("Mihai", "text5", "luni", "polirom",15.65)
    val content6 = Content("Andrei", "text6", "joi", "libris", 8.18)
    content3.setAuthor("Mihai")
    content3.setPrice(14.99)


    val book1 = Book(content1)
    val book2 = Book(content2)
    val book3 = Book(content3)
    val book4 = Book(content4)
    val book5 = Book(content5)
    val book6 = Book(content6)




    val library = Library()
    library.addBook(book1)
    library.addBook(book2)
    library.addBook(book3)
    library.addBook(book4)
    library.addBook(book5)
    library.addBook(book6)

    val printer: BookPrinter = LibraryPrinter()
    printer.printBooksRaw(library.getBooks())


    println("\ncarti scrise de Mihai:")
    printer.printBooksRaw(library.findAllByAuthor("Mihai"))
}
