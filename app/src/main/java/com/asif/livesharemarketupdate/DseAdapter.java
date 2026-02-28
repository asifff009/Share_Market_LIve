package com.asif.livesharemarketupdate;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DseAdapter extends RecyclerView.Adapter<DseAdapter.ViewHolder> {

    Context context;
    ArrayList<DseModel> list;

    public DseAdapter(Context context, ArrayList<DseModel> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_dse, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        DseModel model = list.get(position);

        holder.name.setText(model.getName());
        holder.price.setText(model.getPrice());

        double changeValue = Double.parseDouble(model.getPrice_change());

        if(changeValue > 0){
            holder.change.setText("▲ " + model.getPrice_change());
            holder.change.setTextColor(Color.GREEN);
            holder.percent.setTextColor(Color.GREEN);
            holder.percent.setText(model.getPercent());

            holder.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9")); // light green
        }
        else if(changeValue < 0){
            holder.change.setText("▼ " + model.getPrice_change());
            holder.change.setTextColor(Color.RED);
            holder.percent.setTextColor(Color.RED);
            holder.percent.setText(model.getPercent());

            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFEBEE")); // light red
        }
        else{
            holder.change.setText("• " + model.getPrice_change());
            holder.change.setTextColor(Color.GRAY);
            holder.percent.setTextColor(Color.GRAY);
            holder.percent.setText(model.getPercent());

            holder.cardView.setCardBackgroundColor(Color.parseColor("#F5F5F5")); // neutral
        }
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, price, change, percent;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvName);
            price = itemView.findViewById(R.id.tvPrice);
            change = itemView.findViewById(R.id.tvChange);
            percent = itemView.findViewById(R.id.tvPercent);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }
}