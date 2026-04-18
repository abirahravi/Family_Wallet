package com.example.family_wallet.services;

import com.example.family_wallet.models.CurrencyApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface CurrencyService {
    @GET("latest.json")
    Call<CurrencyApiResponse> getLatestRates(
            @Query("f199a391a2de43e2bef4c26bd9f3cb2f") String apiKey,  // Open Exchange Rates-இலிருந்து உங்கள் API விசை
            @Query("base") String baseCurrency
    );
}