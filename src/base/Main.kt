package base

fun main() {
    val machine1 = Machine("machine1", "Machine 1")
    val sensor1 = Sensor("sensor1", "Sensor 1", machine = machine1)

    sensor1.addEntry(50.0)
    println("Machine status after first entry: ${machine1.status}")

    sensor1.addEntry(70.0)
    println("Machine status after second entry: ${machine1.status}")

    sensor1.addEntry(90.0)
    println("Machine status after third entry: ${machine1.status}")



}