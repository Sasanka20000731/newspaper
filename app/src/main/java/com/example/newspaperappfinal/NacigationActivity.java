package com.example.newspaperappfinal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class NacigationActivity extends AppCompatActivity {

    private Button btnDrop1 ,btnDrop2 , btnDrop3 , btnDrop4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nacigation);

        btnDrop1 = (Button) findViewById(R.id.buttonDrop1);
        btnDrop2 = (Button) findViewById(R.id.buttonDrop2);
        btnDrop3 = (Button) findViewById(R.id.buttonDrop3);
        btnDrop4 = (Button) findViewById(R.id.buttonDrop4);


        btnDrop1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("google.navigation:q=6.839945,79.990085&model=l"));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            }
        });


        btnDrop2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("google.navigation:q=6.839562,79.970891&model=l"));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            }
        });

        btnDrop3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("google.navigation:q=6.832447,79.983035&model=l"));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            }
        });

        btnDrop4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("google.navigation:q=6.839945,79.990180&model=l"));
                intent.setPackage("com.google.android.apps.maps");
                startActivity(intent);
            }
        });




    }
}