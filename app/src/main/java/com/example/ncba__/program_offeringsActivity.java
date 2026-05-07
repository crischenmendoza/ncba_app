package com.example.ncba__;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class program_offeringsActivity extends AppCompatActivity {

    private LinearLayout accordionContentCollegiate;
    private LinearLayout accordionContentAssociate;
    private LinearLayout accordionContentBasicEd;
    private LinearLayout accordionProgramContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.programofferings);

        accordionContentCollegiate = findViewById(R.id.accordionContentCollegiate);
        accordionContentAssociate = findViewById(R.id.accordionContentAssociate);
        accordionContentBasicEd = findViewById(R.id.accordionContentBasicEd);
        accordionProgramContent = findViewById(R.id.accordionGraduateProgramContent);

        setupAccordionListeners();
        setupClickListeners();
    }

    private void setupClickListeners() {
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



    }

    private void navigateTo(Class<?> cls) {







































        Intent intent = new Intent(this, cls);
        startActivity(intent);
    }

    private void setupAccordionListeners() {
        TextView accordionTitleCollegiate = findViewById(R.id.accordionTitleCollegiate);
        TextView accordionTitleAssociate = findViewById(R.id.accordionTitleAssociate);
        TextView accordionTitleBasicEd = findViewById(R.id.accordionTitleBasicEd);
        TextView accordionTitleGraduateProgram = findViewById(R.id.graduateProgramHeader);

        accordionTitleCollegiate.setOnClickListener(v -> toggleAccordion(accordionContentCollegiate));
        accordionTitleAssociate.setOnClickListener(v -> toggleAccordion(accordionContentAssociate));
        accordionTitleBasicEd.setOnClickListener(v -> toggleAccordion(accordionContentBasicEd));
        accordionTitleGraduateProgram.setOnClickListener(v -> toggleAccordion(accordionProgramContent));
    }

    private void toggleAccordion(LinearLayout accordionContent) {
        if (accordionContent.getVisibility() == View.GONE) {
            accordionContent.setVisibility(View.VISIBLE);
        } else {
            accordionContent.setVisibility(View.GONE);
        }
    }
}