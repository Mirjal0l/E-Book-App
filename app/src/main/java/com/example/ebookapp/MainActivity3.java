
package com.example.ebookapp;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        int position;
        String item_name;
        Bundle bundle = getIntent().getExtras();
        assert bundle != null;
        position = bundle.getInt("pos");
        item_name = bundle.getString("item");

        WebView webView = findViewById(R.id.pdfViewer);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setSupportZoom(true);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setEnabled(false);

        try {
            String path = "";
//            switch (position) {
//                case 0: path = "https://drive.google.com/file/d/19jJmLsSpSttzcgytpoydt5q7z4tljo6p/preview";
//                case 1: path = "https://drive.google.com/file/d/15YRPwkv_anYSlMcbK9-EoXGJ6GolflY6/view?usp=drive_link";
//                case 2: path = "https://drive.google.com/file/d/1GDpLGovQjAaxQoybIpD4tBkH6REc120S/view?usp=sharing";
//                case 3: path = "https://drive.google.com/file/d/1b1yp3mGViDNtrzquPcHgeR-eN63hIOuy/view?usp=sharing";
//                default: Toast.makeText(this, "Dasturda xatolik!!!", Toast.LENGTH_SHORT).show();
            if (position == 0) {
                path = "https://drive.google.com/file/d/19jJmLsSpSttzcgytpoydt5q7z4tljo6p/preview";
            } else if (position == 1) {
                path = "https://drive.google.com/file/d/15YRPwkv_anYSlMcbK9-EoXGJ6GolflY6/view?usp=drive_link";
            } else if (position == 2) {
                path = "https://drive.google.com/file/d/1GDpLGovQjAaxQoybIpD4tBkH6REc120S/view?usp=sharing";
            } else
                path = "https://drive.google.com/file/d/1b1yp3mGViDNtrzquPcHgeR-eN63hIOuy/view?usp=sharing";
            webView.loadUrl(path);

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Dasturda xatolik!!!", Toast.LENGTH_SHORT).show();
        }
    }
}