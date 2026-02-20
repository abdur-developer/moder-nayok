package com.tufancoder.modernayok.activity;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.fragment.LoginFragment;
import com.tufancoder.modernayok.fragment.RegisterFragment;

public class AuthActivity extends AppCompatActivity {
    public static Boolean isSignIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        if (isSignIn) replaceFragment(new LoginFragment());
        else replaceFragment(new RegisterFragment());

    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();

        fragmentTransaction.setCustomAnimations(
                        R.anim.slide_in,  // enter
                        R.anim.fade_out,  // exit
                        R.anim.fade_in,   // popEnter
                        R.anim.slide_out  // popExit
                ).replace(R.id.my_fragment, fragment)
                .addToBackStack(null)
                .commit();
    }

    public void Login(View view) {
        replaceFragment(new LoginFragment());
    }

    public void Register(View view) {
        replaceFragment(new RegisterFragment());
    }
}