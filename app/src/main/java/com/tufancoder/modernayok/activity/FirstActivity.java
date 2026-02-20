package com.tufancoder.modernayok.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;
import com.tufancoder.modernayok.R;
import com.tufancoder.modernayok.model.OnboardingModel;

import java.util.ArrayList;
import java.util.List;

public class FirstActivity extends AppCompatActivity {
    private OnboardingAdapter onboardingAdapter;
    private LinearLayout layoutOnboardingIndicator;
    private MaterialButton buttonOnboardingAction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        layoutOnboardingIndicator = findViewById(R.id.layoutOnboardingIndicators);
        buttonOnboardingAction = findViewById(R.id.buttonOnBoardingAction);

        setOnboardingItem();

        ViewPager2 onboardingViewPager = findViewById(R.id.onboardingViewPager);
        onboardingViewPager.setAdapter(onboardingAdapter);

        setOnboadingIndicator();
        setCurrentOnboardingIndicators(0);

        onboardingViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentOnboardingIndicators(position);
            }
        });

        buttonOnboardingAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (onboardingViewPager.getCurrentItem() + 1 < onboardingAdapter.getItemCount()) {
                    onboardingViewPager.setCurrentItem(onboardingViewPager.getCurrentItem() + 1);
                } else {
                    startActivity(new Intent(getApplicationContext(), DecisionActivity.class));
                    finish();
                }
            }
        });

    }

    private void setOnboadingIndicator() {
        ImageView[] indicators = new ImageView[onboardingAdapter.getItemCount()];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(8, 0, 8, 0);
        for (int i = 0; i < indicators.length; i++) {
            indicators[i] = new ImageView(getApplicationContext());
            indicators[i].setImageDrawable(ContextCompat.getDrawable(
                    getApplicationContext(), R.drawable.onboarding_indicator_inactive
            ));
            indicators[i].setLayoutParams(layoutParams);
            layoutOnboardingIndicator.addView(indicators[i]);
        }
    }

    @SuppressLint("SetTextI18n")
    private void setCurrentOnboardingIndicators(int index) {
        int childCount = layoutOnboardingIndicator.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) layoutOnboardingIndicator.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.onboarding_indicator_active));
            } else {
                imageView.setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.onboarding_indicator_inactive));
            }
        }
        if (index == onboardingAdapter.getItemCount() -1){
            buttonOnboardingAction.setText("Get Started");
        }else{
            buttonOnboardingAction.setText("Next");
        }
    }

    private void setOnboardingItem() {
        List<OnboardingModel> onBoardingItems = new ArrayList<>();

        OnboardingModel itemFastFood = new OnboardingModel(
                "Need change",
                "If you don’t like something, change it. If you can’t change it, change your attitude!",
                R.drawable.kota1);

        OnboardingModel itemPayOnline = new OnboardingModel(
                "The slave of the oppressor",
                "If you are neutral in situations of injustice, you have chosen the side of the oppressor",
                R.drawable.kota2);

        OnboardingModel itemEatTogether = new OnboardingModel(
                "Keep Protest",
                "Never be afraid to raise your voice for compassion",
                R.drawable.kota3);

        OnboardingModel itemDayAndNight = new OnboardingModel(
                "Resist much, obey little",
                "Culture does not make people. People make culture",
                R.drawable.dokhol);

        onBoardingItems.add(itemFastFood);
        onBoardingItems.add(itemPayOnline);
        onBoardingItems.add(itemEatTogether);
        onBoardingItems.add(itemDayAndNight);

        onboardingAdapter = new OnboardingAdapter(onBoardingItems);

    }

    //============================================================================================
    //============================================================================================
    //============================================================================================
    //============================================================================================
    //============================================================================================
    //============================================================================================
    //============================================================================================
    //============================================================================================
    public class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>{

        private List<OnboardingModel> onBoardingItems;

        public OnboardingAdapter(List<OnboardingModel> onBoardingItems) {
            this.onBoardingItems = onBoardingItems;
        }

        @NonNull
        @Override
        public OnboardingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new OnboardingViewHolder(
                    LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.on_boarding, parent, false
                    )
            );
        }

        @Override
        public void onBindViewHolder(@NonNull OnboardingViewHolder holder, int position) {
            holder.setOnBoardingData(onBoardingItems.get(position));
        }

        @Override
        public int getItemCount() {
            return onBoardingItems.size();
        }

        class OnboardingViewHolder extends RecyclerView.ViewHolder {

            private TextView textTitle;
            private TextView textDescription;
            private ImageView imageOnboarding;

            OnboardingViewHolder(@NonNull View itemView) {
                super(itemView);
                textTitle = itemView.findViewById(R.id.textTitle);
                textDescription = itemView.findViewById(R.id.textDescription);
                imageOnboarding = itemView.findViewById(R.id.imageOnboarding);

            }

            void setOnBoardingData(OnboardingModel onBoardingItem){
                textTitle.setText(onBoardingItem.getTitle());
                textDescription.setText(onBoardingItem.getDescription());
                imageOnboarding.setImageResource(onBoardingItem.getImage());
            }
        }
    }
}