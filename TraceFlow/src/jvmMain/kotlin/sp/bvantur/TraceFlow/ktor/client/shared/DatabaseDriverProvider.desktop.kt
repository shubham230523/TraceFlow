package sp.bvantur.TraceFlow.ktor.client.shared

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import sp.bvantur.TraceFlow.db.TraceFlowDB
import sp.bvantur.TraceFlow.ktor.core.data.Constants
import java.io.File

internal actual object DatabaseDriverProvider {
    internal actual fun createDriver(): SqlDriver {
        val databaseFolder = File("build/generated/TraceFlow")
        if (!databaseFolder.exists()) {
            databaseFolder.mkdirs()
        }

        return JdbcSqliteDriver(
            "jdbc:sqlite:build/generated/TraceFlow/${Constants.DATABASE_NAME}",
            schema = TraceFlowDB.Schema
        )
    }
}
