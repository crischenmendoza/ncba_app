package com.example.ncba__;

import android.content.Intent; // Import for Intent
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class graduate_programsActivity extends AppCompatActivity {

    private boolean isMBAVisible = false;
    private boolean isMPAVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.graduate_programs);

        setupButtonClickListeners();
    }

    private void setupButtonClickListeners() {
        TextView headingMBA = findViewById(R.id.headingMBA);
        final LinearLayout accordionContentMBA = findViewById(R.id.accordionContentMBA);

        TextView headingMPA = findViewById(R.id.headingMPA);
        final LinearLayout accordionContentMPA = findViewById(R.id.accordionContentMPA);

        // Click listener for MBA header
        headingMBA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isMBAVisible = !isMBAVisible; // Toggle visibility state
                accordionContentMBA.setVisibility(isMBAVisible ? View.VISIBLE : View.GONE);
            }
        });

        // Click listener for MPA header
        headingMPA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isMPAVisible = !isMPAVisible; // Toggle visibility state
                accordionContentMPA.setVisibility(isMPAVisible ? View.VISIBLE : View.GONE);
            }
        });

        // Adding click listeners for other buttons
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
        Intent intent = new Intent(graduate_programsActivity.this, activityClass);
        startActivity(intent);
    }
}