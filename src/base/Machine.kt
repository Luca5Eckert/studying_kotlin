package base

class Machine(
    val id: String,
    var name: String,
    var status: String = "OK",
) {

    fun addEntry(entry: Entry) {
        verifyStateOfMachine(entry);
    }

    private fun verifyStateOfMachine(entry: Entry) {
        val newStatus = when {
             entry.value > 80 -> "CRITICAL"
             entry.value > 60 -> "NORMAL"
             else -> "OK"
        }

        println("Updating machine state to: $newStatus")
        status = newStatus;
    }

}