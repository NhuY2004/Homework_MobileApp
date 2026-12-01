
package com.example.webview2;

import android.os.Bundle;
import android.webkit.WebView;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {

    private WebView browser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        browser = findViewById(R.id.webkit);

        // Lay URL tu strings.xml
        String urlString = getString(R.string.url);

        // Gui HTTP GET trong background thread
        new Thread(() -> {
            HttpURLConnection con = null;

            try {
                URL pageURL = new URL(urlString);
                con = (HttpURLConnection) pageURL.openConnection();

                con.setRequestMethod("GET");
                con.setConnectTimeout(10000);
                con.setReadTimeout(10000);

                int status = con.getResponseCode();

                if (status >= 200 && status < 300) {
                    InputStream in = con.getInputStream();
                    String html = readStream(in);
                    String title = extractTitle(html);

                    showResult(title);
                } else {
                    showResult("HTTP Error: " + status);
                }

            } catch (Exception e) {
                Log.e("HttpDemo", "Request failed", e);
                showResult("Cannot connect: " + e.getMessage());
            } finally {
                if (con != null) {
                    con.disconnect();
                }
            }
        }).start();
    }

    // Doc noi dung HTML tu server
    private String readStream(InputStream in)
            throws IOException {

        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(in, "UTF-8"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        }

        return sb.toString();
    }

    // Lay noi dung trong the title
    private String extractTitle(String html) {
        Pattern pattern = Pattern.compile(
                "<title[^>]*>(.*?)</title>",
                Pattern.CASE_INSENSITIVE | Pattern.DOTALL
        );

        Matcher matcher = pattern.matcher(html);

        if (matcher.find()) {
            return matcher.group(1).trim();
        }

        return "Title not found";
    }

    // Cap nhat giao dien tren UI thread
    private void showResult(String title) {
        runOnUiThread(() -> {
            String page = "<html><body>"
                    + "<h2>HTTP Request Result</h2>"
                    + "<p>Website title:</p>"
                    + "<h3>" + title + "</h3>"
                    + "</body></html>";

            browser.loadDataWithBaseURL(
                    null, page, "text/html", "UTF-8", null
            );
        });
    }
}
