package com.example.newspaperappfinal;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivityUpdate extends AppCompatActivity {
private Button btnUpdateNews;
private EditText txUpdateNews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_update);

        btnUpdateNews = (Button) findViewById(R.id.button_Update_NewsPaper);
        txUpdateNews = (EditText) findViewById(R.id.editTextTextNEwsPaperID);

        btnUpdateNews.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DBhelper dBhelper = new DBhelper(getApplicationContext());
               String SET = "Updated";
               String SETID = txUpdateNews.getText().toString();
                dBhelper.updateData(SETID.trim(),SET.toString());

                Toast.makeText(MainActivityUpdate.this, "Successfully Updated", Toast.LENGTH_SHORT).show();

            }
        });



    }
}