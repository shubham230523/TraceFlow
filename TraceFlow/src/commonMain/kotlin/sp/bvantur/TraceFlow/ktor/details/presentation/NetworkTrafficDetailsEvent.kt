package sp.bvantur.TraceFlow.ktor.details.presentation

import sp.bvantur.TraceFlow.ktor.core.presentation.SingleEvent

internal sealed interface NetworkTrafficDetailsEvent : SingleEvent {
    data object MoveFocusOnSearch : NetworkTrafficDetailsEvent
    data object RemoveFocusFromSearch : NetworkTrafficDetailsEvent
    data object OnNavigateBack : NetworkTrafficDetailsEvent
}
