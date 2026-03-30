package sp.bvantur.TraceFlow.ktor.client.data

import sp.bvantur.TraceFlow.ktor.LogLevel
import sp.bvantur.TraceFlow.ktor.client.domain.model.NetworkTraffic
import testutils.extensions.toEntry
import testutils.mocks.TestSystemLogger
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class TraceFlowNetworkTrafficLoggerTest {

    private val systemLogger = TestSystemLogger()

    private lateinit var TraceFlowLogger: TraceFlowNetworkTrafficLogger

    private val networkTraffic = NetworkTraffic(
        id = 1,
        sessionId = 1,
        method = "GET",
        url = "https://example.com",
        host = "example.com",
        path = "/path",
        protocol = "HTTP/1.1",
        requestTimestamp = 1234567890,
        requestHeaders = setOf(
            "Header1" to listOf("value1", "value2"),
            "Header2" to listOf("value3", "value4"),
            "Header3" to listOf("value5", "value6")
        ).map { it.toEntry() }.toSet(),
        requestPayload = "Request Payload",
        requestContentType = "application/json",
        requestPayloadSize = 1024,
        requestHeadersSize = 512,
        responseTimestamp = 1234567890,
        responseStatus = 200,
        responseStatusDescription = "OK",
        responseHeaders = setOf(
            "Header1" to listOf("value1", "value2"),
            "Header2" to listOf("value3", "value4"),
            "Header3" to listOf("value5", "value6")
        ).map { it.toEntry() }.toSet(),
        responsePayload = "Response Payload",
        responseContentType = "application/json",
        responsePayloadSize = 2048,
        responseHeadersSize = 1024,
        tookDurationInMs = 1000
    )

    @BeforeTest
    fun setup() {
        TraceFlowLogger = TraceFlowNetworkTrafficLogger(systemLogger)
    }

    @Test
    fun `GIVEN LogLevel None is set WHEN logRequest is called THEN nothing is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.None)
        TraceFlowLogger.logRequest(networkTraffic)

        assertTrue(systemLogger.loggedMessages.isEmpty())
    }

    @Test
    fun `GIVEN LogLevel Info is set WHEN logRequest is called THEN only Info data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Info)
        TraceFlowLogger.logRequest(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: REQUEST: https://example.com\n" +
                "[TraceFlowHttpClient]: METHOD: GET",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel Headers is set WHEN logRequest is called THEN only Info and Headers data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Headers)
        TraceFlowLogger.logRequest(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: REQUEST: https://example.com\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: HEADERS\n" +
                "[TraceFlowHttpClient]: Header1:[value1, value2]\n" +
                "[TraceFlowHttpClient]: Header2:[value3, value4]\n" +
                "[TraceFlowHttpClient]: Header3:[value5, value6]",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel Body is set WHEN logRequest is called THEN only Info and Body data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Body)
        TraceFlowLogger.logRequest(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: REQUEST: https://example.com\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: BODY Content-Type: application/json\n" +
                "[TraceFlowHttpClient]: BODY START\n" +
                "[TraceFlowHttpClient]: Request Payload\n" +
                "[TraceFlowHttpClient]: BODY END",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel All is set WHEN logRequest is called THEN all the data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.All)
        TraceFlowLogger.logRequest(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: REQUEST: https://example.com\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: HEADERS\n" +
                "[TraceFlowHttpClient]: Header1:[value1, value2]\n" +
                "[TraceFlowHttpClient]: Header2:[value3, value4]\n" +
                "[TraceFlowHttpClient]: Header3:[value5, value6]\n" +
                "\n" +
                "[TraceFlowHttpClient]: BODY Content-Type: application/json\n" +
                "[TraceFlowHttpClient]: BODY START\n" +
                "[TraceFlowHttpClient]: Request Payload\n" +
                "[TraceFlowHttpClient]: BODY END",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel None is set WHEN logResponse is called THEN nothing is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.None)
        TraceFlowLogger.logResponse(networkTraffic)

        assertTrue(systemLogger.loggedMessages.isEmpty())
    }

    @Test
    fun `GIVEN LogLevel Info is set WHEN logResponse is called THEN only Info data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Info)
        TraceFlowLogger.logResponse(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: RESPONSE: 200\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: FROM: https://example.com",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel Headers is set WHEN logResponse is called THEN only Info and Headers data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Headers)
        TraceFlowLogger.logResponse(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: RESPONSE: 200\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: FROM: https://example.com\n" +
                "[TraceFlowHttpClient]: HEADERS\n" +
                "[TraceFlowHttpClient]: Header1:[value1, value2]\n" +
                "[TraceFlowHttpClient]: Header2:[value3, value4]\n" +
                "[TraceFlowHttpClient]: Header3:[value5, value6]",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel Body is set WHEN logResponse is called THEN only Info and Body data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.Body)
        TraceFlowLogger.logResponse(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: RESPONSE: 200\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: FROM: https://example.com\n" +
                "[TraceFlowHttpClient]: BODY Content-Type: application/json\n" +
                "[TraceFlowHttpClient]: BODY START\n" +
                "[TraceFlowHttpClient]: Response Payload\n" +
                "[TraceFlowHttpClient]: BODY END",
            systemLogger.loggedMessages.first()
        )
    }

    @Test
    fun `GIVEN LogLevel All is set WHEN logResponse is called THEN all the data is logged`() {
        TraceFlowLogger.configureLogger(LogLevel.All)
        TraceFlowLogger.logResponse(networkTraffic)

        assertEquals(1, systemLogger.loggedMessages.size)
        assertEquals(
            "[TraceFlowHttpClient]: RESPONSE: 200\n" +
                "[TraceFlowHttpClient]: METHOD: GET\n" +
                "[TraceFlowHttpClient]: FROM: https://example.com\n" +
                "[TraceFlowHttpClient]: HEADERS\n" +
                "[TraceFlowHttpClient]: Header1:[value1, value2]\n" +
                "[TraceFlowHttpClient]: Header2:[value3, value4]\n" +
                "[TraceFlowHttpClient]: Header3:[value5, value6]\n" +
                "\n" +
                "[TraceFlowHttpClient]: BODY Content-Type: application/json\n" +
                "[TraceFlowHttpClient]: BODY START\n" +
                "[TraceFlowHttpClient]: Response Payload\n" +
                "[TraceFlowHttpClient]: BODY END",
            systemLogger.loggedMessages.first()
        )
    }
}
