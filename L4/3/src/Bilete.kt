class Bilete(private val paymentMethod: PaymentMethod)
{
    fun purchaseTicket(fee: Double): Boolean
    {
        return paymentMethod.pay(fee)
    }
}