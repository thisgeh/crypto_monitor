package thisgeh.com.github.crypto_monitor.service

import retrofit2.Response
import retrofit2.http.GET
import thisgeh.com.github.crypto_monitor.model.TickerResponse

interface MercadoBitcoinService {

    @GET("api/BTC/ticker/")
    suspend fun getTicker(): Response<TickerResponse>
}