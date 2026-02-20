package com.tufancoder.modernayok.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInClient;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.tufancoder.modernayok.R;

public class DecisionActivity extends AppCompatActivity {

    private static final int REQ_ONE_TAP = 100;
    String TAG = "abdur_sing_in";
    private SignInClient oneTapClient;
    private BeginSignInRequest signInRequest;
    private ActivityResultLauncher<Intent> signInLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_decision);
        oneTapClient = Identity.getSignInClient(this);

        signInRequest = BeginSignInRequest.builder()

                .setPasswordRequestOptions(BeginSignInRequest.PasswordRequestOptions.builder()
                        .setSupported(true)
                        .build())

                .setGoogleIdTokenRequestOptions(BeginSignInRequest.GoogleIdTokenRequestOptions.builder()
                        .setSupported(true)
                        .setServerClientId("886043728751-2aokk03ic4olftkbulq9vmt9mec0a8jj.apps.googleusercontent.com") // TODO
                        .setFilterByAuthorizedAccounts(false)
                        .build())
                .setAutoSelectEnabled(true)
                .build();

        SignInButton google_btn = findViewById(R.id.google_btn);
        google_btn.setOnClickListener(v -> oneTapClient.beginSignIn(signInRequest)
                .addOnSuccessListener(this, result -> {
                    try {
                        startIntentSenderForResult(
                                result.getPendingIntent().getIntentSender(), REQ_ONE_TAP,
                                null, 0, 0, 0);
                    } catch (IntentSender.SendIntentException e) {
                        Log.e(TAG, "Couldn't start One Tap UI: " + e.getLocalizedMessage());
                    }
                })
                .addOnFailureListener(this, e -> Log.d(TAG, e.getLocalizedMessage())));

    }

    public void next() {
        startActivity(new Intent(this, DashboardActivity.class));
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        switch (requestCode) {
            case REQ_ONE_TAP:

                try {
                    SignInCredential credential = oneTapClient.getSignInCredentialFromIntent(data);

                    String idToken = credential.getGoogleIdToken();
                    String username = credential.getId();
                    String password = credential.getPassword();

                    Log.d(TAG, "Authentication done.\nUsername is " + username);

                    if (idToken != null) {
                        Log.d(TAG, "Got ID token.");

                    } else if (password != null) {
                        Log.d(TAG, "Got password.");

                    }
                    next();

                } catch (ApiException e) {
                    Log.d(TAG, e.toString());

                }

                break;

        }

    }

    public void signIn(View view) {
        goAuth(true);
    }

    public void signUp(View view) {
        goAuth(false);
    }

    public void asGuest(View view) {
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }

    private void goAuth(Boolean isSignIn) {
        AuthActivity.isSignIn = isSignIn;
        startActivity(new Intent(this, AuthActivity.class));
        finish();
    }
}