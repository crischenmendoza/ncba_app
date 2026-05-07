package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class enrollmentprocedureActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.enrollmentprocedure);

        // Initialize accordion headers and content
        View entranceHeader = findViewById(R.id.accordionEntranceTitle);
        View entranceContent = findViewById(R.id.accordionContent1);

        View academicHeader = findViewById(R.id.accordionAcademicTitle);
        View academicContent = findViewById(R.id.accordionContent2);

        View otherHeader = findViewById(R.id.accordionOtherTitle);
        View otherContent = findViewById(R.id.accordionContentOther);

        // Set click listeners for accordion headers
        entranceHeader.setOnClickListener(v -> toggleVisibility(entranceContent));
        academicHeader.setOnClickListener(v -> toggleVisibility(academicContent));
        otherHeader.setOnClickListener(v -> toggleVisibility(otherContent));

        // Set up navigation click listeners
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

    // Toggle visibility of accordion content
    private void toggleVisibility(View content) {
        if (content.getVisibility() == View.GONE) {
            content.setVisibility(View.VISIBLE); // Show content
        } else {
            content.setVisibility(View.GONE); // Hide content
        }
    }

    // Navigate to another activity
    private void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }
}