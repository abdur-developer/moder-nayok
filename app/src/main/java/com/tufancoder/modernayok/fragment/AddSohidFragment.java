package com.tufancoder.modernayok.fragment;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.android.volley.Request;
import com.github.dhaval2404.imagepicker.ImagePicker;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.others.MyMethod;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class AddSohidFragment extends DialogFragment {
    ImageView imageView;
    RelativeLayout relayImage;
    boolean isHasImage = false;
    EditText editTextName, editTextOccupation, editTextDetails, editTextDate, editTextDescription;
    Bitmap bitmap;
    private RadioGroup radioGroup;
    ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult()
            , new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent intent = result.getData();
                        assert intent != null;
                        Uri uri = intent.getData();
                        try {
                            bitmap = MediaStore.Images.Media
                                    .getBitmap(getContext().getContentResolver(), uri);
                            imageView.setImageBitmap(bitmap);
                            isHasImage = true;
                            relayImage.setVisibility(View.VISIBLE);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            });

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_sohid, container, false);
        imageView = view.findViewById(R.id.imagePost);
        relayImage = view.findViewById(R.id.relayImage);
        editTextName = view.findViewById(R.id.editTextName);
        editTextOccupation = view.findViewById(R.id.editTextOccupation);
        editTextDetails = view.findViewById(R.id.editTextDetails);
        editTextDate = view.findViewById(R.id.editTextDate);
        editTextDescription = view.findViewById(R.id.editTextDescription);
        radioGroup = view.findViewById(R.id.radioGroup);

        view.findViewById(R.id.upload).setOnClickListener(v -> upload());
        view.findViewById(R.id.closeImg).setOnClickListener(v -> closeImg());
        view.findViewById(R.id.closePost).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.postNow).setOnClickListener(v -> postNow(view));
        return view;
    }

    private void postNow(View view) {
        String name = editTextName.getText().toString().trim();
        String occupation = editTextOccupation.getText().toString().trim();
        String details = editTextDetails.getText().toString().trim();
        String date = editTextDate.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();

        int selectedId = radioGroup.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = view.findViewById(selectedId);

        if (!isHasImage) {
            Toast.makeText(getContext(), "Need Minimum one picture", Toast.LENGTH_LONG).show();
        } else if (name.isEmpty() || occupation.isEmpty() || date.isEmpty() || description.isEmpty()) {
            Toast.makeText(getContext(), "minimum some text require", Toast.LENGTH_LONG).show();
        } else if (selectedRadioButton == null) {
            Toast.makeText(getContext(), "Select one option", Toast.LENGTH_SHORT).show();
        } else {
            String table = selectedRadioButton.getText().toString();
            //======================================
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream);
            byte[] imgByte = outputStream.toByteArray();
            String st_img = Base64.encodeToString(imgByte, Base64.DEFAULT);
            //======================================

            JSONObject ob = new JSONObject();
            try {
                ob.put("id", MyMethod.ID);
                ob.put("name", name);
                ob.put("occupation", occupation);
                ob.put("details", details);
                ob.put("date", date);
                ob.put("description", description);
                ob.put("table", table);
                ob.put("image", st_img);
                ob.put("key", "123456");
                //==================================
                requestPost(ob);
            } catch (JSONException e) {
                MyMethod.wrongToast(getContext());
            }

        }

    }

    private void requestPost(JSONObject ob) {
        ProgressDialog dialog = new ProgressDialog(getContext());
        dialog.setCancelable(false);
        dialog.setMessage("Loading...");
        dialog.show();
        String link = MyMethod.ROOT_URL + "upload_sohid.php";

        MyMethod.objectRequest(getContext(), Request.Method.POST, link, ob,
                response -> {
                    try {
                        String type = response.getString("type");
                        String message = response.getString("mess");

                        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                        if (type.equals("success")) {
                            dismiss();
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

    private void closeImg() {
        isHasImage = false;
        relayImage.setVisibility(View.GONE);
    }

    private void upload() {
        ImagePicker.with(requireActivity()).maxResultSize(1000, 700).compress(1024)
                .createIntent(intent -> {
                    imagePickerLauncher.launch(intent);
                    return null;
                });
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            getDialog().getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }
}