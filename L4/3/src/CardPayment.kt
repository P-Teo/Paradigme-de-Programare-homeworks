class CardPayment(private val bankAccount: BankAccount) : PaymentMethod
{
    override fun pay(fee: Double): Boolean
    {
        return if (bankAccount.availableAmount >= fee)
        {
            bankAccount.availableAmount -= fee
            println("plată card: $fee")
            true
        }
        else
        {
            println("Fonduri insuficiente - card")
            false
        }
    }
}