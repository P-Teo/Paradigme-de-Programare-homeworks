class CashPayment(private var availableAmount: Double) : PaymentMethod
{
    override fun pay(fee: Double): Boolean
    {
        return if (availableAmount >= fee)
        {
            availableAmount -= fee
            println("plată numerar: $fee")
            true
        }
        else
        {
            println("Fonduri insuficiente - numerar")
            false
        }
    }

    fun getAvailableAmount(): Double
    {
        return availableAmount
    }
}