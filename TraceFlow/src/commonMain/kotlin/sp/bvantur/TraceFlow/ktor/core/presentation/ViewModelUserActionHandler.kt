package sp.bvantur.TraceFlow.ktor.core.presentation

internal interface ViewModelUserActionHandler<Action : UserAction> {
    fun onUserAction(userAction: Action)
}
