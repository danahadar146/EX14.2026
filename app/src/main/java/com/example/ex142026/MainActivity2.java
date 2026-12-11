package com.example.ex142026;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

public class MainActivity2 extends AppCompatActivity implements AdapterView.OnItemSelectedListener{

    Spinner spin;

    Button btn2;
    TextView tv2;
    int counter=0;
    boolean even;
    int base, num, jump;
    boolean first = true;

    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {


        if (first) {
            first = false;
            return;
        }

        String bin = Integer.toString(num + i * jump, 2);
        String dec = Integer.toString(num + i * jump, 10);
        String hex = Integer.toString(num + i * jump, 16);

        for(int j=0;j<bin.length();j++) {

            if (bin.charAt(j) == '1') {
                counter++;
            }
        }

        if((num + i * jump)%2==0){
            even=true;
        }
        else{
            even=false;
        }

        tv2.setText("decimal: " + dec + "\n" + " binary: "+bin+"\n"+" hex: "+hex+"\n"+" number of 1 in binary: "+counter+"\n"+" is the number even? "+even );

        counter=0;
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        Log.i("SpinDemo","Nothing selected");
    }

    String [] numbers=new String[20];

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        spin = (Spinner) findViewById(R.id.spin);
        spin.setOnItemSelectedListener(this);

        Intent si=getIntent();
        base=si.getIntExtra("base",0);
        num=si.getIntExtra("num",0);
        jump=si.getIntExtra("jump",0);

        btn2=findViewById(R.id.btn2);
        tv2=findViewById(R.id.tv2);


        for(int i=0;i<20;i++){
            numbers[i] = Integer.toString(num+ i *jump, base);
        }

        ArrayAdapter<String> adp = new ArrayAdapter<String>(this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, numbers);
        spin.setAdapter(adp);

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
