package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class admissionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admission);

        setupButtonClickListeners();
    }

    private void setupButtonClickListeners() {
        // Setting up listeners for the buttons
        findViewById(R.id.paymentoptions).setOnClickListener(view -> navigateTo(paymentoptionsActivity.class));
   findViewById(R.id.credentials).setOnClickListener(view -> navigateTo(credentialActivity.class));
     findViewById(R.id.scholarshipanddiscounts).setOnClickListener(view -> navigateTo(s_and_discountsActivity.class));
   findViewById(R.id.enrollmentprocedure).setOnClickListener(view -> navigateTo(enrollmentprocedureActivity.class));
      findViewById(R.id.collegeadmission).setOnClickListener(view -> navigateTo(collegeadmissionActivity.class));
        findViewById(R.id.basiceducationadmission).setOnClickListener(view -> navigateTo(basicedActivity.class));
        findViewById(R.id.graduatestudiesadmission).setOnClickListener(view -> navigateTo(gradActivity.class));
        findViewById(R.id.enrollmentschedule).setOnClickListener(view -> navigateTo(enrollschedActivity.class));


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


    private void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(admissionActivity.this, activityClass);
        startActivity(intent);
    }}