package com.example.iiitquestionbank.api;

import com.example.iiitquestionbank.utils.Constants;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class RetrofitClient {
    private static Retrofit retrofit;
    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(Constants.BASE_URL)
                    // A sleeping free server takes about a minute to wake up
                    .client(new okhttp3.OkHttpClient.Builder()
                            .connectTimeout(90, java.util.concurrent.TimeUnit.SECONDS)
                            .readTimeout(90, java.util.concurrent.TimeUnit.SECONDS)
                            .build())
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
