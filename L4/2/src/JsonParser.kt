import com.squareup.moshi.Moshi //json
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
class JsonParser : Parser {
    override fun parse(text: String): Map<String, Any> {
        val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
        val jsonAdapter = moshi.adapter(Map::class.java)


        return jsonAdapter.fromJson(text)?.mapKeys { it.key as String }?.mapValues { it.value as Any } ?: emptyMap()  // il convertim  în Map<String, Any>
    }
}