import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter



// clasa HistoryLogRecord
data class HistoryLogRecord(val timestamp: Long, val commandLine: String, val startDate: String) : Comparable<HistoryLogRecord> {
    override fun compareTo(other: HistoryLogRecord): Int {
        return this.timestamp.compareTo(other.timestamp)
    }

    override fun toString(): String {
        return "[$startDate] $commandLine"
    }
}



//Extrag Start-Date și Commandline

fun parseHistoryLogRecord(lines: List<String>): HistoryLogRecord? {
    var startDate = ""
    var commandLine = ""
    for (line in lines) {
        when {
            line.startsWith("Start-Date:") -> {
                startDate = line.removePrefix("Start-Date:").trim()
            }
            line.startsWith("Commandline:") -> {
                commandLine = line.removePrefix("Commandline:").trim()
            }
        }
    }

    //Transform Start-Date în timestamp
    return if (startDate.isNotBlank() && commandLine.isNotBlank()) {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd  HH:mm:ss")
        val dateTime = LocalDateTime.parse(startDate, formatter)
        val timestamp = dateTime.atZone(java.time.ZoneId.systemDefault()).toEpochSecond()
        HistoryLogRecord(timestamp, commandLine, startDate)
    } else null
}



//citesc inregistrarile si le pastrez [pe ultimele n=50
//Grupez pe linii ce încep cu Start-Date
fun readLastNRecords(filePath: String, n: Int): List<HistoryLogRecord> {
    val lines = File(filePath).readLines()
    val blocks = mutableListOf<List<String>>()
    val currentBlock = mutableListOf<String>()

    for (line in lines) {
        if (line.startsWith("Start-Date:") && currentBlock.isNotEmpty()) {
            blocks.add(currentBlock.toList())
            currentBlock.clear()
        }
        currentBlock.add(line)
    }
    if (currentBlock.isNotEmpty()) blocks.add(currentBlock)

    return blocks.takeLast(n).mapNotNull { parseHistoryLogRecord(it) }
}



// compar obiectele
fun <T : Comparable<T>> maxRecord(a: T, b: T): T {
    return if (a > b) a else b
}

//înlocuiesc un obiect într-o mapă
fun <T : Comparable<T>> replaceRecord(old: T, new: T, map: MutableMap<Long, T>) {
    val keyToReplace = map.entries.find { it.value == old }?.key
    if (keyToReplace != null) {
        map[keyToReplace] = new
    }
}

//scriu in fisier
fun writeRecordsToFile(filePath: String, records: List<HistoryLogRecord>) {
    val file = File(filePath)
    file.printWriter().use { writer ->
        records.forEach { record ->
            writer.println(record)
        }
    }
}


fun main() {
    val filePath = "src/history.log"

    val records = readLastNRecords(filePath, 50)//citesc inregistrarile

   //creez mapa
    val historyMap = mutableMapOf<Long, HistoryLogRecord>()
    for (record in records) {
        historyMap[record.timestamp] = record
    }

    // Salvez intrările inițiale
    writeRecordsToFile("history_initial.log", records)


    //compar primul si ultimul record si le schimb daca e nevoie
    val first = records.firstOrNull()
    val last = records.lastOrNull()

    if (first != null && last != null) {
        val newer = maxRecord(first, last)
        println("Cel mai recent record între primul și ultimul:\n$newer")
        println("Înlocuiesc primul record cu ultimul")
        replaceRecord(first, last, historyMap)
    }

    // Salvez intrările modificate
    writeRecordsToFile("history_modified.log", historyMap.values.toList())


    // Afișez toate intrările
    println("\nMapă actualizată:")
    historyMap.toSortedMap().values.forEach { println(it) }
}













