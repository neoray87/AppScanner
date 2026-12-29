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
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private Button btnLogin;
    private TextInputLayout usernameerror;
    private TextInputLayout passworderror;
    private TextView tvRegister;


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
        passworderror = findViewById(R.id.passworderror);
        tvRegister = findViewById(R.id.tvRegister);

        TextWatcher emailWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkEmailMatch(usernameerror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        TextWatcher passwordWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkPasswordMatch(passworderror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        if (usernameerror.getEditText() != null) {
            usernameerror.getEditText().addTextChangedListener(emailWatcher);
        }
        if (passworderror.getEditText() != null) {
            passworderror.getEditText().addTextChangedListener(passwordWatcher);
        }

        btnLogin.setOnClickListener(v -> {
            btnLogin.setText("מתחבר...");
            btnLogin.setEnabled(false);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                btnLogin.setText("התחברות");
                btnLogin.setEnabled(true);
                FinalCheck(usernameerror, passworderror);

            }, 1000);
        });
        tvRegister.setOnClickListener(v ->
        {
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);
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
        emailInputLayout.setError(null);
        return true;
    }

    public boolean checkPasswordMatch(TextInputLayout passwordInputLayout) {
        if (passwordInputLayout == null || passwordInputLayout.getEditText() == null) {
            return false;
        }

        String password = passwordInputLayout.getEditText().getText().toString().trim();
        if (password.isEmpty()) {
            passwordInputLayout.setError("יש להכניס סיסמא");
            return false;
        }
        passwordInputLayout.setError(null);
        return true;
    }

    public boolean FinalCheck(TextInputLayout emailInputLayout, TextInputLayout Passworderror) {
        boolean isvalid = true;
        if (!checkEmailMatch(emailInputLayout)) {
            isvalid = false;
        }
        if (!checkPasswordMatch(Passworderror)) {
            isvalid = false;
        }
        if(!(Passworderror.getEditText().getText().toString().equals("neo123")&&emailInputLayout.getEditText().getText().toString().equals("neo@gmail.com")))
        {
            if(isvalid){
                emailInputLayout.setError("שם משתמש אימייל או סיסמא שגויים");
                Passworderror.setError("שם משתמש אימייל או סיסמא שגויים");
            }
            isvalid=false;
        }
        if (isvalid) {
            Intent intent = new Intent(this, HomePage.class);
            startActivity(intent);
            finish();
        }
        return isvalid;
    }
}
