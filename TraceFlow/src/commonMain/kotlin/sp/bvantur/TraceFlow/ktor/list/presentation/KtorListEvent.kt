package sp.bvantur.TraceFlow.ktor.list.presentation

import sp.bvantur.TraceFlow.ktor.core.presentation.SingleEvent

internal sealed interface KtorListEvent : SingleEvent {
    data class ToNetworkDetails(val id: Long) : KtorListEvent
    data object MoveFocusOnSearch : KtorListEvent
    data object RemoveFocusFromSearch : KtorListEvent
}
