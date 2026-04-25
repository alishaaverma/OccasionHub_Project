package com.example.eventmanagementsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class User_Profile extends AppCompatActivity {

    Button btnlogout, btnresetpassword;
    TextView  showuseremail,btngoback,book,bookingStatus;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_profile2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        btnlogout = findViewById(R.id.userlogout);
        btnresetpassword = findViewById(R.id.userresetpassword);
        showuseremail = findViewById(R.id.showemail);
        btngoback = findViewById(R.id.btngoback);
        book = findViewById(R.id.book);
        bookingStatus = findViewById(R.id.bookingStatus);


        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                auth.signOut();
                Toast.makeText(User_Profile.this, "user logout successfully", Toast.LENGTH_SHORT).show();
                Intent intent= new Intent(User_Profile.this,LoginPage.class);
                startActivity(intent);
                finish();
            }
        });

        btnresetpassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(User_Profile.this,ForgotPassword.class);
                startActivity(intent);
            }
        });

        book.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(User_Profile.this,MainActivity2.class);
                startActivity(intent);
            }
        });

        bookingStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(User_Profile.this,StatusShown.class);
                startActivity(intent);
            }
        });

        btngoback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(User_Profile.this,MainActivity2.class);
                startActivity(intent);
                finish();
            }
        });

        FirebaseUser user = auth.getCurrentUser();
        if (user != null){
            String email = user.getEmail();
            showuseremail.setText(email);
        }

    }
}