package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class careerActivity extends AppCompatActivity {

    private Button btnTeaching, btnNonTeaching;
    private ImageView imgDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.career);

        // Initialize the views
        btnTeaching = findViewById(R.id.btnTeaching);
        btnNonTeaching = findViewById(R.id.btnNonTeaching);
        imgDisplay = findViewById(R.id.imgDisplay);

        // Set up button click listeners
        setupButtonClickListeners();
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

    private void setupButtonClickListeners() {
        // Set click listener for Teaching button
        btnTeaching.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Change the image when Teaching button is clicked
                imgDisplay.setImageResource(R.drawable.teaching);
            }
        });

        // Set click listener for Non-Teaching button
        btnNonTeaching.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Change the image when Non-Teaching button is clicked
                imgDisplay.setImageResource(R.drawable.nonteaching);
            }
        });



    }



    private void navigateTo(Class<?> activityClass) {
        Intent intent = new Intent(careerActivity.this, activityClass);
        startActivity(intent);
    }
}
