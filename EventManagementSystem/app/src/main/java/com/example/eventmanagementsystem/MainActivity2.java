package com.example.eventmanagementsystem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity2 extends AppCompatActivity {

LinearLayout mainlayout,drawer_menu,birthday,wedding,anniversary,engagement,other;
ImageView drawer;
RelativeLayout btnuserlogout,btnprofile,homepage,btnlocation,btncontactus,btnaboutus,btnfeedback,statusShown,services,share;
TextView goback;
private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        auth = FirebaseAuth.getInstance();
        birthday=findViewById(R.id.birthday);
        wedding=findViewById(R.id.wedding);
        anniversary=findViewById(R.id.anniversary);
        engagement=findViewById(R.id.engagement);
        other=findViewById(R.id.other);
        drawer=findViewById(R.id.drawer);
        drawer_menu=findViewById(R.id.drawer_menu);
        mainlayout=findViewById(R.id.mainlayout);
        goback=findViewById(R.id.goback);
        btnuserlogout=findViewById(R.id.btnuserlogout);
        btnprofile=findViewById(R.id.profile);
        homepage=findViewById(R.id.home);
        btnlocation=findViewById(R.id.location);
        btncontactus=findViewById(R.id.contactus);
        btnaboutus=findViewById(R.id.about_us);
        btnfeedback=findViewById(R.id.feedback);
        statusShown=findViewById(R.id.statusShown);
        services=findViewById(R.id.services);
        share=findViewById(R.id.share);


        drawer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer_menu.setVisibility(TextView.VISIBLE);
                drawer.setVisibility(ImageView.INVISIBLE);
                mainlayout.setVisibility(ImageView.INVISIBLE);
            }
        });
        goback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawer_menu.setVisibility(TextView.INVISIBLE);
                drawer.setVisibility(ImageView.VISIBLE);
                mainlayout.setVisibility(ImageView.VISIBLE);
            }
        });

       btnuserlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                auth.signOut();
                Toast.makeText(MainActivity2.this, "user logout successfully", Toast.LENGTH_SHORT).show();
                Intent intent= new Intent(MainActivity2.this,LoginPage.class);
                startActivity(intent);
                finish();
            }
        });

        homepage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Home.class);
                startActivity(intent);
            }
        });

        btnlocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,OrganizationLocation.class);
                startActivity(intent);
            }
        });

        btnprofile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,User_Profile.class);
                startActivity(intent);
            }
        });

        services.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("https://alishaverma17.pythonanywhere.com/");
                Intent intent = new Intent(Intent.ACTION_VIEW,uri);
                startActivity(intent);
            }
        });

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("https://github.com/alishaaverma/OccasionHubApk/");
                Intent intent = new Intent(Intent.ACTION_VIEW,uri);
                startActivity(intent);
            }
        });

        statusShown.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,StatusShown.class);
                startActivity(intent);
            }
        });

        btncontactus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,ContactUs.class);
                startActivity(intent);
            }
        });

        btnaboutus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,AboutUs.class);
                startActivity(intent);
            }
        });

        btnfeedback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Feedback.class);
                startActivity(intent);
            }
        });

        birthday.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Birthday.class);
                startActivity(intent);
            }
        });

        wedding.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Wedding.class);
                startActivity(intent);
            }
        });

        anniversary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Anniversary.class);
                startActivity(intent);
            }
        });

        engagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Engagement.class);
                startActivity(intent);
            }
        });

        other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity2.this,Other.class);
                startActivity(intent);
            }
        });

    }
}