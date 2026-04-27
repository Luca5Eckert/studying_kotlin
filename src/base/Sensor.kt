package base

class Sensor(
    val id: String,
    var name: String,
    var entries: MutableList<Entry> = mutableListOf(),
    val machine: Machine
) {

    fun addEntry(value: Double) {
        println("Adding entry with value: $value to sensor: $name")

        val entry = Entry(value,System.currentTimeMillis(), this)

        entries.add(entry);
        machine.addEntry(entry);
    }

}