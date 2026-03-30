package sp.bvantur.TraceFlow.ktor.list.presentation

import androidx.compose.ui.text.input.TextFieldValue
import sp.bvantur.TraceFlow.ktor.client.shared.Platform
import sp.bvantur.TraceFlow.ktor.core.presentation.ViewState
import sp.bvantur.TraceFlow.ktor.list.domain.usecase.GroupedNetworkTrafficData

internal data class KtorListViewState(
    val items: GroupedNetworkTrafficData = emptyMap(),
    val suggestions: Set<String> = emptySet(),
    val queriedItems: GroupedNetworkTrafficData = emptyMap(),
    val retentionPolicyText: String = "",
    val isSearching: Boolean = false,
    val searchQuery: TextFieldValue = TextFieldValue(""),
    val showNavigationBackAction: Boolean = !Platform.getTargetType().isDesktop()
) : ViewState
