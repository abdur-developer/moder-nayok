package com.tufancoder.modernayok.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.android.volley.Request;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.adapter.FeedAdapter;
import com.tufancoder.modernayok.model.FeedModel;
import com.tufancoder.modernayok.model.NewsModel;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FeedFragment extends Fragment {
    ShimmerFrameLayout shimmerFrameLayout;
    private RecyclerView recyclerView;
    private List<FeedModel> postList;
    private ArrayList<NewsModel> newsList = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_common, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        shimmerFrameLayout = view.findViewById(R.id.shimmer);
        shimmerFrameLayout.startShimmer();
        recyclerPost();
        return view;
    }

    private void recyclerPost() {

        String link = MyMethod.ROOT_URL + "post.php";
        MyMethod.jsonArrayRequest(getContext(), link, response -> {
            recyclerView.setHasFixedSize(true);

            StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(1, StaggeredGridLayoutManager.VERTICAL);
            recyclerView.setLayoutManager(layoutManager);
            try {
                postList = new ArrayList<>();
                for (int i = 0; i < response.length(); i++) {
                    JSONObject ob = response.getJSONObject(i);

                    postList.add(new FeedModel(
                            ob.getString("id"),
                            ob.getString("user_id"),
                            ob.getString("text"),
                            ob.getString("heard"),
                            ob.getString("time"),
                            ob.getString("img_url"),
                            ob.getString("profile_img"),
                            ob.getString("name"),
                            ob.getString("username"),
                            "post"
                    ));
                }
                recyclerNews();
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }
        }, error -> MyMethod.wrongToast(getContext()));

    }

    private void recyclerNews() {


        MyMethod.objectRequest(getContext(), Request.Method.GET, MyMethod.NEWS_API, null, response -> {
            try {
                JSONArray resultsArray = response.getJSONArray("results");

                for (int i = 0; i < resultsArray.length(); i++) {
                    JSONObject newsObject = resultsArray.getJSONObject(i);

                    String title = newsObject.optString("title");
                    String description = newsObject.optString("description");
                    String pubDate = newsObject.optString("pubDate");
                    String imageUrl = newsObject.optString("image_url");
                    String sourceId = newsObject.optString("source_id");
                    String sourceName = newsObject.optString("source_name");
                    String sourceUrl = newsObject.optString("source_url");
                    String sourceIcon = newsObject.optString("source_icon");

                    NewsModel newsModel = new NewsModel(title, description, pubDate, imageUrl, sourceId, sourceName, sourceUrl, sourceIcon);
                    newsList.add(newsModel);
                }
                FeedAdapter adapter = new FeedAdapter(getContext(), postList, newsList);
                recyclerView.setVisibility(View.VISIBLE);
                recyclerView.setAdapter(adapter);
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);

            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }
        }, error -> MyMethod.wrongToast(getContext()));

    }
}