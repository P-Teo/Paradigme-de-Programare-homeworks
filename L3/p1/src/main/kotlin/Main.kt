class Birth(val year: Int, val Month: Int, val Day: Int){
    override fun toString() : String{
        return "($Day.$Month.$year)"
    }
}

class Contact(val Name: String, var Phone: String, val BirthDate: Birth){
    fun Print() {
        println("Name: $Name, Mobile: $Phone, Date: $BirthDate")
    }
}
fun cautare(agenda: List<Contact>, query: String)
{
    val rez=agenda.filter{it.Name.contains(query,ignoreCase=true)||it.Phone.contains(query)}
    if(rez.isEmpty())
    {
        println("nu se gaseste contactul")
    }
    else
    {
        println("contactul este gasit")
        for (persoana in rez){
            persoana.Print()
        }
    }
}
fun actualizare(agenda: MutableList<Contact>, name: String, newPhone: String) {
    val contact = agenda.find { it.Name.equals(name, ignoreCase = true) }

    if (contact != null)
    {
        println("☎Nr. vechi: ${contact.Phone} si Nr. nou: $newPhone")
        contact.Phone = newPhone
    } else
    {
        println("'$name' nu a fost găsit")
    }
}

fun main(args : Array<String>){
    val agenda = mutableListOf<Contact>()

    agenda.add(Contact("Mihai", "0744321987", Birth(1900, 11, 25)))
    agenda += Contact("George", "0761332100", Birth(2002, 3, 14))
    agenda += Contact("Liviu" , "0231450211", Birth(1999, 7, 30))
    agenda += Contact("Popescu", "0211342787", Birth(1955, 5, 12))
    for (persoana in agenda){
        persoana.Print()
    }
    println("Agenda dupa eliminare contact [George]:")
    agenda.removeAt(1)
    for (persoana in agenda){
        persoana.Print()
    }
    agenda.remove(Contact("Liviu" , "0231450211", Birth(1999, 7, 30)))
    println("Agenda dupa eliminare contact [Liviu]:")
    agenda.removeAt(1)
    for (persoana in agenda){
        persoana.Print()
    }


    //1
    println("ce nume sau nr. de telefon se cauta: ")
    val query=readLine()?:""     //citim si verificam sa nu fie null
    cautare(agenda,query)


    //2
    println("\n a cui nr de tel se actualizeaza:")
    val name = readLine() ?: ""
    println("noul nr de tel este: ")
    val newPhone = readLine() ?: ""
    actualizare(agenda, name, newPhone)
    for (persoana in agenda){
        persoana.Print()
    }

}

