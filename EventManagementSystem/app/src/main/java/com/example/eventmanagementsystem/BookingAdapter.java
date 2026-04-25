package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingViewHolder> {
    ShowAllBookings listActivity;
    List<BookingModel> model_List;
    FirebaseFirestore db;

    public BookingAdapter(ShowAllBookings listActivity, List<BookingModel> model_List) {
        this.listActivity = listActivity;
        this.model_List = model_List;
    }


    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View itemView= LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.booking_model_layout,viewGroup,false);
        BookingViewHolder bookingViewHolder = new BookingViewHolder(itemView,itemView.getContext());
        bookingViewHolder.setOnClickListener(new ViewHolder.ClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                String id = model_List.get(position).getBookingId();
                String name = model_List.get(position).getName();
                String email = model_List.get(position).getEmail();
                String mobilenumber = model_List.get(position).getMobileNumber();
                String occasiontype = model_List.get(position).getOccasionType();
                String numberofpersons = model_List.get(position).getNumberOfPersons();
                String bookingtime = model_List.get(position).getBookingTime();
                String bookingdate = model_List.get(position).getBookingDate();
                String address = model_List.get(position).getAddress();
                String status = model_List.get(position).getStatus();
                Toast.makeText(listActivity, id+"\n"+name+"\n"+email+"\n"+mobilenumber+"\n"+occasiontype+"\n"+numberofpersons+"\n"+bookingtime+"\n"+bookingdate+"\n"+address+"\n"+status, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onItemLongClick(View view, int position) {
                AlertDialog.Builder builder = new AlertDialog.Builder(listActivity);
                String[] options = {"Delete"};
                builder.setItems(options, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0){
                            listActivity.deleteData(position);
                        }
                    }
                }).create().show();
            }
        });
        return bookingViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        final String id = model_List.get(position).getBookingId();
        holder.name.setText(model_List.get(position).getName());
        holder.email.setText(model_List.get(position).getEmail());
        holder.mobilenumber.setText(model_List.get(position).getMobileNumber());
        holder.occasiontype.setText(model_List.get(position).getOccasionType());
        holder.numberofpersons.setText(model_List.get(position).getNumberOfPersons());
        holder.bookingtime.setText(model_List.get(position).getBookingTime());
        holder.bookingdate.setText(model_List.get(position).getBookingDate());
        holder.address.setText(model_List.get(position).getAddress());
        holder.status.setText(model_List.get(position).getStatus());

        holder.btnaccept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               String booking_status = "booking accepted";
                db=FirebaseFirestore.getInstance();
               db.collection("AllBookingDatas")
                       .document(id)
                       .update("status",booking_status)
                       .addOnCompleteListener(new OnCompleteListener<Void>() {
                           @Override
                           public void onComplete(@NonNull Task<Void> task) {
                               Toast.makeText(listActivity, "you accepted the booking", Toast.LENGTH_SHORT).show();
                               holder.btnreject.setVisibility(View.INVISIBLE);
                           }
                       })
                       .addOnFailureListener(new OnFailureListener() {
                           @Override
                           public void onFailure(@NonNull Exception e) {
                               Toast.makeText(listActivity, "there is a problem", Toast.LENGTH_SHORT).show();
                           }
                       });
            }
        });

        holder.btnreject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String booking_status = "booking rejected";
                db=FirebaseFirestore.getInstance();
                db.collection("AllBookingDatas")
                        .document(id)
                        .update("status",booking_status)
                        .addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                Toast.makeText(listActivity, "you rejected the booking", Toast.LENGTH_SHORT).show();
                                holder.btnaccept.setVisibility(View.INVISIBLE);
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(listActivity, "there is a problem", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

    }


    @Override
    public int getItemCount() {
        return model_List.size();
    }
}
