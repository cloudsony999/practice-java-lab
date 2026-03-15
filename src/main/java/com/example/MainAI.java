package com.example;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

public class MainAI {
    static void main() {
        OpenAIClient client= OpenAIOkHttpClient.fromEnv();

        ResponseCreateParams params=ResponseCreateParams.builder()
                .input(IO.readln("Type your question..."))
                .model("gpt-5.4")
                .build();

        Response response=client.responses().create(params);
        IO.print(response.output());



    }
}
