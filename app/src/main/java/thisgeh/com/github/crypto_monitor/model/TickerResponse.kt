package thisgeh.com.github.crypto_monitor.model

data class TickerResponse(
    val pair: String,
    val high: String,
    val low: String,
    val vol: String,
    val last: String,
    val buy: String,
    val sell: String,
    val date: Long,
    val open: String
)

data class Ticker(
    val pair: String,
    val high: String,
    val low: String,
    val vol: String,
    val last: String,
    val buy: String,
    val sell: String,
    val date: Long,
    val open: String
)