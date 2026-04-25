package com.example.eventmanagementsystem;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.InputType;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomAdapter extends RecyclerView.Adapter<ViewHolder> {

    ShowAllFeedbacks listActivity;
    List<Model> modelList;
    FirebaseFirestore db;

    public CustomAdapter(ShowAllFeedbacks listActivity, List<Model> modelList) {
        this.listActivity = listActivity;
        this.modelList = modelList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View itemView = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.model_layout,viewGroup,false);
        ViewHolder viewHolder = new ViewHolder(itemView, itemView.getContext());
        viewHolder.setOnClickListener(new ViewHolder.ClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                String id=modelList.get(position).getId();
                String name=modelList.get(position).getName();
                String feedback=modelList.get(position).getFeedback();
                String reply=modelList.get(position).getReply();
                Toast.makeText(listActivity, id+"\n"+name+"\n"+feedback+"\n"+reply, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onItemLongClick(View view, int position) {
                AlertDialog.Builder builder = new AlertDialog.Builder(listActivity);
                String[] options = {"Delete"};
                builder.setItems(options, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0){
                            listActivity.deleteFeedback(position);
                        }
                    }
                }).create().show();
            }

        });
        return viewHolder;
    }



    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        viewHolder.fname.setText(modelList.get(i).getName());
        viewHolder.afeedbacks.setText(modelList.get(i).getFeedback());
        viewHolder.seeallreplys.setText(modelList.get(i).getReply());
        final String id = modelList.get(i).getId();

        viewHolder.btnreply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewHolder.f_layout.setVisibility(TextView.VISIBLE);
                viewHolder.btnreply.setVisibility(ImageView.INVISIBLE);
                viewHolder.btnseereply.setVisibility(ImageView.INVISIBLE);
            }
        });

        viewHolder.fcardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewHolder.f_layout.setVisibility(TextView.INVISIBLE);
                viewHolder.r_layout.setVisibility(TextView.INVISIBLE);
                viewHolder.btnreply.setVisibility(ImageView.VISIBLE);
                viewHolder.btnseereply.setVisibility(ImageView.VISIBLE);
            }
        });

        viewHolder.btnseereply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewHolder.r_layout.setVisibility(TextView.VISIBLE);
                viewHolder.btnseereply.setVisibility(ImageView.INVISIBLE);
                viewHolder.btnreply.setVisibility(ImageView.INVISIBLE);
            }
        });

        viewHolder.m_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewHolder.r_layout.setVisibility(TextView.INVISIBLE);
                viewHolder.f_layout.setVisibility(TextView.INVISIBLE);
                viewHolder.btnseereply.setVisibility(ImageView.VISIBLE);
                viewHolder.btnreply.setVisibility(ImageView.VISIBLE);
            }
        });

        viewHolder.btnsendreply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String reply=viewHolder.userfeedbackreply.getText().toString();
                if (!reply.isEmpty()){
                    db=FirebaseFirestore.getInstance();
                    db.collection("AllFeedbacks")
                            .document(id)
                            .update("replys",reply)
                            .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            Toast.makeText(listActivity, "reply sent", Toast.LENGTH_SHORT).show();
                            viewHolder.userfeedbackreply.setText("");
                        }
                    })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    Toast.makeText(listActivity, e.getMessage(), Toast.LENGTH_SHORT).show();
                                    viewHolder.userfeedbackreply.setText("");
                                }
                            });
                }
                else {
                    Toast.makeText(listActivity, "please add some text in reply section", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }
}
