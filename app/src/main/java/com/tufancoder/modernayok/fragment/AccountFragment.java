package com.tufancoder.modernayok.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.squareup.picasso.Picasso;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.activity.OthersActivity;
import com.tufancoder.modernayok.model.AccountModel;
import com.tufancoder.modernayok.model.FeedModel;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AccountFragment extends Fragment {

    ImageView img_profile, img_camera;
    TextView name, username, location;
    Button edit_btn;
    GridView gridView;
    ArrayList<FeedModel> itemList;
    ShimmerFrameLayout shimmerFrameLayout;
    ImageView noDataImg;
    ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult()
            , result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent intent = result.getData();
                    assert intent != null;
                    Uri uri = intent.getData();
                    try {
                        Bitmap bitmap = MediaStore.Images.Media
                                .getBitmap(getContext().getContentResolver(), uri);
                        upload(bitmap);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_account, container, false);
        init(view);

        view.findViewById(R.id.edit_btn).setOnClickListener(v -> {
            OthersActivity.GET_INT = OthersActivity.EDIT_FRAGMENT;
            startActivity(new Intent(getContext(), OthersActivity.class));
        });
        shimmerFrameLayout.startShimmer();
        request();
        requestAllPost();

        onclick();
        return view;
    }

    private void request() {
        String link = MyMethod.ROOT_URL + "profile.php?id=" + MyMethod.ID;

        MyMethod.jsonArrayRequest(getContext(), link, response -> {
            try {
                JSONObject ob = response.getJSONObject(0);
                MyMethod.account = new AccountModel(
                        ob.getString("id"),
                        ob.getString("name"),
                        ob.getString("username"),
                        ob.getString("email"),
                        ob.getString("district"),
                        ob.getString("country"),
                        ob.getString("time"),
                        ob.getString("profile_img")
                );
                setText();
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }
        }, error -> {
            MyMethod.wrongToast(getContext());
        });
    }

    private void requestAllPost() {
        String link = MyMethod.ROOT_URL + "post.php?id=" + MyMethod.ID;
        MyMethod.jsonArrayRequest(getContext(), link, response -> {
            try {
                itemList = new ArrayList<>();
                for (int i = 0; i < response.length(); i++) {
                    JSONObject ob = response.getJSONObject(i);

                    itemList.add(new FeedModel(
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
                if (!itemList.isEmpty()) {
                    MyAdapter adapter = new MyAdapter();
                    gridView.setVisibility(View.VISIBLE);
                    gridView.setAdapter(adapter);
                } else {
                    noDataImg.setVisibility(View.VISIBLE);
                }
                shimmerFrameLayout.stopShimmer();
                shimmerFrameLayout.setVisibility(View.GONE);
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }
        }, error -> {
            MyMethod.wrongToast(getContext());
        });
    }

    private void init(View v) {
        img_profile = v.findViewById(R.id.img_profile);
        img_camera = v.findViewById(R.id.img_camera);
        name = v.findViewById(R.id.tv_name);
        username = v.findViewById(R.id.username);
        location = v.findViewById(R.id.location);
        edit_btn = v.findViewById(R.id.edit_btn);
        gridView = v.findViewById(R.id.gridView);
        shimmerFrameLayout = v.findViewById(R.id.shimmer);
        noDataImg = v.findViewById(R.id.noDataImg);
    }

    private void setText() {
        Picasso.get().load(MyMethod.account.getProfile_img()).placeholder(R.drawable.profile).error(R.drawable.profile).into(img_profile);
        name.setText(MyMethod.account.getName());
        username.setText(MyMethod.account.getUsername());
        location.setText(MyMethod.account.getAddress());
    }

    private void onclick() {
        img_camera.setOnClickListener(v -> {
            ImagePicker.with(requireActivity()).maxResultSize(1000, 700).compress(1024)
                    .createIntent(intent -> {
                        imagePickerLauncher.launch(intent);
                        return null;
                    });
        });
    }

    private void upload(Bitmap bitmap) {
        ProgressDialog dialog = new ProgressDialog(getContext());
        dialog.setCancelable(false);
        dialog.setMessage("Loading...");
        dialog.show();
        //======================================
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream);
        byte[] imgByte = outputStream.toByteArray();
        String img_data = Base64.encodeToString(imgByte, Base64.DEFAULT);
        //======================================
        StringRequest request = new StringRequest(Request.Method.POST, MyMethod.ROOT_URL + "upload_image.php", response -> {
            if (response.contains("Successfully update")) {
                img_profile.setImageBitmap(bitmap);
            }
            Toast.makeText(getContext(), response, Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        }, error -> {
            MyMethod.wrongToast(getContext());
            dialog.dismiss();
        }) {
            @Nullable
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> map = new HashMap<>();
                map.put("id", MyMethod.ID);
                map.put("old_img", MyMethod.account.getOld_img());
                map.put("image", img_data);
                map.put("key", "123456");
                return map;
            }
        };
        RequestQueue queue = Volley.newRequestQueue(getContext());
        queue.add(request);
    }

    private class MyAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return itemList.size();
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            @SuppressLint("ViewHolder")
            View view = LayoutInflater.from(getContext()).inflate(R.layout.raw_post_img, parent, false);

            ImageView imageView = view.findViewById(R.id.image);
            TextView count = view.findViewById(R.id.count);

            FeedModel m = itemList.get(position);
            count.setText(m.getHeardString());
            Picasso.get().load(m.getPost_img()).placeholder(R.drawable.placeholder).error(R.drawable.placeholder).into(imageView);
            return view;
        }
    }

}
