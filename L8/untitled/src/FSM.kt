
// cele 3 stări ale unui automat finit de stări (FSM)
sealed class FSMState {
    object Waiting : FSMState()
    object Evaluating : FSMState()
    object Done : FSMState()
}

//automat finit de stări
class FSM {
    var state: FSMState = FSMState.Waiting //stare curenta

    //trec la urm. stare
    fun next(): FSMState {
        state = when (state) {
            is FSMState.Waiting -> {
                println("Stare: Waiting -> Evaluating")
                FSMState.Evaluating
            }
            is FSMState.Evaluating -> {
                println("Stare: Evaluating -> Done")
                FSMState.Done
            }
            is FSMState.Done -> {
                println("Stare: Done -> Waiting")
                FSMState.Waiting
            }
        }
        return state
    }
}
