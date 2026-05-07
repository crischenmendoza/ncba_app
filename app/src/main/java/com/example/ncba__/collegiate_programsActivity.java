package com.example.ncba__; // Ensure the package name doesn't have trailing underscores

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;


public class collegiate_programsActivity extends AppCompatActivity { // Updated class name to PascalCase

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.collegiateprograms); // Ensure this matches your XML filename
        setupButtonClickListeners();
    }

    private void setupButtonClickListeners() {
        // Update these IDs based on your XML definitions
        addClickListener(R.id.headingMBA1, R.id.accordionContentMBA1);
        addClickListener(R.id.headingMPA1, R.id.accordionContentMPA1);
        addClickListener(R.id.headingMBA2, R.id.accordionContentMBA2);
        addClickListener(R.id.headingMPA2, R.id.accordionContentMPA2);
        addClickListener(R.id.headingMBA3, R.id.accordionContentMBA3);
        addClickListener(R.id.headingMPA3, R.id.accordionContentMPA3);

        findViewById(R.id.grid_brief).setOnClickListener(view -> navigateTo(historyActivity.class));
        findViewById(R.id.inst).setOnClickListener(view -> navigateTo(institutionActivity.class));
        findViewById(R.id.grid_MVC).setOnClickListener(view -> navigateTo(missionActivity.class));
        findViewById(R.id.grid_re).setOnClickListener(view -> navigateTo(recognitionActivity.class));
        findViewById(R.id.grid_kanta).setOnClickListener(view -> navigateTo(hymnActivity.class));
        findViewById(R.id.grid_con).setOnClickListener(view -> navigateTo(contactusActivity.class));
        findViewById(R.id.grid_car).setOnClickListener(view -> navigateTo(careerActivity.class));



        findViewById(R.id.grid_enrollpro).setOnClickListener(view -> navigateTo(enrollmentprocedureActivity.class));
        findViewById(R.id.grid_gradstu).setOnClickListener(view -> navigateTo(graduate_programsActivity.class));
        findViewById(R.id.grid_coll).setOnClickListener(view -> navigateTo(collegeadmissionActivity.class));
        findViewById(R.id.grid_basic_ed).setOnClickListener(view -> navigateTo(basicedActivity.class));
        findViewById(R.id.grid_sdiscount).setOnClickListener(view -> navigateTo(s_and_discountsActivity.class));
        findViewById(R.id.grid_cre).setOnClickListener(view -> navigateTo(credentialActivity.class));

        findViewById(R.id.grid_gradprogs).setOnClickListener(view -> navigateTo(graduate_programsActivity.class));
        findViewById(R.id.grid_cp).setOnClickListener(view -> navigateTo(collegiate_programsActivity.class));
        findViewById(R.id.grid_shsp).setOnClickListener(view -> navigateTo(seniorActivity.class));
        findViewById(R.id.grid_basicprog).setOnClickListener(view -> navigateTo(basicedActivity.class));
        findViewById(R.id.grid_progofferings).setOnClickListener(view -> navigateTo(program_offeringsActivity.class));


    }

    private void addClickListener(int accordionId, int contentId) {
        findViewById(accordionId).setOnClickListener(view -> {
            LinearLayout content = findViewById(contentId);
            if (content.getVisibility() == View.GONE) {
                content.setVisibility(View.VISIBLE); // Expand content
            } else {
                content.setVisibility(View.GONE); // Collapse content
            }
        });
    }

    // Method to handle navigation to a new activity
    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        startActivity(intent);
    }
}