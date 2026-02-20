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

public class LoginFragment extends Fragment {

    TextInputEditText username, password;
    String st_username, st_password;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_login, container, false);
        init(view);


        view.findViewById(R.id.btn_sign_in).setOnClickListener(v -> {
            if (isEmpty()) {
                Toast.makeText(getContext(), "Fillip all input filed", Toast.LENGTH_SHORT).show();
                return;
            }
            setString();

            if (MyMethod.isUsernameValid(getContext(), st_username) && MyMethod.isPasswordValid(getContext(), st_password)) {
                JSONObject object = new JSONObject();
                try {
                    object.put("username", st_username);
                    object.put("password", st_password);
                    object.put("key", "123456");
                } catch (JSONException e) {
                    MyMethod.wrongToast(getContext());
                }

                objRequest(object);
            }


        });
        return view;
    }

    private void objRequest(JSONObject object) {
        ProgressDialog dialog = new ProgressDialog(getContext());
        dialog.setCancelable(false);
        dialog.setMessage("Loading...");
        dialog.show();
        String link = MyMethod.ROOT_URL + "login.php";
        MyMethod.objectRequest(getContext(), Request.Method.POST, link, object, response -> {
            try {
                String type = response.getString("type");
                String message = response.getString("mess");

                Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();

                if (type.equals("success")) {
                    MyMethod.setId(response.getString("id"), getContext());
                    getContext().startActivity(new Intent(getContext(), DashboardActivity.class));
                }
                dialog.dismiss();
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
                dialog.dismiss();
            }
        }, error -> {
            MyMethod.wrongToast(getContext());
            dialog.dismiss();
        });
    }

    private void setString() {
        st_username = Objects.requireNonNull(username.getText()).toString().trim();
        st_password = Objects.requireNonNull(password.getText()).toString().trim();
    }

    private void init(View v) {
        username = v.findViewById(R.id.editTextUserName);
        password = v.findViewById(R.id.editTextPassword);
    }

    private boolean isEmpty() {
        return username.getText() == null || password.getText() == null;
    }
}
