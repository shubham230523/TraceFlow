package testutils.mocks

import sp.bvantur.TraceFlow.ktor.client.data.SystemLogger

class TestSystemLogger : SystemLogger {
    val loggedMessages = mutableListOf<String>()

    override fun log(message: String) {
        loggedMessages.add(message)
    }
}
