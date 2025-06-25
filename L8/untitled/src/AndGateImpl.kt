
//utilizez modelul Bridge
interface AndGateImpl {
    fun evaluate(inputs: List<Boolean>): Boolean // returnează rezultatul porții logice
}

//o poartă AND
class BasicAndImpl : AndGateImpl {
    override fun evaluate(inputs: List<Boolean>): Boolean {
        return inputs.all { it } //verific daca toate sunt true
    }
}

