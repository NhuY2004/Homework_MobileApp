package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.net.MalformedURLException;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private WebView browser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        browser = findViewById(R.id.myWebView);
        browser.getSettings().setBuiltInZoomControls(true);
        browser.setWebViewClient(new BrowserDemoWebViewClient());
        browser.loadUrl("https://www.gre.ac.uk/");
    }

    private class BrowserDemoWebViewClient extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            try {
                URL targetURL = new URL(request.getUrl().toString());
                if (targetURL.getHost() != null && targetURL.getHost().equalsIgnoreCase("www.gre.ac.uk")) {
                    view.loadUrl(targetURL.toString());
                } else {
                    Toast.makeText(getApplicationContext(), "Sorry you can't leave www.gre.ac.uk", Toast.LENGTH_LONG).show();
                }
            } catch (MalformedURLException e) {
                Log.e(TAG, "Error parsing URL", e);
            }
            return true;
        }
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_BACK) && browser.canGoBack()) {
            browser.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}