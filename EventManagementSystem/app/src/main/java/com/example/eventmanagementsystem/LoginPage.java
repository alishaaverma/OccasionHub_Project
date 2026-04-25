package com.example.eventmanagementsystem;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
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
import com.google.firebase.auth.FirebaseUser;

import java.util.Objects;

public class LoginPage extends AppCompatActivity {

    private FirebaseAuth auth;
    EditText useremail,userpassword;
    Button btnusersignin;
    TextView btngotousersignup;
    TextView forgotpassword;
    ImageView btngotoadminsignin,name;
    ProgressDialog pd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        pd = new ProgressDialog(this);
        useremail=findViewById(R.id.useremail);
        userpassword=findViewById(R.id.userpassword);
        btnusersignin=findViewById(R.id.btnusersignin);
        btngotousersignup=findViewById(R.id.gotousersignup);
        forgotpassword=findViewById(R.id.forgotpassword);
        btngotoadminsignin=findViewById(R.id.gotoadminsignin);

        FirebaseUser user = auth.getCurrentUser();
        if (user != null) {
            String email = user.getEmail();
            String adminemail = "alishav194@gmail.com";
            if (Objects.equals(email, adminemail)) {
                Toast.makeText(this, "admin already logged in", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(LoginPage.this, AdminPannel.class);
                startActivity(intent);
                finish();
            }
            else {
                Toast.makeText(this, "user already logged in", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(LoginPage.this, Home.class);
                startActivity(intent);
                finish();
            }
        }
            else {
                    btngotousersignup.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(LoginPage.this, UserSignup.class);
                            startActivity(intent);
                        }
                    });

                    btngotoadminsignin.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(LoginPage.this, OrganizationSignIn.class);
                            startActivity(intent);
                        }
                    });

                    forgotpassword.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(LoginPage.this, ForgotPassword.class);
                            startActivity(intent);
                        }
                    });

                    btnusersignin.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            pd.setTitle("opening account please wait");
                            pd.show();

                            String email, password;
                            email = String.valueOf(useremail.getText());
                            password = String.valueOf(userpassword.getText());

                            if (TextUtils.isEmpty(email)) {
                                pd.dismiss();
                                Toast.makeText(LoginPage.this, "please enter email", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            if (TextUtils.isEmpty(password)) {
                                pd.dismiss();
                                Toast.makeText(LoginPage.this, "please enter password", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            auth.signInWithEmailAndPassword(email, password)
                                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                                        @Override
                                        public void onComplete(@NonNull Task<AuthResult> task) {
                                            if (task.isSuccessful()) {
                                                pd.dismiss();
                                                Toast.makeText(LoginPage.this, "user login successfully", Toast.LENGTH_SHORT).show();
                                                Intent intent = new Intent(LoginPage.this, Home.class);
                                                startActivity(intent);
                                                finish();
                                            } else {
                                                pd.dismiss();
                                                Toast.makeText(LoginPage.this, "login failed", Toast.LENGTH_SHORT).show();
                                            }
                                        }
                                    });
                        }
                    });
                }
            }
}