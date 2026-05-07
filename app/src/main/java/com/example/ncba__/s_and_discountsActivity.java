package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ncba__.R;
import com.example.ncba__.basicedActivity;
import com.example.ncba__.careerActivity;
import com.example.ncba__.collegeadmissionActivity;
import com.example.ncba__.collegiate_programsActivity;
import com.example.ncba__.contactusActivity;
import com.example.ncba__.credentialActivity;
import com.example.ncba__.enrollmentprocedureActivity;
import com.example.ncba__.graduate_programsActivity;
import com.example.ncba__.historyActivity;
import com.example.ncba__.hymnActivity;
import com.example.ncba__.institutionActivity;
import com.example.ncba__.missionActivity;
import com.example.ncba__.program_offeringsActivity;
import com.example.ncba__.recognitionActivity;
import com.example.ncba__.seniorActivity;

public class s_and_discountsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.s_and_discounts);

        // Initialize accordion headers and content
        View entranceHeader = findViewById(R.id.accordionEntranceTitle);
        View entranceContent = findViewById(R.id.accordionContent1);

        View academicHeader = findViewById(R.id.accordionAcademicTitle);
        View academicContent = findViewById(R.id.accordionContent2);

        View otherHeader = findViewById(R.id.accordionOtherTitle);
        View otherContent = findViewById(R.id.accordionContentOther);

        View discountsHeader = findViewById(R.id.accordionDiscountsTitle);
        View discountsContent = findViewById(R.id.accordionContentDiscounts);

        // Set click listeners for accordion headers
        entranceHeader.setOnClickListener(v -> toggleVisibility(entranceContent));
        academicHeader.setOnClickListener(v -> toggleVisibility(academicContent));
        otherHeader.setOnClickListener(v -> toggleVisibility(otherContent));
        discountsHeader.setOnClickListener(v -> toggleVisibility(discountsContent));

        // Set click listeners for grid items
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

    // Navigation method
    private void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(this, activityClass);
        startActivity(intent);
    }
}