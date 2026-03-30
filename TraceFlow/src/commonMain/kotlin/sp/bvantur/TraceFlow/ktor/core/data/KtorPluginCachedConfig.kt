package sp.bvantur.TraceFlow.ktor.core.data

import sp.bvantur.TraceFlow.ktor.DataRetentionPolicy

internal class KtorPluginCachedConfig(
    var currentSessionTimeStamp: Long = 0,
    var retentionPolicy: DataRetentionPolicy? = null
)
