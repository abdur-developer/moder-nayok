package com.tufancoder.modernayok.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.tufancoder.modernayok.AbuSaidActivity;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.SangbadikActivity;
import com.tufancoder.modernayok.model.ShaheedModel;

import java.util.List;

public class ShaheedAdapter extends RecyclerView.Adapter<ShaheedAdapter.MyViewHolder> {

    private final Context context;
    private final List<ShaheedModel> itemList;
    private boolean isInjury = false;

    public ShaheedAdapter(Context context, List<ShaheedModel> itemList, boolean isInjury) {
        this.context = context;
        this.itemList = itemList;
        this.isInjury = isInjury;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.raw_shaheed_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ShaheedModel item = itemList.get(position);
        holder.name.setText(item.getName());
        holder.occupation.setText(item.getOccupation());
        holder.date.setText(item.getDate());
        holder.id.setText(item.getId());
        holder.place.setText(item.getInstitution());
        Picasso.get().load(item.getImage_url()).into(holder.imageView);

        holder.itemView.setOnClickListener(v->{
            if(isInjury) context.startActivity(new Intent(context, SangbadikActivity.class));
            else context.startActivity(new Intent(context, AbuSaidActivity.class));
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView name, occupation, date, place, id;
        ImageView imageView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            id = itemView.findViewById(R.id.tv_count);
            occupation = itemView.findViewById(R.id.occupation);
            date = itemView.findViewById(R.id.tv_date);
            place = itemView.findViewById(R.id.tv_place);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}

