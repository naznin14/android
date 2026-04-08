package com.marwadiuniversity.myapplicantionmca;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity6 extends AppCompatActivity {
    WebView webView;
    EditText UrlEditText;
    Button openBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

        webView = findViewById(R.id.webView);
        UrlEditText = findViewById(R.id.UrlEditText);
        openBtn = findViewById(R.id.openBtn);

        openBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Urlopen;
                Urlopen = "http://www.example.comm";
                WebSettings WebSettings = webView.getSettings();
                WebSettings.setJavaScriptEnabled(true);
                webView. setWebViewClient(new WebViewClient());
                webView.loadUrl(Urlopen);
            }
        });

    }
}