package com.example.newspaperappfinal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivityDashboardFinal extends AppCompatActivity {

    Button btnMap, btnNav , btnNEws, btnUpdate;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_dashboard_final);
        btnMap =(Button) findViewById(R.id.buttonMap);
        btnNav =(Button) findViewById(R.id.buttonNavigation);
        btnNEws =(Button) findViewById(R.id.buttonnewsPapers);
        btnUpdate = (Button) findViewById(R.id.buttonUpdate) ;


        btnMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MapsActivityFinal.class);
                startActivity(intent);
            }
        });



        btnNav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), NacigationActivity.class);
                startActivity(intent);
            }
        });


        btnNEws.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), NewsPaperActivity.class);
                startActivity(intent);
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(), MainActivityUpdate.class);
                startActivity(intent);
            }
        });

    }
}