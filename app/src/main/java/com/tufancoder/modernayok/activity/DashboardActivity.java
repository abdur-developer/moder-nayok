package com.tufancoder.modernayok.activity;

import static com.mancj.materialsearchbar.MaterialSearchBar.BUTTON_SPEECH;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mancj.materialsearchbar.MaterialSearchBar;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.fragment.AccountFragment;
import com.tufancoder.modernayok.fragment.CustomDialogFragment;
import com.tufancoder.modernayok.fragment.FeedFragment;
import com.tufancoder.modernayok.fragment.InjureeFragment;
import com.tufancoder.modernayok.fragment.NeedAccountFragment;
import com.tufancoder.modernayok.fragment.ShaheedFragment;
import com.tufancoder.modernayok.others.MyMethod;

import java.util.ArrayList;
import java.util.Objects;

public class DashboardActivity extends AppCompatActivity {
    private static final int AUDIO_REQUEST_CODE = 200;
    private MaterialSearchBar searchBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        searchBar = findViewById(R.id.searchBar);

        replaceFragment(new FeedFragment(), true);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setBackground(null);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.shoheed) replaceFragment(new ShaheedFragment(), false);
            else if (id == R.id.injuree) replaceFragment(new InjureeFragment(), false);
            else if (id == R.id.account) replaceFragment(new AccountFragment(), true);
            else replaceFragment(new FeedFragment(), true);
            return true;
        });
        //===========================================================================
        searchBar.setCardViewElevation(10);

        // Handle suggestions click
        searchBar.setOnSearchActionListener(new MaterialSearchBar.OnSearchActionListener() {
            @Override
            public void onSearchStateChanged(boolean enabled) {
            }

            @Override
            public void onSearchConfirmed(@NonNull CharSequence text) {
                goSearch(text.toString());
                searchBar.closeSearch();
            }

            @Override
            public void onButtonClicked(int buttonCode) {
                audioPermission();

                if (buttonCode == BUTTON_SPEECH) startSpeechRecognition();
            }
        });
        //===========================================================================
    }

    private void replaceFragment(Fragment fragment, boolean isRequire) {
        if (isRequire && Objects.equals(MyMethod.ID, "-1")) {
            fragment = new NeedAccountFragment();
        }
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

    private void audioPermission() {
        if (
                ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                        != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, AUDIO_REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == AUDIO_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            } else {
                Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }


    private void startSpeechRecognition() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now");
        startActivityForResult(intent, AUDIO_REQUEST_CODE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == AUDIO_REQUEST_CODE && resultCode == RESULT_OK && data != null) {
            ArrayList<String> result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (result != null && !result.isEmpty()) {
                String spokenText = result.get(0);
                goSearch(spokenText);
            }
        }
    }

    private void goSearch(String text) {
        Toast.makeText(this, "searching : " + text, Toast.LENGTH_LONG).show();
    }

    public void GoSetting(View view) {
        OthersActivity.GET_INT = OthersActivity.SETTING_FRAGMENT;
        startActivity(new Intent(this, OthersActivity.class));
    }

    public void fabButton(View view) {
        CustomDialogFragment dialog = new CustomDialogFragment();
        dialog.setCancelable(false);
        dialog.show(getSupportFragmentManager(), "CustomDialog");
    }
}