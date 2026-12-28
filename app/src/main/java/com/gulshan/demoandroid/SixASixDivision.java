package com.gulshan.demoandroid;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SixASixDivision extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE DEMO";
    private TextView tvLogMain;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_six_asix_division);

        tvLogMain = findViewById(R.id.tvLog);
        showEvent("OnCreate()");
    }

    @Override
    protected void onStart() {
        super.onStart();
        showEvent("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showEvent("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showEvent("onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showEvent("onStop()");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showEvent("onRestart()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showEvent("onDestroy()");
        Toast.makeText(getApplicationContext(), "OnDestroy()", Toast.LENGTH_SHORT).show();
    }

    private void  showEvent(String message){
        Log.d(TAG, message);
        tvLogMain.append(message+ "\n");
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}






