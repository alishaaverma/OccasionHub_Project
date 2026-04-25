package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TimePicker;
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
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public class BookingForm extends AppCompatActivity {

    TextInputLayout textInputLayout,choose_persons,layoutchoosetime,layoutchoosedate;
    MaterialAutoCompleteTextView selectoccasiontype,numberofpersons;
    TextInputEditText choosetime,choosedate,youremail,yourname,youphoneno,youraddress;
    Button btnsubmitbookingform;
    TimePickerDialog timePickerDialog;
    Calendar calendar;
    int currentMinute,currentHour;
    String amPm;
    FirebaseAuth auth;
    FirebaseFirestore db;
    ProgressDialog pd;
    String typeofoccassion,no_of_person;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_booking_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        pd = new ProgressDialog(this);
        auth = FirebaseAuth.getInstance();
        textInputLayout=findViewById(R.id.inputlayout);
        selectoccasiontype=findViewById(R.id.inputoccasiontype);
        choose_persons=findViewById(R.id.chooseperson);
        numberofpersons=findViewById(R.id.choosenumberofpersons);
        layoutchoosetime=findViewById(R.id.layoutchoosetime);
        choosetime=findViewById(R.id.choosetime);
        layoutchoosedate=findViewById(R.id.layoutchoosedate);
        choosedate=findViewById(R.id.choosedate);
        youremail=findViewById(R.id.youremail);
        yourname=findViewById(R.id.yourname);
        youphoneno=findViewById(R.id.yourphoneno);
        youraddress=findViewById(R.id.youraddress);
        btnsubmitbookingform=findViewById(R.id.btnsubmitbooking);

        FirebaseUser user = auth.getCurrentUser();
        if (user != null){
            String email = user.getEmail();
            youremail.setText(email);
        }

        typeofoccassion=getIntent().getStringExtra("occasion_type");
        no_of_person=getIntent().getStringExtra("number_of_persons");
        selectoccasiontype.setText(typeofoccassion);
        numberofpersons.setText(no_of_person);


        choosetime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar = Calendar.getInstance();
                currentHour = calendar.get(Calendar.HOUR_OF_DAY);
                currentMinute = calendar.get(Calendar.MINUTE);
                timePickerDialog = new TimePickerDialog(BookingForm.this, new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int hourOfDay, int minute) {
                        if (hourOfDay>=12){
                            amPm = "PM";
                        }else {
                            amPm = "AM";
                        }
                        choosetime.setText(MessageFormat.format("{0}:{1}{2}", hourOfDay, minute, amPm));
                    }
                },currentHour,currentMinute,false);
                timePickerDialog.show();
            }
        });

        choosedate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calendar = Calendar.getInstance();
                new DatePickerDialog(BookingForm.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        calendar.set(Calendar.YEAR,year);
                        calendar.set(Calendar.MONTH,month);
                        calendar.set(Calendar.DAY_OF_MONTH,dayOfMonth);

                        String myFormat = "dd-MMM-YYYY";
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(myFormat, Locale.US);
                        choosedate.setText(simpleDateFormat.format(calendar.getTime()));

                    }
                }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });

        btnsubmitbookingform.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pd.setTitle("submitting booking form, please wait");
                pd.show();

                String personName=yourname.getText().toString().trim();
                String personEmail=youremail.getText().toString().trim();
                String mobileNo=youphoneno.getText().toString().trim();
                String selectOccasionType=selectoccasiontype.getText().toString().trim();
                String selectNumberOfPersons=numberofpersons.getText().toString().trim();
                String bookingTime=choosetime.getText().toString().trim();
                String bookingDate=choosedate.getText().toString().trim();
                String personAddress=youraddress.getText().toString().trim();
                submitBookingForms(personName,personEmail,mobileNo,selectOccasionType,selectNumberOfPersons,bookingTime,bookingDate,personAddress);

            }

            private void submitBookingForms(String personName, String personEmail, String mobileNo, String selectOccasionType, String selectNumberOfPersons, String bookingTime, String bookingDate, String personAddress) {
                String booking_status = "pending...";
                String booking_id = UUID.randomUUID().toString();
                Map<String, Object> docs = new HashMap<>();
                docs.put("booking_id", booking_id);
                docs.put("name", personName);
                docs.put("email", personEmail);
                docs.put("mobile_number", mobileNo);
                docs.put("occasion_type", selectOccasionType);
                docs.put("number_of_persons", selectNumberOfPersons);
                docs.put("booking_time", bookingTime);
                docs.put("booking_date", bookingDate);
                docs.put("address", personAddress);
                docs.put("status", booking_status);
                docs.put("search",personEmail.toLowerCase());

                if (!personName.isEmpty() && !personEmail.isEmpty() && !mobileNo.isEmpty() && !selectOccasionType.isEmpty() && !selectNumberOfPersons.isEmpty() && !bookingTime.isEmpty() && !bookingDate.isEmpty() && !personAddress.isEmpty()){
                    db.collection("AllBookingDatas").document(booking_id).set(docs)
                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
                                    pd.dismiss();
                                    Toast.makeText(BookingForm.this, "Booking data sent!!", Toast.LENGTH_SHORT).show();
                                    AlertDialog builder = new AlertDialog.Builder(BookingForm.this).create();
                                    builder.setMessage("now proceed to services, choose decuration and give the dinner plan");
                                    builder.setButton(AlertDialog.BUTTON_POSITIVE, "OK", new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            Intent intent = new Intent(BookingForm.this,ServicesPage.class);
                                            startActivity(intent);
                                            finish();
                                        }
                                    });
                                    builder.setButton(AlertDialog.BUTTON_NEGATIVE, "Cancel", new DialogInterface.OnClickListener() {
                                        @Override
                                        public void onClick(DialogInterface dialog, int which) {
                                            Intent intent = new Intent(BookingForm.this,StatusShown.class);
                                            startActivity(intent);
                                            finish();
                                        }
                                    });
                                    builder.show();
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    pd.dismiss();
                                    Toast.makeText(BookingForm.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(BookingForm.this,Birthday.class);
                                    startActivity(intent);
                                    finish();
                                }
                            });
                }
                else {
                    pd.dismiss();
                    Toast.makeText(BookingForm.this, "please fill all blocks!!", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}