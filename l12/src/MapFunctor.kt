class MapFunctor(private val map: MutableMap<Int, String>) {


    fun map(transform: (String) -> String): MapFunctor {
        val newMap = map.mapValues { (_, v) -> transform(v) }.toMutableMap() 
        return MapFunctor(newMap)
    }

    //functie get
    fun getMap(): MutableMap<Int, String> = map
}
