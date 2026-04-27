package thisgeh.com.github.crypto_monitor.service

import retrofit2.Response
import retrofit2.http.GET
import thisgeh.com.github.crypto_monitor.model.TickerResponse

interface MercadoBitcoinService {

    @GET("api/v4/tickers?symbols=BTC-BRL")
    suspend fun getTicker(): Response<List<TickerResponse>>
}