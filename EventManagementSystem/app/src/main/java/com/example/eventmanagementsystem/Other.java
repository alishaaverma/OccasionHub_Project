package com.example.eventmanagementsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class Other extends AppCompatActivity {

    TextInputLayout textInputLayout,choose_persons;
    TextInputEditText occasiontype;
    MaterialAutoCompleteTextView number_of_person;
    MaterialAutoCompleteTextView totalprice;
    Button submitdata;
    TextView seetotal;
    int plate_charge=450;
    int total=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_other);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textInputLayout=findViewById(R.id.inputlayout);
        choose_persons=findViewById(R.id.chooseperson);
        occasiontype=findViewById(R.id.occasiontype);
        number_of_person=findViewById(R.id.numberofpersons);
        totalprice=findViewById(R.id.totalprice);
        seetotal=findViewById(R.id.seetotal);
        submitdata=findViewById(R.id.btnsubmitdata);

        seetotal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (number_of_person.getText().toString().isEmpty()){
                    choose_persons.setError("please select an option");
                }
                else {
                    int personno = Integer.parseInt(String.valueOf(number_of_person.getText()));
                    total=personno*plate_charge;
                    String totals = new String(String.valueOf(total));
                    totalprice.setText(totals);
                    seetotal.setVisibility(View.INVISIBLE);
                    number_of_person.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Other.this,Other.class);
                            startActivity(intent);
                        }
                    });
                }
            }
        });

        submitdata.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String otype = new String(occasiontype.getText().toString());
                String nperson = new String(number_of_person.getText().toString());

                if (number_of_person.getText().toString().isEmpty()){
                    choose_persons.setError("please select an option");
                }
                else if (occasiontype.getText().toString().isEmpty()) {
                    occasiontype.setError("please enter your occasion type");
                }
                else {
                    Intent intent = new Intent(Other.this, BookingForm.class);
                    intent.putExtra("occasion_type", otype);
                    intent.putExtra("number_of_persons", nperson);
                    startActivity(intent);
                }
            }
        });

    }

}