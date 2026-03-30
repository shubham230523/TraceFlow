package sp.bvantur.TraceFlow.ktor.list.data.mapper

import sp.bvantur.TraceFlow.NetworkTrafficDataLocal
import sp.bvantur.TraceFlow.ktor.client.shared.Platform
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getDate
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getDuration
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getHost
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getHostImage
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getMethod
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getMethodWithPath
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getPresentationStatusCode
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getSize
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.getTime
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.isCompleted
import sp.bvantur.TraceFlow.ktor.core.data.utils.extensions.isFromActiveSession
import sp.bvantur.TraceFlow.ktor.list.domain.model.NetworkTrafficListItem

internal object NetworkTrafficDataLocalMapper {
    fun NetworkTrafficDataLocal.toDomainModel(currentSessionTimestamp: Long): NetworkTrafficListItem {
        val statusCode = getPresentationStatusCode()
        return NetworkTrafficListItem(
            id = id,
            statusCode = statusCode.statusCode,
            statusColor = statusCode.statusColor,
            method = getMethod(),
            methodWithPath = getMethodWithPath(),
            host = getHost(),
            hostImage = getHostImage(),
            time = getTime(),
            duration = getDuration(),
            size = getSize(),
            isCompleted = isCompleted(),
            isCurrentSession = isFromActiveSession(currentSessionTimestamp),
            date = getDate(),
            showSslIcon = !Platform.getTargetType().isApple()
        )
    }
}
