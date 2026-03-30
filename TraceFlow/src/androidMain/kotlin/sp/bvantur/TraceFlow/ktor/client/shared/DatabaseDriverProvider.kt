package sp.bvantur.TraceFlow.ktor.client.shared

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import sp.bvantur.TraceFlow.db.TraceFlowDB
import sp.bvantur.TraceFlow.ktor.applicationContext
import sp.bvantur.TraceFlow.ktor.core.data.Constants

internal actual object DatabaseDriverProvider {
    internal actual fun createDriver(): SqlDriver = AndroidSqliteDriver(
        TraceFlowDB.Schema,
        applicationContext,
        Constants.DATABASE_NAME
    )
}
