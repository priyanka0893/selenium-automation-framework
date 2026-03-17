package aiDemo.aiDemo;

import okhttp3.*;
import org.json.JSONObject;

public class OpenAIClient {

    private static final String API_KEY = "YOUR_OPENAI_API_KEY";

    public static String askGPT(String html) throws Exception {

        OkHttpClient client = new OkHttpClient();

        JSONObject json = new JSONObject();

        json.put("model", "gpt-4.1-mini");

        json.put("input",
        "Generate Selenium locator and method name for this HTML element: "
        + html);

        RequestBody body = RequestBody.create(
                json.toString(),
                MediaType.parse("application/json"));

        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/responses")
                .post(body)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .addHeader("Content-Type", "application/json")
                .build();

        Response response = client.newCall(request).execute();

        return response.body().string();
    }
}