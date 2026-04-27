package base

class Machine(
    val id: String,
    var name: String,
    var status: String = "OK",
    val entries: MutableList<Entry> = mutableListOf()
) {

    fun addEntry(value: Double) {
        println("Adding entry with value: $value to machine: $name")
        val entry = Entry(this, value, System.currentTimeMillis())

        verifyStateOfMachine(entry);

        entries.add(entry)
    }

    private fun verifyStateOfMachine(entry: Entry) {
        if(entry.value > 80) status = "CRITICAL"
        if(entry.value > 60) status = "NORMAL"
        if(entry.value < 80) status = "WARNING"

        println("Machine: $name, Status: $status")
    }

}