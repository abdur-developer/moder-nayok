package com.tufancoder.modernayok.adapter;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.like.LikeButton;
import com.like.OnLikeListener;
import com.squareup.picasso.Picasso;
import com.tufancoder.modernayok.PostActivity;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.model.FeedModel;
import com.tufancoder.modernayok.model.NewsModel;
import com.tufancoder.modernayok.others.MyMethod;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class FeedAdapter extends RecyclerView.Adapter<FeedAdapter.MyViewHolder> {

    private final Context context;
    private final ArrayList<FeedModel> mainList = new ArrayList<>();
    List<FeedModel> postList;
    ArrayList<NewsModel> newsList;

    public FeedAdapter(Context context, List<FeedModel> postList, ArrayList<NewsModel> newsList) {
        this.postList = postList;
        this.newsList = newsList;
        this.context = context;
        if (mainList != null) mainList.clear();

        for (int i = postList.size(); i > 0; i--) {
            mainList.add(postList.get(i - 1));
        }
        for (int i = 0; i < newsList.size(); i++) {
            NewsModel model = newsList.get(i);
            mainList.add(
                    new FeedModel(
                            "" + i, "0",
                            model.getTitle(),
                            getRandom(),
                            model.getPubDate(),
                            model.getImageUrl(),
                            model.getSourceIcon(),
                            model.getSourceName(),
                            model.getSourceId(),
                            "news"
                    )
            );
        }

    }

    private String getTime(String time) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            LocalDateTime givenDateTime = LocalDateTime.parse(time, formatter);

            // Get current date-time
            ZonedDateTime now = ZonedDateTime.now(ZoneId.systemDefault());

            return getTimeDifference(givenDateTime.atZone(ZoneId.systemDefault()), now);
        }
        return time;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public String getTimeDifference(Temporal past, Temporal now) {
        long days = ChronoUnit.DAYS.between(past, now);
        if (days >= 30) {
            long months = days / 30;
            return months + " month" + (months > 1 ? "s" : "") + " ago";
        }

        if (days >= 1) {
            return days + " day" + (days > 1 ? "s" : "") + " ago";
        }

        long hours = ChronoUnit.HOURS.between(past, now);
        if (hours >= 1) {
            return hours + " hour" + (hours > 1 ? "s" : "") + " ago";
        }

        long minutes = ChronoUnit.MINUTES.between(past, now);
        return minutes + " minute" + (minutes > 1 ? "s" : "") + " ago";
    }

    private String getRandom() {
        int i = (int) (Math.random() * (71)) + 30;
        return String.valueOf(i);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.raw_feed_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        FeedModel model = mainList.get(position);
        holder.text.setText(model.getText());
        holder.name.setText(model.getName());
        holder.username.setText(model.getUsername());
        holder.heard.setText(model.getHeardString());
        holder.time.setText(getTime(model.getTime()));

        Picasso.get().load(model.getPost_img()).placeholder(R.drawable.placeholder).error(R.drawable.placeholder).into(holder.post_img);
        Picasso.get().load(model.getUser_img()).placeholder(R.drawable.profile).error(R.drawable.profile).into(holder.user_img);

        AtomicReference<String> url = new AtomicReference<>(MyMethod.ROOT_URL + "heard.php?user=" + MyMethod.ID + "&post=" + model.getPost_id() + "&action=");

        AtomicBoolean isLiked = new AtomicBoolean(false);
        if (Objects.equals(model.getType(), "post")) {
            request(url.get() + 2, response -> {
                Log.d("xxxxxxxxxxxxxxx", url.get() + 2);
                if (response.contains("1")) {
                    isLiked.set(true);
                    holder.heart_btn.setLiked(true);
                }
            });
        }
        //================================================================
        holder.heart_btn.setOnLikeListener(new OnLikeListener() {
            @Override
            public void liked(LikeButton likeButton) {
                request(url.get() + 1, response -> {
                    model.setHeard(model.getHeardInt() + 1);
                    holder.heard.setText(model.getHeardString());
                });
            }

            @Override
            public void unLiked(LikeButton likeButton) {
                request(url.get() + 0, response -> {
                    model.setHeard(model.getHeardInt() - 1);
                    holder.heard.setText(model.getHeardString());
                });
            }

        });
        //================================================================
        holder.itemView.setOnClickListener(v -> context.startActivity(new Intent(context, PostActivity.class)));
    }

    private void request(String link, MyMethod.StringListener listener) {
        StringRequest request2 = new StringRequest(Request.Method.GET, link,
                listener::onEvent,
                error -> MyMethod.wrongToast(context));

        RequestQueue queue2 = Volley.newRequestQueue(context);
        queue2.add(request2);
    }

    @Override
    public int getItemCount() {
        return mainList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView text, name, username, heard, time;
        ImageView post_img, user_img;
        LikeButton heart_btn;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.text);
            name = itemView.findViewById(R.id.name);
            username = itemView.findViewById(R.id.username);
            post_img = itemView.findViewById(R.id.imagePost);
            user_img = itemView.findViewById(R.id.profileImg);
            heard = itemView.findViewById(R.id.heart);
            heart_btn = itemView.findViewById(R.id.heartBtn);
            time = itemView.findViewById(R.id.time);
        }
    }
}

