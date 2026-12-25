package dev.trrrst.watch.ble

import java.util.Calendar
import java.util.GregorianCalendar
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TimeSyncTest {
    private fun hex(value: String) = value.chunked(2).map { it.toInt(16).toByte() }.toByteArray()

    // F-B100W D-button test on 2026-12-25, including the watch's original city values.
    private val state = "1d00010203e8005b00ffffffffffff"
    private val home = "1e00e800040402"
    private val world = "1e015b00100400"

    @Test
    fun repeatsLiveSequenceAndSamplesTimeAfterCityWrites() = runBlocking {
        val trace = mutableListOf<String>()
        val replies = listOf(state, world, home).iterator()
        sendCurrentTime(
            read = { op ->
                trace.add("read %02x".format(op))
                hex(replies.next())
            },
            write = { packet -> trace.add(packet.joinToString("") { "%02x".format(it) }) },
            now = {
                trace.add("clock")
                GregorianCalendar(2026, 11, 25, 18, 36, 52).apply { set(Calendar.MILLISECOND, 298) }
            }
        )
        assertEquals(
            listOf("read 1d", state, "read 1e", "read 1e", home, world, "clock", "09ea070c19122434054c01"),
            trace
        )
    }

    @Test
    fun rejectsDuplicateTruncatedOrMismatchedSlotsBeforeWritingEither() = runBlocking {
        for (invalid in listOf(home, "1e01", "1e015c00100400")) {
            val replies = listOf(state, home, invalid).iterator()
            val writes = mutableListOf<Byte>()
            val result = runCatching {
                sendCurrentTime(read = { hex(replies.next()) }, write = { writes.add(it[0]) })
            }
            assertTrue(result.exceptionOrNull() is IllegalStateException)
            assertEquals(listOf(Protocol.OP_DST_STATE), writes)
        }
    }
}
