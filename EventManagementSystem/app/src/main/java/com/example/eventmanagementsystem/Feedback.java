package com.example.eventmanagementsystem;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class Feedback extends AppCompatActivity {

    EditText feedbackername,feedbackoffeedbacker;
    Button btnsubmit;
    TextView btnseeallfeedbacks;
    FirebaseFirestore db;
    ProgressDialog pd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        pd = new ProgressDialog(this);
        feedbackername=findViewById(R.id.nameoffeedbacker);
        feedbackoffeedbacker=findViewById(R.id.yourfeedback);
        btnsubmit=findViewById(R.id.submitfeedback);
        btnseeallfeedbacks=findViewById(R.id.seeallfeedback);

        btnseeallfeedbacks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Feedback.this, ShowAllFeedbacks.class);
                startActivity(intent);
            }
        });

        btnsubmit.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                pd.setTitle("sending feedback in progress");
                pd.show();

                String feedbacker_name=feedbackername.getText().toString().trim();
                String all_feedbacks=feedbackoffeedbacker.getText().toString().trim();
                String allreplys = "no reply present here!";
                submitData(feedbacker_name,all_feedbacks,allreplys);
            }

            private void submitData(String feedbackerName, String allFeedbacks, String allReplys) {

                String id = UUID.randomUUID().toString();
                Map<String, Object> doc = new HashMap<>();
                doc.put("id", id);
                doc.put("name_of_user", feedbackerName);
                doc.put("feedbacks", allFeedbacks);
                doc.put("replys", allReplys);
                doc.put("search",feedbackerName.toLowerCase());

                if (!feedbackerName.isEmpty() && !allFeedbacks.isEmpty()) {
                    db.collection("AllFeedbacks").document(id).set(doc)
                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    pd.dismiss();
                                    Toast.makeText(Feedback.this, "feedback sent!!", Toast.LENGTH_SHORT).show();
                                    feedbackername.setText("");
                                    feedbackoffeedbacker.setText("");
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    pd.dismiss();
                                    Toast.makeText(Feedback.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                    feedbackername.setText("");
                                    feedbackoffeedbacker.setText("");
                                }
                            });
                }else {
                    pd.dismiss();
                    Toast.makeText(Feedback.this, "please enter name and feedback", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}