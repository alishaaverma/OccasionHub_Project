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

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;

public class ForgotPassword extends AppCompatActivity {

    private FirebaseAuth auth;
    EditText userresetpasswordemail;
    Button btnresetpassword;
    String email;
    ProgressDialog pd;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        pd = new ProgressDialog(this);
        userresetpasswordemail=findViewById(R.id.userresetpasswordemail);
        btnresetpassword=findViewById(R.id.btnresetpassword);

        btnresetpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pd.setTitle("sending link in progress");
                pd.show();

                email=String.valueOf(userresetpasswordemail.getText());

                if (TextUtils.isEmpty(email)){
                    pd.dismiss();
                    Toast.makeText(ForgotPassword.this, "please enter email", Toast.LENGTH_SHORT).show();
                    return;
                }
                else {
                    ResetPassword();
                }
            }
        });
        
    }
    
    private void ResetPassword(){
        
        auth.sendPasswordResetEmail(email)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        pd.dismiss();
                        Toast.makeText(ForgotPassword.this, "reset password link has been sent to registered email", Toast.LENGTH_SHORT).show();
                        Intent intent= new Intent(ForgotPassword.this,LoginPage.class);
                        startActivity(intent);
                        finish();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(ForgotPassword.this, "error:"+e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
    
}