
//Prototype
data class GenericRequest(val url: String, val params: Map<String, String>? = null) : Cloneable {
    public override fun clone(): GenericRequest {
        return copy()
    }
}
