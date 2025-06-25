//utilizez modelul Bridge

abstract class AndGate(protected val impl: AndGateImpl) {
    abstract fun compute(): Boolean   // Metoda abstracta pentru a calcula rezultatul porții
}
