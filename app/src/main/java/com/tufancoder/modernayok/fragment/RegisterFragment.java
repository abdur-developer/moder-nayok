package com.tufancoder.modernayok.fragment;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.android.volley.Request;
import com.google.android.material.textfield.TextInputEditText;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.activity.DashboardActivity;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class RegisterFragment extends Fragment {
    TextInputEditText name, username, email, password, district, country;
    String st_name, st_username, st_email, st_password, st_district, st_country;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_register, container, false);

        init(view);


        view.findViewById(R.id.btn_sign_up).setOnClickListener(v -> {
            if (isEmpty()) {
                Toast.makeText(getContext(), "Fillip all input filed", Toast.LENGTH_SHORT).show();
                return;
            }
            setString();
            if (MyMethod.isUsernameValid(getContext(), st_username) && MyMethod.isEmailValid(getContext(), st_email) && MyMethod.isPasswordValid(getContext(), st_password))
                objectRequest();

        });

        return view;
    }

    private void objectRequest() {
        ProgressDialog dialog = new ProgressDialog(getContext());
        dialog.setCancelable(false);
        dialog.setMessage("Loading...");
        dialog.show();


        String link = MyMethod.ROOT_URL + "signup.php";
        JSONObject ob = new JSONObject();
        try {
            ob.put("name", st_name);
            ob.put("username", st_username);
            ob.put("email", st_email);
            ob.put("password", st_password);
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

    private void setString() {
        st_name = Objects.requireNonNull(name.getText()).toString().trim();
        st_username = Objects.requireNonNull(username.getText()).toString().trim();
        st_email = Objects.requireNonNull(email.getText()).toString().trim();
        st_password = Objects.requireNonNull(password.getText()).toString().trim();
        st_district = Objects.requireNonNull(district.getText()).toString().trim();
        st_country = Objects.requireNonNull(country.getText()).toString().trim();
    }

    private void init(View v) {
        name = v.findViewById(R.id.editTextName);
        username = v.findViewById(R.id.editTextUserName);
        email = v.findViewById(R.id.editTextEmail);
        password = v.findViewById(R.id.editTextPassword);
        district = v.findViewById(R.id.editDistrict);
        country = v.findViewById(R.id.editTextCountry);
    }

    private boolean isEmpty() {
        return name.getText() == null || username.getText() == null || email.getText() == null || password.getText() == null || district.getText() == null || country.getText() == null;
    }
}