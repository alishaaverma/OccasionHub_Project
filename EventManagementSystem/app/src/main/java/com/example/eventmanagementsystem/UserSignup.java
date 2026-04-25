package com.example.eventmanagementsystem;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class UserSignup extends AppCompatActivity {

    private FirebaseAuth auth;
    EditText userconfirmpassword,usersignupemail,usersignuppassword;
    Button btnusersignup;
    TextView btngotosignin;
    ProgressDialog pd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        pd = new ProgressDialog(this);
        userconfirmpassword = findViewById(R.id.usersignupconfirmpassword);
        usersignupemail = findViewById(R.id.usersignupemail);
        usersignuppassword = findViewById(R.id.usersignuppassword);
        btnusersignup = findViewById(R.id.btnusersignup);
        btngotosignin =findViewById(R.id.gotosignin);

        btngotosignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(UserSignup.this,LoginPage.class);
                startActivity(intent);
                finish();
            }
        });

        btnusersignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pd.setTitle("creating account in progress");
                pd.show();

                String email,password,confirmpassword;
                email=String.valueOf(usersignupemail.getText());
                password=String.valueOf(usersignuppassword.getText());
                confirmpassword=String.valueOf(userconfirmpassword.getText());

                if (TextUtils.isEmpty(email)){
                    pd.dismiss();
                    Toast.makeText(UserSignup.this, "please enter email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(password)){
                    pd.dismiss();
                    Toast.makeText(UserSignup.this, "please enter password", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(confirmpassword)){
                    pd.dismiss();
                    Toast.makeText(UserSignup.this, "please enter confirm password", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!password.equals(confirmpassword)){
                    pd.dismiss();
                    Toast.makeText(UserSignup.this, "password and confirm password do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                auth.createUserWithEmailAndPassword(email,password)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    pd.dismiss();
                                    Toast.makeText(UserSignup.this, "congratulations account created!!", Toast.LENGTH_SHORT).show();
                                    Intent intent= new Intent(UserSignup.this,LoginPage.class);
                                    startActivity(intent);
                                    finish();
                                } else if (password.length()<6) {
                                    pd.dismiss();
                                    Toast.makeText(UserSignup.this, "provide atleast 6 degit password", Toast.LENGTH_SHORT).show();
                                } else {
                                    pd.dismiss();
                                    Toast.makeText(UserSignup.this, "user already exists", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });

    }
}