package sp.bvantur.TraceFlow.ktor.client.shared

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import sp.bvantur.TraceFlow.db.TraceFlowDB
import sp.bvantur.TraceFlow.ktor.core.data.Constants

internal actual object DatabaseDriverProvider {
    internal actual fun createDriver(): SqlDriver = NativeSqliteDriver(TraceFlowDB.Schema, Constants.DATABASE_NAME)
}
