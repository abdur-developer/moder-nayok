package com.tufancoder.modernayok.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.activity.AuthActivity;

public class NeedAccountFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_need_account, container, false);
        view.findViewById(R.id.materialButton).setOnClickListener(v-> signInF());
        view.findViewById(R.id.signUpF).setOnClickListener(v-> signUpF());

        return view;
    }

    public void signInF() {
        goAuth(true);
    }

    public void signUpF() {
        goAuth(false);
    }

    private void goAuth(Boolean isSignIn) {
        AuthActivity.isSignIn = isSignIn;
        startActivity(new Intent(getContext(), AuthActivity.class));
        requireActivity().finish();
    }
}