package com.example.eventmanagementsystem;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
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
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class StatusShown extends AppCompatActivity {

    TextInputEditText b_time,b_date,your_email,your_name,your_address;
    MaterialAutoCompleteTextView occasion_type,num_persons,your_phoneno;
    TextView seeStatus;
    Button btnUpdate,btnshow;
    EditText registernumber;
    LinearLayout l_layout,r_layout;
    FirebaseFirestore db;
    ProgressDialog pd;
    String rnumber;
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_status_shown);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        pd = new ProgressDialog(this);
        your_name=findViewById(R.id.your_name);
        your_email=findViewById(R.id.your_email);
        your_phoneno=findViewById(R.id.your_phoneno);
        occasion_type=findViewById(R.id.occasion_type);
        num_persons=findViewById(R.id.no_of_person);
        b_time=findViewById(R.id.b_time);
        b_date=findViewById(R.id.b_date);
        your_address=findViewById(R.id.your_address);
        seeStatus=findViewById(R.id.seeStatus);
        btnUpdate=findViewById(R.id.btnupdate);
        btnshow=findViewById(R.id.btnshow);
        l_layout=findViewById(R.id.l_layout);
        r_layout=findViewById(R.id.r_layout);
        registernumber=findViewById(R.id.registernumber);

        btnshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                pd.setTitle("loading data, please wait");
                pd.show();

                rnumber=String.valueOf(registernumber.getText());
                if (!rnumber.isEmpty()){
                    restoreData(rnumber);
                    l_layout.setVisibility(View.INVISIBLE);
                    r_layout.setVisibility(View.VISIBLE);
                }
                else {
                    pd.dismiss();
                    Toast.makeText(StatusShown.this, "please enter mobile number", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateData();
            }
        });

    }

    private void updateData() {
        String name = String.valueOf(your_name.getText());
        String email = String.valueOf(your_email.getText());
        String bookingTime = String.valueOf(b_time.getText());
        String bookingDate = String.valueOf(b_date.getText());
        String address = String.valueOf(your_address.getText());
        db.collection("AllBookingDatas")
                .document(id)
                .update("name",name,"email",email,"booking_time",bookingTime,"booking_date",bookingDate,"address",address,"search",email.toLowerCase())
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        Toast.makeText(StatusShown.this, "your data is updated", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(StatusShown.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void restoreData(String rnumber) {
        rnumber=String.valueOf(registernumber.getText());
       db.collection("AllBookingDatas").whereEqualTo("mobile_number",rnumber)
               .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()){
                        QuerySnapshot queryDocumentSnapshots = task.getResult();
                        if (!queryDocumentSnapshots.isEmpty()){
                            DocumentSnapshot documentSnapshot = queryDocumentSnapshots.getDocuments().get(0);
                            id = documentSnapshot.getString("booking_id");
                            String name = documentSnapshot.getString("name");
                            String email = documentSnapshot.getString("email");
                            String mobileNumber = documentSnapshot.getString("mobile_number");
                            String occasionType = documentSnapshot.getString("occasion_type");
                            String numberPersons = documentSnapshot.getString("number_of_persons");
                            String bookingTime = documentSnapshot.getString("booking_time");
                            String bookingDate = documentSnapshot.getString("booking_date");
                            String address = documentSnapshot.getString("address");
                            String status = documentSnapshot.getString("status");
                            showDetails(name,email,mobileNumber,occasionType,numberPersons,bookingTime,bookingDate,address,status);
                            pd.dismiss();
                            Toast.makeText(this, "all details founded", Toast.LENGTH_SHORT).show();
                        }
                        else {
                            pd.dismiss();
                            Toast.makeText(this, "no such booking found", Toast.LENGTH_SHORT).show();
                        }
                    }else {
                        pd.dismiss();
                        Toast.makeText(this, "Error getting booking details", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(StatusShown.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void showDetails(String name, String email, String mobileNumber, String occasionType, String numberPersons, String bookingTime, String bookingDate, String address, String status) {
        your_name.setText(name);
        your_email.setText(email);
        your_phoneno.setText(mobileNumber);
        occasion_type.setText(occasionType);
        num_persons.setText(numberPersons);
        b_time.setText(bookingTime);
        b_date.setText(bookingDate);
        your_address.setText(address);
        seeStatus.setText(status);
    }
}