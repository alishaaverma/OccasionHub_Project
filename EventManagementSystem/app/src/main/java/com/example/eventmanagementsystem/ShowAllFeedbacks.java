package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ShowAllFeedbacks extends AppCompatActivity {

    List<Model>modelList = new ArrayList<>();
    RecyclerView allfeedbacksRecycleview;
    LinearLayout btn_replys;
    FloatingActionButton floatingActionButton;
    RecyclerView.LayoutManager layoutManager;
    FirebaseFirestore db;
    CustomAdapter adapter;
    ProgressDialog pd;
    String userId,userReplys;
    private FirebaseAuth auth;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_feedbacks);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
        pd = new ProgressDialog(this);
        allfeedbacksRecycleview=findViewById(R.id.allfeedback_recycleview);
        floatingActionButton=findViewById(R.id.btnadd);
        searchView = findViewById(R.id.searchdata);


        allfeedbacksRecycleview.setHasFixedSize(true);
        layoutManager=new LinearLayoutManager(this);
        allfeedbacksRecycleview.setLayoutManager(layoutManager);

        showAllFeedback();

        searchFeedback();

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(ShowAllFeedbacks.this,Feedback.class);
                startActivity(intent);
            }
        });
}


    private void showAllFeedback() {

        pd.setTitle("feedbacks loading please wait");
        pd.show();

        db.collection("AllFeedbacks").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        pd.dismiss();
                        for (DocumentSnapshot doc: task.getResult()){
                            Model model =new Model(doc.getString("id"),
                                    doc.getString("name_of_user"),
                                    doc.getString("feedbacks"),
                                    doc.getString("replys"));
                            modelList.add(model);
                        }
                        adapter = new CustomAdapter(ShowAllFeedbacks.this,modelList);
                        allfeedbacksRecycleview.setAdapter(adapter);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(ShowAllFeedbacks.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public void deleteFeedback(int index){
        FirebaseUser user = auth.getCurrentUser();
        if (user != null) {
            String email = user.getEmail();
            String adminemail = "alishav194@gmail.com";
            if (Objects.equals(email, adminemail)) {
                AlertDialog builder = new AlertDialog.Builder(ShowAllFeedbacks.this).create();
                builder.setMessage("are you sure to delete feedback?");
                builder.setButton(AlertDialog.BUTTON_POSITIVE, "Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        pd.setTitle("deleting feedback, please wait");
                        pd.show();
                        db.collection("AllFeedbacks")
                                .document(modelList.get(index).getId())
                                .delete()
                                .addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        pd.dismiss();
                                        Toast.makeText(ShowAllFeedbacks.this, "feedback deleted", Toast.LENGTH_SHORT).show();
                                    }
                                })
                                .addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        pd.dismiss();
                                        Toast.makeText(ShowAllFeedbacks.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                });
                        Intent intent = new Intent(ShowAllFeedbacks.this,ShowAllFeedbacks.class);
                        startActivity(intent);
                        finish();
                        pd.dismiss();
                        Toast.makeText(ShowAllFeedbacks.this, "feedback deleted", Toast.LENGTH_SHORT).show();
                        showAllFeedback();
                    }
                });
                builder.setButton(AlertDialog.BUTTON_NEGATIVE, "No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        pd.dismiss();
                        Intent intent = new Intent(ShowAllFeedbacks.this,ShowAllFeedbacks.class);
                        startActivity(intent);
                        finish();
                    }
                });
                builder.show();
            }
            else {
                AlertDialog builder = new AlertDialog.Builder(ShowAllFeedbacks.this).create();
                builder.setMessage("you are user you cannot delete it!!");
                builder.setButton(AlertDialog.BUTTON_POSITIVE, "Ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(ShowAllFeedbacks.this,ShowAllFeedbacks.class);
                        startActivity(intent);
                        finish();
                    }
                });
                builder.show();
            }
        }
    }

    public void searchFeedback(){
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchFeedbackData(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void searchFeedbackData(String query) {
        pd.setTitle("searching data, please wait");
        pd.show();
        db.collection("AllFeedbacks")
                .whereEqualTo("search",query.toLowerCase())
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        modelList.clear();
                        pd.dismiss();
                        pd.dismiss();
                        for (DocumentSnapshot doc: task.getResult()){
                            Model model =new Model(doc.getString("id"),
                                    doc.getString("name_of_user"),
                                    doc.getString("feedbacks"),
                                    doc.getString("replys"));
                            modelList.add(model);
                        }
                        adapter = new CustomAdapter(ShowAllFeedbacks.this,modelList);
                        allfeedbacksRecycleview.setAdapter(adapter);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(ShowAllFeedbacks.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

}