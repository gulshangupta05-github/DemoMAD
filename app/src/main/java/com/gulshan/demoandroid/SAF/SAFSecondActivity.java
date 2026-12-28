package com.gulshan.demoandroid.SAF;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.gulshan.demoandroid.R;


public class SAFSecondActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnSend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_safsecond);

        tvResult= findViewById(R.id.tvResult);
        btnSend = findViewById(R.id.btnSend);
        Intent intent = getIntent();
        String receiveText = intent.getStringExtra("user_name");
        tvResult.setText(receiveText);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (receiveText.isEmpty()){
                    Toast.makeText(SAFSecondActivity.this, "Text Not Found", Toast.LENGTH_SHORT).show();
                return;
                }
                // Implicit Intent with send action
                Intent sendAction = new Intent(Intent.ACTION_SEND);
                sendAction.setType("text/plain");
                sendAction.putExtra(Intent.EXTRA_TEXT,receiveText);
                //App Chooser
                Intent chooser = Intent.createChooser(sendAction,"Share Via");
                try {
                    startActivity(chooser);
                }catch (ActivityNotFoundException e){
                    Toast.makeText(SAFSecondActivity.this, "Application not found to handle this action", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}