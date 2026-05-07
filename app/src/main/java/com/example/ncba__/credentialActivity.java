package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class credentialActivity extends AppCompatActivity {

    private LinearLayout accordionContent1;
    private LinearLayout accordionContent2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.credential);

        accordionContent1 = findViewById(R.id.accordionContent1);
        accordionContent2 = findViewById(R.id.accordionContent2);

        TextView accordionTitle1 = findViewById(R.id.accordionTitle1);
        TextView accordionTitle2 = findViewById(R.id.accordionTitle2);

        accordionTitle1.setOnClickListener(view -> toggleAccordion(accordionContent1));
        accordionTitle2.setOnClickListener(view -> toggleAccordion(accordionContent2));

        setupButtonClickListeners();
    }

    private void toggleAccordion(LinearLayout accordionContent) {
        if (accordionContent.getVisibility() == View.GONE) {
            accordionContent.setVisibility(View.VISIBLE);
        } else {
            accordionContent.setVisibility(View.GONE);
        }
    }

    private void setupButtonClickListeners() {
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


        // Implement your button listeners for navigation here if needed
    }

    private void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(credentialActivity.this, activityClass);
        startActivity(intent);
    }
}