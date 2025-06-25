class AndGateBuilder {
    private val inputs = mutableListOf<Boolean>() // Lista de intrari
    private val fsm = FSM()

    fun addInput(input: Boolean): AndGateBuilder {
        inputs.add(input)
        return this
    }


    // Construiesc poarta AND
    fun build(): AndGate {
        return object : AndGate(BasicAndImpl()) {
            override fun compute(): Boolean {
                fsm.next() // Waiting -> Evaluating
                println("Intrari: $inputs")
                val result = impl.evaluate(inputs) // evaluez and -ul
                println("Rezultat: $result")
                fsm.next() // Evaluating -> Done
                return result
            }
        }
    }
}
