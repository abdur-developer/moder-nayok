package com.tufancoder.modernayok.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.fragment.EditProfileFragment;
import com.tufancoder.modernayok.fragment.NeedAccountFragment;
import com.tufancoder.modernayok.fragment.PolicyFragment;
import com.tufancoder.modernayok.fragment.ReportFragment;
import com.tufancoder.modernayok.fragment.SettingFragment;
import com.tufancoder.modernayok.others.MyMethod;

import java.util.Objects;

public class OthersActivity extends AppCompatActivity {
    public static int SETTING_FRAGMENT = 0;
    public static int EDIT_FRAGMENT = 1;
    public static int GET_INT = SETTING_FRAGMENT;
    private TextView tv_title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_others);
        tv_title = findViewById(R.id.tv_title);

        if (GET_INT == EDIT_FRAGMENT) replace("Edit Profile", new EditProfileFragment(), true);
        else replace("Setting", new SettingFragment(), false);

    }

    private void replace(String title, Fragment fragment, boolean isRequire) {
        if (isRequire && Objects.equals(MyMethod.ID, "-1")) {
            fragment = new NeedAccountFragment();
        }

        tv_title.setText(title);
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        fragmentTransaction.setCustomAnimations(
                        R.anim.slide_in,  // enter
                        R.anim.fade_out,  // exit
                        R.anim.fade_in,   // popEnter
                        R.anim.slide_out  // popExit
                ).replace(R.id.frame_layout, fragment)
                .addToBackStack(null)
                .commit();
    }

    public void EditProfile(View view) {
        replace("Edit Profile", new EditProfileFragment(), true);
    }

    public void PrivacyPolicy(View view) {
        replace("Privacy Policy", new PolicyFragment(), false);
    }

    public void ReportProblem(View view) {
        replace("Report a Problem", new ReportFragment(), false);
    }

    public void LogOut(View view) {
        MyMethod.ID = "-1";
        SharedPreferences preferences = getSharedPreferences(getString(R.string.app_name), Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.apply();
        startActivity(new Intent(this, DashboardActivity.class));
    }

    public void Back(View view) {
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }
}