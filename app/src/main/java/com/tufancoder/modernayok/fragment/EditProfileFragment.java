package com.tufancoder.modernayok.fragment;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.google.android.material.textfield.TextInputEditText;
import com.squareup.picasso.Picasso;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.activity.DashboardActivity;
import com.tufancoder.modernayok.model.AccountModel;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class EditProfileFragment extends Fragment {
    TextInputEditText name, district, country;
    String st_name, st_district, st_country;
    ImageView image;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edit_profile, container, false);

        init(view);

        if (MyMethod.account == null) request();
        else setText();

        view.findViewById(R.id.SaveChanged).setOnClickListener(v-> objectRequest());

        return view;
    }

    private void init(View v) {
        name = v.findViewById(R.id.editTextName);
        district = v.findViewById(R.id.editTextDistrict);
        country = v.findViewById(R.id.editTextCountry);
        image = v.findViewById(R.id.image);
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
        }, error -> MyMethod.wrongToast(getContext()));
    }

    private void setText() {
        name.setText(MyMethod.account.getName());
        district.setText(MyMethod.account.getDistrict());
        country.setText(MyMethod.account.getCountry());

        Picasso.get().load(MyMethod.account.getProfile_img()).error(R.drawable.profile).into(image);
    }

    private void objectRequest() {
        ProgressDialog dialog = new ProgressDialog(getContext());
        dialog.setCancelable(false);
        dialog.setMessage("Loading...");
        dialog.show();

        getString();

        String link = MyMethod.ROOT_URL + "edit.php";
        JSONObject ob = new JSONObject();
        try {
            ob.put("id", MyMethod.ID);
            ob.put("name", st_name);
            ob.put("district", st_district);
            ob.put("country", st_country);
            ob.put("key", "123456");
        } catch (JSONException e) {
            MyMethod.wrongToast(getContext());
        }
        MyMethod.objectRequest(getContext(), Request.Method.POST, link, ob, response -> {
            try {

                String type = response.getString("type");
                String message = response.getString("mess");

                Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();

                if (type.equals("success")) {
                    MyMethod.setId(response.getString("id"), getContext());
                    getContext().startActivity(new Intent(getContext(), DashboardActivity.class));
                }
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }
            dialog.dismiss();
        }, error -> {
            MyMethod.wrongToast(getContext());
            dialog.dismiss();
        });
    }

    private void getString() {
        st_name = Objects.requireNonNull(name.getText()).toString().trim();
        st_district = Objects.requireNonNull(district.getText()).toString().trim();
        st_country = Objects.requireNonNull(country.getText()).toString().trim();
    }
}