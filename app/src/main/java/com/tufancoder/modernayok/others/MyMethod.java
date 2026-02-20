package com.tufancoder.modernayok.others;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.model.AccountModel;

import org.json.JSONArray;
import org.json.JSONObject;

public class MyMethod {
    public static final String ROOT_URL = "https://earningmatrix.shop/zapp/nayok/";
    public static final String NEWS_API = "https://newsdata.io/api/1/latest?country=bd&apikey=pub_51866b5e4f7f2433937094fedc246de1ba72b";
    public static String ID = "-1";
    public static AccountModel account;

    public static void setId(String id, Context context) {
        ID = id;
        SharedPreferences preferences = context.getSharedPreferences(
                context.getString(R.string.app_name),
                Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("id", id);
        editor.apply();
    }

    public static void wrongToast(Context context) {
        Toast.makeText(context, "Something wet wrong...", Toast.LENGTH_SHORT).show();
    }

    public static void jsonArrayRequest(Context context, String link, ArrayListener listener, ErrorVolley error) {
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.POST, link, null, listener::onEvent, error::onException);

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);
    }

    public static void objectRequest(Context context, int method, String link, JSONObject object, ObjectListener listener, ErrorVolley error) {
        JsonObjectRequest request = new JsonObjectRequest(method, link, object, listener::onEvent, error::onException);

        RequestQueue queue = Volley.newRequestQueue(context);
        queue.add(request);
    }

    public static boolean isUsernameValid(Context context, String username) {
        if (TextUtils.isEmpty(username)) {
            Toast.makeText(context, "Username cannot be empty.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (username.length() < 3 || username.length() > 20) {
            Toast.makeText(context, "Username must be between 3 and 20 characters.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!username.matches("[a-zA-Z0-9_]+")) {
            Toast.makeText(context, "Username can only contain letters, numbers, and underscores.", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    public static boolean isEmailValid(Context context, String email) {
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(context, "Email cannot be empty.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(context, "Invalid email format.", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    public static boolean isPasswordValid(Context context, String password) {
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(context, "Password cannot be empty.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (password.length() < 7 || password.length() > 20) {
            Toast.makeText(context, "Password must be between 7 and 20 characters", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    public interface StringListener {
        void onEvent(String response);
    }


    public interface ArrayListener {
        void onEvent(JSONArray response);
    }

    public interface ObjectListener {
        void onEvent(JSONObject response);
    }

    public interface ErrorVolley {
        void onException(VolleyError error);
    }
}
