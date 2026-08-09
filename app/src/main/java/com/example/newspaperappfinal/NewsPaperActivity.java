package com.example.newspaperappfinal;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class NewsPaperActivity extends AppCompatActivity {
    private Button btnViewNewsPaper;

    private TextView tx1,tx2,tx3;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news_paper);

        btnViewNewsPaper = (Button) findViewById(R.id.buttonViewNewsPapers) ;
        tx1 = (TextView) findViewById(R.id.textView4);
        tx2 = (TextView) findViewById(R.id.textView5);
        tx3 = (TextView) findViewById(R.id.textView6);

        btnViewNewsPaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String NameDO =   "Dinamina : Daily : ";
                String NameD1 =   "Lankadeepa : Daily/Weekly : ";
                String NameD2 =   "Silumina : Daily : ";

                tx1.setText(NameDO);
                tx2.setText(NameD1);
                tx3.setText(NameD2);



            }
        });
    }
}