package com.tufancoder.modernayok.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.adapter.ShaheedAdapter;
import com.tufancoder.modernayok.model.ShaheedModel;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class InjureeFragment extends Fragment {

    ShimmerFrameLayout shimmerFrameLayout;
    private RecyclerView recyclerView;
    private ShaheedAdapter adapter;
    private List<ShaheedModel> itemList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_common, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        shimmerFrameLayout = view.findViewById(R.id.shimmer);
        shimmerFrameLayout.startShimmer();
        recycler();
        return view;
    }

    private void recycler() {
        recyclerView.setHasFixedSize(true);

        StaggeredGridLayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);

        String link = MyMethod.ROOT_URL + "injuree.php";
        MyMethod.jsonArrayRequest(getContext(), link, response -> {
            try {
                itemList = new ArrayList<>();
                for (int i = 0; i < response.length(); i++) {
                    JSONObject ob = response.getJSONObject(i);

                    itemList.add(new ShaheedModel(
                            ob.getInt("id"),
                            ob.getString("name"),
                            ob.getString("occupation"),
                            ob.getString("details"),
                            ob.getString("date"),
                            ob.getString("image")
                    ));
                }
                adapter = new ShaheedAdapter(getContext(), itemList, true);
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