fun main()
{

    val bankAccount = BankAccount(400.00, "1234-5678-9876", "12/25", 123, "matei")
    val cardPayment = CardPayment(bankAccount)
    val cashPayment = CashPayment(100.00)

    val bilet_cumparat_cu_card= Bilete(cardPayment)
    val bilet_cumparat_cu_cash = Bilete(cashPayment)

    bilet_cumparat_cu_card.purchaseTicket(125.00)
    bilet_cumparat_cu_cash.purchaseTicket(55.00)
    System.out.println(bankAccount.availableAmount)
    System.out.println(cashPayment.getAvailableAmount())


    //Principiul Responsabilității Unice : fiecare clasă are cate o singură responsabilitate
    //Principiul Închis/Deschis : se poate adauga o alta metoda de plata fara modificarea  codului
    //Principiul Dependenței Inverse: Bilete depinde de PaymentMethod, nu de implementările sale CardPayment si CashPayment
}