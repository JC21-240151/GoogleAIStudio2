package mygoogle.ai.studio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Gyutan {

    // JSON形式のリクエストを作成するためのGsonインスタンス
    private final Gson gson = new Gson();

    public String getAnswer(String inputText) {

        // ApiInformationクラスのインスタンスを作成してAPIキーとURLを取得
        ApiInformation info = new ApiInformation();
        String apiKey = info.getApiKey();
        String apiUrl = info.getUrl();

        try {

            // Geminiに送信するプロンプト
            String prompt =
                "以下の問い合わせ内容を分類してください。" +
                "回答は必ず「概略」「メニュー」「通販」「その他」の" +
                "いずれか1つだけにしてください。" +
                "店舗の場所、営業時間、定休日、店舗紹介に関する質問は「概略」。" +
                "店内で食べる料理、定食、単品、ドリンクに関する質問は「メニュー」。" +
                "牛タン商品の購入、お取り寄せ、配送に関する質問は「通販」。" +
                "それ以外の質問は「その他」としてください。" +
                "分類名以外の文章は回答しないでください。" +
                "問い合わせ内容：" + inputText;

            /*
             * 送信用のリクエストをJSON形式で作成
             */

            JsonObject textObj = new JsonObject();
            textObj.addProperty("text", prompt);

            JsonArray partsArr = new JsonArray();
            partsArr.add(textObj);

            JsonObject contentObj = new JsonObject();
            contentObj.add("parts", partsArr);

            JsonArray contentsArr = new JsonArray();
            contentsArr.add(contentObj);

            JsonObject payload = new JsonObject();
            payload.add("contents", contentsArr);

            String jsonInput = gson.toJson(payload);

            // プロクシなどクライアント環境の設定
            HttpClient client = HttpClient.newBuilder()
                    .version(HttpClient.Version.HTTP_2)
                    .connectTimeout(java.time.Duration.ofSeconds(30))
                    .proxy(
                        java.net.ProxySelector.of(
                            new java.net.InetSocketAddress("172.17.0.2", 80)
                        )
                    )
                    .build();

            // リクエスト送信（POST）の構築
            HttpRequest apiRequest = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonInput))
                    .build();

            // リクエストの送信
            HttpResponse<String> apiResponse =
                client.send(
                    apiRequest,
                    HttpResponse.BodyHandlers.ofString()
                );

            // レスポンスの取得
            String responseBody = apiResponse.body();

            // 返却されたJSONをコンソール出力（確認用）
            System.out.println(responseBody);

            // レスポンスJSONから回答テキストを抽出する
            String aiResponseText = parseGeminiResponse(responseBody);

            return aiResponseText;

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            e.printStackTrace();

            return "その他";

        } catch (Exception e) {

            e.printStackTrace();

            return "その他";
        }
    }

    // Gsonを使って安全にテキストを抽出するメソッド
    // JSONのキーが"text"のところを返す
    private String parseGeminiResponse(String json) {

        try {

            // 文字列をJson要素のツリーにパース
            JsonObject rootObj =
                JsonParser.parseString(json).getAsJsonObject();

            // 階層を順番に安全にチェックしながら潜る
            if (rootObj.has("candidates")) {

                JsonArray candidates =
                    rootObj.getAsJsonArray("candidates");

                if (candidates.size() > 0) {

                    JsonObject firstCandidate =
                        candidates.get(0).getAsJsonObject();

                    if (firstCandidate.has("content")) {

                        JsonObject content =
                            firstCandidate.getAsJsonObject("content");

                        if (content.has("parts")) {

                            JsonArray parts =
                                content.getAsJsonArray("parts");

                            if (parts.size() > 0) {

                                JsonObject firstPart =
                                    parts.get(0).getAsJsonObject();

                                if (firstPart.has("text")) {

                                    return firstPart.get("text")
                                            .getAsString().trim();
                                }
                            }
                        }
                    }
                }
            }

            return "その他";

        } catch (Exception e) {

            return "その他";
        }
    }
}