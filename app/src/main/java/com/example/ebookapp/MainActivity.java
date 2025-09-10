package com.example.ebookapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper; // Import Looper
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Handler handler = new Handler();
    private Runnable runnable;
    private int k = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        handler.removeCallbacks(runnable);

        runnable = new Runnable() {
            @Override
            public void run() {

                handler.postDelayed(this, 1000);
                k++;
                if(k == 3){
                    Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                    startActivity(intent);

                }
            };

        };
        handler.post(runnable);

//        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
//                finish();
//                startActivity(intent);
//            }
//        }, 3000);
        // 3000 milliseconds = 3 seconds
    }
}

//    @Override
//    protected void onDestroy() {
//        super.onDestroy();
//        //if(handler != null && runnable != null) {
//            handler.removeCallbacks(runnable);
//        //}
//    }
