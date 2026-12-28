package com.gulshan.demoandroid.SAF;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.gulshan.demoandroid.R;

public class SixAFourteen extends AppCompatActivity {

    EditText etUserName , etUserPassword;
    Button btnLogin;

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(SixAFourteen.this, "Login Successful. on resume", Toast.LENGTH_SHORT).show();

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_sixafourteen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etUserName = findViewById(R.id.userName);
        etUserPassword = findViewById(R.id.userPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUserName.getText().toString().trim();
                String userPassword = etUserPassword.getText().toString().trim();

                if (username.isEmpty() || userPassword.isEmpty()){
                    Toast.makeText(SixAFourteen.this, "Please enter user name and password", Toast.LENGTH_SHORT).show();
                }else {
                    // Explicit Intent
                    Intent intent = new Intent(SixAFourteen.this, SAFSecondActivity.class);
                    intent.putExtra("user_name",username);
                    startActivity(intent);
                }
            }
        });
    }
}