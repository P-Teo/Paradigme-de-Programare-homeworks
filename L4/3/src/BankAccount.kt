class BankAccount(
    var availableAmount: Double,
    val cardNumber: String,
    val expirationDate: String,
    val cvvCode: Int,
    val userName: String
)
{
    fun updateAmount(value: Double): Boolean
    {
        if (availableAmount + value >= 0)
        {
            availableAmount += value
            return true
        }
        return false
    }
}