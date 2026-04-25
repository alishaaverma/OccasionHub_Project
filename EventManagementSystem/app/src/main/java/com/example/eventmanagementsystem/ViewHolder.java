package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class ViewHolder extends RecyclerView.ViewHolder {

    TextView fname,afeedbacks,btnreply,btnseereply,seeallreplys;
    EditText userfeedbackreply;
    RelativeLayout f_layout;
    LinearLayout r_layout;
    RelativeLayout m_layout;
    Button btnsendreply;
    View mView;
    CardView fcardView;
    FirebaseFirestore db;
    private Context context;
    String id;
    public ViewHolder(@NonNull View itemView, Context context) {
        super(itemView);
        this.context=context;

        mView = itemView;
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mClickListener.onItemClick(v,getAdapterPosition());
            }
        });

        itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                mClickListener.onItemLongClick(v,getAdapterPosition());
                return true;
            }
        });
        db = FirebaseFirestore.getInstance();
        id=itemView.toString();
        fname=itemView.findViewById(R.id.f_name);
        afeedbacks=itemView.findViewById(R.id.feed_backs);
        userfeedbackreply=itemView.findViewById(R.id.feedbackreply);
        f_layout=itemView.findViewById(R.id.flayout);
        btnreply=itemView.findViewById(R.id.reply);
        fcardView=itemView.findViewById(R.id.cardView);
        btnseereply=itemView.findViewById(R.id.showreply);
        r_layout=itemView.findViewById(R.id.rlayout);
        seeallreplys=itemView.findViewById(R.id.seereply);
        m_layout=itemView.findViewById(R.id.mlayout);
        btnsendreply=itemView.findViewById(R.id.sendreply);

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
