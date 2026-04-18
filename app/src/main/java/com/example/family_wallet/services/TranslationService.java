package com.example.family_wallet.services;

import android.util.Log;

import com.example.family_wallet.models.LibreTranslateResponse;
import com.example.family_wallet.models.MyMemoryResponse;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;

public interface TranslationService {

    // LibreTranslate API
    @FormUrlEncoded
    @POST("translate")
    Call<LibreTranslateResponse> translateWithLibre(
            @Field("q") String text,
            @Field("source") String sourceLang,
            @Field("target") String targetLang,
            @Field("format") String format
    );

    @GET("languages")
    Call<List<LibreLanguage>> getSupportedLanguages();

    // MyMemory API (Fallback)
    @GET("get")
    Call<MyMemoryResponse> translateWithMyMemory(
            @Query("q") String text,
            @Query("langpair") String langPair
    );

    // Factory class
    class Factory {
        // Public LibreTranslate instances (Multiple URLs for failover)
        // TranslationService.Factory class-ல்
        private static final String[] LIBRE_URLS = {
                "https://libretranslate.com/",           // Primary - அடிக்கடி கிடைக்கும்
                "https://translate.terraprint.co/",      // Alternative 1
                "https://libretranslate.de/",            // Alternative 2
                "https://translate.argosopentech.com/"   // Last resort (பழையது, ஆனால் வேலை செய்கிறது)
        };

        private static final String MYMEMORY_URL = "https://api.mymemory.translated.net/";

        private static TranslationService libreInstance;
        private static TranslationService myMemoryInstance;
        private static int currentLibreIndex = 0;

        public static synchronized TranslationService getLibreInstance() {
            if (libreInstance == null) {
                createNewLibreInstance();
            }
            return libreInstance;
        }

        private static void createNewLibreInstance() {
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BASIC);

            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .addInterceptor(logging)
                    .build();

            String baseUrl = LIBRE_URLS[currentLibreIndex];
            Log.d("TranslationService", "Using LibreTranslate URL: " + baseUrl);

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

            libreInstance = retrofit.create(TranslationService.class);
        }

        // TranslationService.Factory class-ல் இந்த முறையை சேர்க்கவும்:
        public static void rotateLibreServer() {
            currentLibreIndex = (currentLibreIndex + 1) % LIBRE_URLS.length;
            Log.d("TranslationService", "Rotating to server: " + LIBRE_URLS[currentLibreIndex]);
            libreInstance = null;
            createNewLibreInstance();
        }

        public static int getCurrentLibreIndex() {
            return currentLibreIndex;
        }

        public static synchronized TranslationService getMyMemoryInstance() {
            if (myMemoryInstance == null) {
                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl(MYMEMORY_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .client(getOkHttpClient())
                        .build();
                myMemoryInstance = retrofit.create(TranslationService.class);
            }
            return myMemoryInstance;
        }

        private static OkHttpClient getOkHttpClient() {
            return new OkHttpClient.Builder()
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .build();
        }
    }

    // Model for LibreTranslate language list
    class LibreLanguage {
        private String code;
        private String name;

        public String getCode() { return code; }
        public String getName() { return name; }
    }
}