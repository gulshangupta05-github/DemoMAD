package com.gulshan.demoandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityLifeCycle extends AppCompatActivity {
    private static final String TAG= "LifeCylcle Demo";
    private static final String KEY_LOG= "Key_Log";
    private static final String KEY_COUNTER= "Key_Counter";

private TextView tvCounter, tvLog;
private ScrollView scrollView;
private StringBuilder logBuilder = new StringBuilder();
private int counter = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_life_cycle);

        tvCounter=findViewById(R.id.tvCounter);
        tvLog = findViewById(R.id.tvLog);
        scrollView= findViewById(R.id.scrollview);

        Button btnCounter= findViewById(R.id.btnCounter);
        Button btnSecond= findViewById(R.id.openNextActivity);
        Button btnDialog= findViewById(R.id.showButton);
        Button btnClear= findViewById(R.id.btnClear);
        Button btnFinish= findViewById(R.id.btnFinish);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}