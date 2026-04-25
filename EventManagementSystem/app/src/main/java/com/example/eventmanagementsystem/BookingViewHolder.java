package com.example.eventmanagementsystem;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class BookingViewHolder extends RecyclerView.ViewHolder {

    TextView name,email,mobilenumber,occasiontype,numberofpersons,bookingtime,bookingdate,address,status;
    Button btnaccept,btnreject;
    View mView;
    String id;
    public BookingViewHolder(@NonNull View itemView, Context context) {
        super(itemView);
        mView = itemView;
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick(v, getAdapterPosition());
            }
        });

        itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                mClickListener.onItemLongClick(v, getAdapterPosition());
                return true;
            }
        });

        id=itemView.toString();
        name=itemView.findViewById(R.id.name);
        email=itemView.findViewById(R.id.email);
        mobilenumber=itemView.findViewById(R.id.phoneNumber);
        occasiontype=itemView.findViewById(R.id.bookingOccasionType);
        numberofpersons=itemView.findViewById(R.id.numberOfPerson);
        bookingtime=itemView.findViewById(R.id.bookingTime);
        bookingdate=itemView.findViewById(R.id.bookingDate);
        address=itemView.findViewById(R.id.address);
        btnaccept=itemView.findViewById(R.id.btnAccept);
        btnreject=itemView.findViewById(R.id.btnReject);
        status=itemView.findViewById(R.id.status);
    }
        private ViewHolder.ClickListener mClickListener;
        public interface ClickListener{
            void onItemClick(View view,int position);
            void onItemLongClick(View view,int position);
        }
        public void setOnClickListener(ViewHolder.ClickListener clickListener){
            mClickListener=clickListener;
    }
}
