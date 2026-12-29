package com.example.appscanner;

import android.content.Intent;
import android.os.Bundle;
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

public class RegisterActivity extends AppCompatActivity {
    private TextInputLayout passworderror;
    private TextInputLayout confirmPassworderror;
    private Button btnRegister;
    private TextInputLayout Usernameerror;
    private TextView tvBackToLogin;
    private TextInputLayout emailerror;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        View registerRoot = findViewById(R.id.registerRoot);
        if (registerRoot != null) {
            ViewCompat.setOnApplyWindowInsetsListener(registerRoot, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
        passworderror = findViewById(R.id.tilRegPassword);
        confirmPassworderror = findViewById(R.id.ConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        Usernameerror = findViewById(R.id.Usernameerror);
        emailerror = findViewById(R.id.emailerror);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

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

        if (passworderror.getEditText() != null) {
            passworderror.getEditText().addTextChangedListener(passwordWatcher);
        }

        TextWatcher confirmPasswordWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkConfirmPasswordMatch(passworderror, confirmPassworderror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        if (confirmPassworderror.getEditText() != null) {
            confirmPassworderror.getEditText().addTextChangedListener(confirmPasswordWatcher);
        }
        TextWatcher emailWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkEmailMatch(emailerror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        if(emailerror.getEditText()!=null)
        {
            emailerror.getEditText().addTextChangedListener(emailWatcher);
        }
        TextWatcher usernameWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkUsernameMatch(Usernameerror);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        if(Usernameerror.getEditText()!=null)
        {
            Usernameerror.getEditText().addTextChangedListener(usernameWatcher);
        }
        btnRegister.setOnClickListener(v ->
        {
            if(TryRegister(passworderror,confirmPassworderror,emailerror,Usernameerror))
            {
                Intent intent = new Intent(this, HomePage.class);
                startActivity(intent);
                finish();
            }
            else
            {
                confirmPassworderror.setError("אחד או יותר מהפרטים שהזנת אינו תקין");
            }
        });
        tvBackToLogin.setOnClickListener(v ->
        {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    public boolean checkEmailMatch(TextInputLayout emailInputLayout) {
        if (emailInputLayout == null || emailInputLayout.getEditText() == null) {
            return false;
        }
        String email = emailInputLayout.getEditText().getText().toString().trim();

        if (email.isEmpty()) {
            emailInputLayout.setError("יש להזין כתובת אימייל");
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInputLayout.setError("כתובת האימייל אינה תקינה");
            return false;
        }
        emailInputLayout.setError(null);
        return true;
    }
    public boolean checkUsernameMatch(TextInputLayout usernameInputLayout)
    {
        if (usernameInputLayout == null || usernameInputLayout.getEditText() == null) {
            return false;
        }
        if(usernameInputLayout.getEditText().getText().toString().length()>20)
        {
            usernameInputLayout.setError("שם המשתמש ארוך מידי");
            return false;
        }
        if(usernameInputLayout.getEditText().getText().toString().isEmpty())
        {
            usernameInputLayout.setError("יש להזין שם משתמש");
            return false;
        }
        if(User_DB.CheckIfUsernameExist(usernameInputLayout.getEditText().getText().toString()))
        {
            usernameInputLayout.setError("שם המשתמש תפוס");
           return false;
        }
        usernameInputLayout.setError(null);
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
        if (password.length() < 8) {
            passwordInputLayout.setError("הסיסמה חייבת להכיל לפחות 8 תווים");
            return false;
        }
        if (!password.matches(".*[A-Z].*")) {
            passwordInputLayout.setError("הסיסמה חייבת להכיל לפחות אות אחת באנגלית (גדולה)");
            return false;
        }
        if (!password.matches(".*[a-z].*")) {
            passwordInputLayout.setError("הסיסמה חייבת להכיל לפחות אות אחת באנגלית (קטנה)");
            return false;
        }
        if (!password.matches(".*\\d.*")) {
            passwordInputLayout.setError("הסיסמה חייבת להכיל לפחות ספרה אחת");
            return false;
        }

        passwordInputLayout.setError(null);
        return true;
    }

    public boolean checkConfirmPasswordMatch(TextInputLayout password, TextInputLayout confirmPassword)
    {
        if (password == null || confirmPassword == null ||
                password.getEditText() == null || confirmPassword.getEditText() == null)
        {
            return false;
        }

        String pass = password.getEditText().getText().toString();
        String confirmPass = confirmPassword.getEditText().getText().toString();

        if (confirmPass.isEmpty())
        {
            confirmPassword.setError("יש לאמת את הסיסמה");
            return false;
        }

        if (!pass.equals(confirmPass))
        {
            confirmPassword.setError("הסיסמאות אינן תואמות");
            return false;
        }
        else {
            confirmPassword.setError(null);
            return true;
        }
    }
    public Boolean TryRegister(TextInputLayout password, TextInputLayout confirmPassword, TextInputLayout email, TextInputLayout username)
    {
        if(!checkPasswordMatch(password))
        {
            return false;
        }
        if(!checkConfirmPasswordMatch(password,confirmPassword))
        {
            return false;
        }
        if(!checkEmailMatch(email))
        {
            return false;
        }
        if(!checkUsernameMatch(username))
        {
            return false;
        }
        User_DB user = new User_DB(username.getEditText().getText().toString(),password.getEditText().getText().toString(),email.getEditText().getText().toString());
        User_DB.SendToFirebase(user);
        return true;
    }
}
