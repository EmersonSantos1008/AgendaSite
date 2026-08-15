package com.example.projetoagenda;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;


public class RetrofitClient {
    // Emulador acessando o PC: 10.0.2.2
// Celular físico na mesma rede: use o IP local do PC, ex. 192.168.0.10
    private static final String BASE_URL = "http://10.0.2.2/&quot;;

    private static Retrofit retrofit;

    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }

}