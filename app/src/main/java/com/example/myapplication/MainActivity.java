package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    Button add,sub,mul,div,history,clear;
    TextView result;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        num1=findViewById(R.id.number1);
        num2=findViewById(R.id.number2);
        add=findViewById(R.id.add);
        sub=findViewById(R.id.sub);
        mul=findViewById(R.id.mul);
        div=findViewById(R.id.div);
        result=findViewById(R.id.result);
        history=findViewById(R.id.history);
        clear=findViewById(R.id.clear);

        ArrayList<String> historyarray=new ArrayList<>();
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String a=num1.getText().toString();
                String b=num2.getText().toString();
                int n1=Integer.parseInt(a);
                int n2=Integer.parseInt(b);
                int rel=n1+n2;
                result.setText(String.valueOf(rel));
                historyarray.add(n1+"+"+n2+"="+rel);

            }
        });
        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String a=num1.getText().toString();
                String b=num2.getText().toString();
                int n1=Integer.parseInt(a);
                int n2=Integer.parseInt(b);
                int rel=n1-n2;
                result.setText(String.valueOf(rel));
                historyarray.add(n1+"-"+n2+"="+rel);
            }
        });
        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String a=num1.getText().toString();
                String b=num2.getText().toString();
                int n1=Integer.parseInt(a);
                int n2=Integer.parseInt(b);
                int rel=n1*n2;
                result.setText(String.valueOf(rel));
                historyarray.add(n1+"*"+n2+"="+rel);
            }
        });
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String a=num1.getText().toString();
                String b=num2.getText().toString();
                int n1=Integer.parseInt(a);
                int n2=Integer.parseInt(b);
                int rel=n1/n2;
                result.setText(String.valueOf(rel));
                historyarray.add(n1+"/"+n2+"="+rel);
            }
        });
        history.setOnClickListener(V->{
            result.setText(String.valueOf(historyarray));

        });
        clear.setOnClickListener(v->{
            result.setText("");
            num1.setText("");
            num2.setText("");
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}