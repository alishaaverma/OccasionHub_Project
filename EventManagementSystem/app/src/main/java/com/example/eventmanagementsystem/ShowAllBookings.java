package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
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
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class ShowAllBookings extends AppCompatActivity {

    List<BookingModel> bookingModelList = new ArrayList<>();
    RecyclerView allBookingRecycleview;
    RecyclerView.LayoutManager layoutManager;
    SearchView searchView;
    FirebaseFirestore db;
    BookingAdapter adapter;
    ProgressDialog pd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_show_all_bookings);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = FirebaseFirestore.getInstance();
        pd = new ProgressDialog(this);
        allBookingRecycleview=findViewById(R.id.allbookings_recycleview);
        searchView = findViewById(R.id.searchdata);

        allBookingRecycleview.setHasFixedSize(true);
        layoutManager=new LinearLayoutManager(this);
        allBookingRecycleview.setLayoutManager(layoutManager);

        showAllBooking();

        searchData();

    }

    private void showAllBooking() {
        pd.setTitle("all booking datas loading please wait");
        pd.show();

        db.collection("AllBookingDatas").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        bookingModelList.clear();
                        pd.dismiss();
                        for (DocumentSnapshot doc: task.getResult()){
                            BookingModel bookingModel = new BookingModel(doc.getString("booking_id"),
                                    doc.getString("name"),
                                    doc.getString("email"),
                                    doc.getString("mobile_number"),
                                    doc.getString("occasion_type"),
                                    doc.getString("number_of_persons"),
                                    doc.getString("booking_time"),
                                    doc.getString("booking_date"),
                                    doc.getString("address"),
                                    doc.getString("status"));
                            bookingModelList.add(bookingModel);
                        }
                        adapter = new BookingAdapter(ShowAllBookings.this,bookingModelList);
                        allBookingRecycleview.setAdapter(adapter);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(ShowAllBookings.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

    }

    public void  deleteData(int index){
        AlertDialog builder = new AlertDialog.Builder(ShowAllBookings.this).create();
        builder.setMessage("are you sure to delete data?");
        builder.setButton(AlertDialog.BUTTON_POSITIVE, "Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                pd.setTitle("deleting data, please wait");
                pd.show();
                db.collection("AllBookingDatas")
                        .document(bookingModelList.get(index).getBookingId())
                        .delete()
                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                pd.dismiss();
                                Toast.makeText(ShowAllBookings.this, "data deleted", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                pd.dismiss();
                                Toast.makeText(ShowAllBookings.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        });
                Intent intent = new Intent(ShowAllBookings.this,ShowAllBookings.class);
                startActivity(intent);
                finish();
                pd.dismiss();
                Toast.makeText(ShowAllBookings.this, "data deleted", Toast.LENGTH_SHORT).show();
                showAllBooking();
            }
        });
        builder.setButton(AlertDialog.BUTTON_NEGATIVE, "No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                pd.dismiss();
                Intent intent = new Intent(ShowAllBookings.this,ShowAllBookings.class);
                startActivity(intent);
                finish();
            }
        });
        builder.show();
    }

    public void searchData(){
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchBookingData(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void searchBookingData(String query) {
        pd.setTitle("searching data, please wait");
        pd.show();
        db.collection("AllBookingDatas")
                .whereEqualTo("search",query.toLowerCase())
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        bookingModelList.clear();
                        pd.dismiss();
                        for (DocumentSnapshot doc: task.getResult()){
                            BookingModel bookingModel = new BookingModel(doc.getString("booking_id"),
                                    doc.getString("name"),
                                    doc.getString("email"),
                                    doc.getString("mobile_number"),
                                    doc.getString("occasion_type"),
                                    doc.getString("number_of_persons"),
                                    doc.getString("booking_time"),
                                    doc.getString("booking_date"),
                                    doc.getString("address"),
                                    doc.getString("status"));
                            bookingModelList.add(bookingModel);
                        }
                        adapter = new BookingAdapter(ShowAllBookings.this,bookingModelList);
                        allBookingRecycleview.setAdapter(adapter);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        pd.dismiss();
                        Toast.makeText(ShowAllBookings.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}