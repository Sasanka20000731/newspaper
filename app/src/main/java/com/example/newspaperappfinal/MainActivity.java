package com.example.newspaperappfinal;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button btnLogin , btnRegister;
    EditText distributorID, distributorPassword;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnLogin = (Button) findViewById(R.id.buttonLogInFinal);

        distributorID = (EditText) findViewById(R.id.editTextTextDistributorIDFinal);
        distributorPassword = (EditText) findViewById(R.id.editTextPasswordFinal);


        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                String Dit = distributorID.getText().toString();
                String DPassword = distributorPassword.getText().toString();

                if (Dit.equals("DIS1001")  && DPassword.equals("1001")) {

                    Intent intent = new Intent(getApplicationContext(), MainActivityDashboardFinal.class);
                    startActivity(intent);

                }else {

                    Toast.makeText(MainActivity.this, "Enter Valid User credential", Toast.LENGTH_SHORT).show();
                }





            }
        });

    }
}