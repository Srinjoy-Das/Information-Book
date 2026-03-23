package com.srinjoy.informationbook.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.srinjoy.informationbook.ModelClass;
import com.srinjoy.informationbook.R;
import com.srinjoy.informationbook.activies.MuseumsActivity;
import com.srinjoy.informationbook.activies.PmlstActivity;
import com.srinjoy.informationbook.activies.statesActivity;
import com.srinjoy.informationbook.activies.wondersActivity;

import java.util.ArrayList;

public class AdapterClass extends RecyclerView.Adapter<AdapterClass.CardViewHolder>{

    private ArrayList<ModelClass> modelList;
    private Context context;

    public AdapterClass(ArrayList<ModelClass> modelList, Context context) {
        this.modelList = modelList;
        this.context = context;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_design,parent,false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, @SuppressLint("RecyclerView") int position) {

        ModelClass model = modelList.get(position);
        holder.textViewSplash.setText(model.getCatagoryName());
        holder.imageViewSplash.setImageResource(context.getResources()
                .getIdentifier(model.getImageName(),"drawable",context.getPackageName()));


        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(position == 0){
                    Intent intent = new Intent(context, MuseumsActivity.class);
                    context.startActivity(intent);
                }
                if(position == 1){
                    Intent intent = new Intent(context, PmlstActivity.class);
                    context.startActivity(intent);
                }
                if(position == 2){
                    Intent intent = new Intent(context, statesActivity.class);
                    context.startActivity(intent);
                }
                if(position == 3){
                    Intent intent = new Intent(context, wondersActivity.class);
                    context.startActivity(intent);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }

    public class CardViewHolder extends RecyclerView.ViewHolder {

        private TextView textViewSplash;
        private ImageView imageViewSplash;
        private CardView cardView;
        public CardViewHolder(@NonNull View itemView) {
            super(itemView);

            textViewSplash = itemView.findViewById(R.id.textViewSplash);
            imageViewSplash = itemView.findViewById(R.id.imageViewSplash);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }
}
