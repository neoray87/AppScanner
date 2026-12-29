package com.example.appscanner;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private Button btnLogin;
    private TextInputLayout usernameerror;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View loginRoot = findViewById(R.id.loginRoot);
        if (loginRoot != null) {
            ViewCompat.setOnApplyWindowInsetsListener(loginRoot, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        btnLogin = findViewById(R.id.btnLogin);
        usernameerror = findViewById(R.id.usernameerror);

        TextWatcher emailWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // מפעיל את בדיקת התקינות בלייב בזמן שהמשתמש מקליד
                checkEmailMatch(usernameerror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        // חיבור ה-TextWatcher לרכיב ה-EditText
        if (usernameerror.getEditText() != null) {
            usernameerror.getEditText().addTextChangedListener(emailWatcher);
        }
        // חיבור ה-TextWatcher לרכיב ה-EditText
        if (usernameerror.getEditText() != null) {
            usernameerror.getEditText().addTextChangedListener(emailWatcher);
        }

        btnLogin.setOnClickListener(v -> {
            if (!checkEmailMatch(usernameerror)) {
                return;
            }
            btnLogin.setText("מתחבר...");
            btnLogin.setEnabled(false);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                btnLogin.setText("התחברות");
                btnLogin.setEnabled(true);
                FinalCheck( usernameerror);
            }, 3000);
        });
    }

    public boolean checkEmailMatch(TextInputLayout emailInputLayout) {
        if (emailInputLayout == null || emailInputLayout.getEditText() == null) {
            return false;
        }

        String email = emailInputLayout.getEditText().getText().toString().trim();

        if (email.isEmpty()) {
            emailInputLayout.setError("יש להכניס אימייל או שם משתמש");
            return false;
        }

        boolean isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches();
        if (!isValid) {
            emailInputLayout.setError("כתובת אימייל לא תקינה");
        } else {
            emailInputLayout.setError(null);
        }

        return isValid;
    }
    public boolean FinalCheck(TextInputLayout emailInputLayout)
    {
        boolean isvalid = true;
        if(!checkEmailMatch(emailInputLayout))
        {
            isvalid = false;
        }
        if(isvalid)
        {
            Intent intent = new Intent(this, HomePage.class);
            startActivity(intent);
            finish();
            return isvalid;
        }
        return isvalid;
    }
}
