package com.example.myapplication;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityWeb extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_web);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.web_view), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setContentView(R.layout.activity_web);  // 绑定XML布局

        // 获取WebView
        WebView webView = findViewById(R.id.web_view);
        webView.setWebViewClient(new WebViewClient());  // 确保在WebView内部打开网页

        // 从Intent中获取URL
        String url = getIntent().getStringExtra("URL");

        // 检查URL是否有效
        if (url != null && !url.isEmpty()) {
            // 使用WebView加载URL
            webView.loadUrl(url);
        } else {
            // 如果URL无效，显示Toast消息
            Toast.makeText(this, "URL is invalid", Toast.LENGTH_SHORT).show();
        }
    }
}