package dev.trrrst.watch.ble

import java.util.Calendar
import kotlinx.coroutines.delay

/**
 * Reproduce the F-B100W clock sequence without replacing the user's cities or DST rules.
 * Both settings reads use the same opcode. Validate and order the returned slots before
 * sending either of them back. The caller serializes the whole sequence with other UI work.
 */
internal suspend fun sendCurrentTime(
    read: suspend (Byte) -> ByteArray,
    write: suspend (ByteArray) -> Unit,
    now: () -> Calendar = { Calendar.getInstance() }
): Calendar {
    val state = read(Protocol.OP_DST_STATE)
    check(state.size == 15 && state[0] == Protocol.OP_DST_STATE &&
        state[1].toInt() == 0 && state[2].toInt() == 1) { "Unexpected city state" }
    write(state)

    val slots = List(2) { read(Protocol.OP_DST_SETTING) }
    check(slots.all { it.size == 7 && it[0] == Protocol.OP_DST_SETTING }) { "Invalid city data" }
    val ordered = slots.sortedBy { it[1] }
    ordered.forEachIndexed { index, slot ->
        val offset = 5 + index * 2
        check(slot[1].toInt() == index && slot[2] == state[offset] && slot[3] == state[offset + 1]) {
            "City settings do not match the watch state"
        }
    }
    for (slot in ordered) write(slot)

    // Match the desktop D-button test. Sample the clock only after the BLE round trips.
    delay(800)
    val time = now()
    write(Protocol.encodeTime(time))
    return time
}
