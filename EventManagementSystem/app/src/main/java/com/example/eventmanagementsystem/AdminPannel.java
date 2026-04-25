package com.example.eventmanagementsystem;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class AdminPannel extends AppCompatActivity {

    ImageView adminlogout;
    private FirebaseAuth auth;
    TextView btnshowallfeedbacks,btnshowallbookings;
    ProgressDialog pd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_pannel);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        pd = new ProgressDialog(this);
        adminlogout = findViewById(R.id.btnadminlogout);
        btnshowallfeedbacks = findViewById(R.id.showallfeedbacks);
        btnshowallbookings = findViewById(R.id.showallbookings);


        adminlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                auth.signOut();
                Toast.makeText(AdminPannel.this, "admin logout successfully", Toast.LENGTH_SHORT).show();
                Intent intent= new Intent(AdminPannel.this,LoginPage.class);
                startActivity(intent);
                finish();
            }
        });

        btnshowallfeedbacks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(AdminPannel.this,ShowAllFeedbacks.class);
                startActivity(intent);
            }
        });

        btnshowallbookings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(AdminPannel.this,ShowAllBookings.class);
                startActivity(intent);
            }
        });

    }
}