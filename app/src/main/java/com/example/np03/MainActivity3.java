package com.example.np03;

import android.content.Intent;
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

public class MainActivity3 extends AppCompatActivity {

    EditText e1 , e2 ;

    Button b ;

    TextView tv ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        e1=findViewById(R.id.editTextText);
        e2=findViewById(R.id.editTextNumberPassword);

        b=findViewById(R.id.button2);

        tv=findViewById(R.id.textView8);

b.setOnClickListener(v -> {

    String userName = e1.getText().toString();


    android.content.SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
    android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
    editor.putString("saved_username", userName);
    editor.apply();

    Intent rere =new Intent(MainActivity3.this, MainActivity5.class);
    startActivity(rere);

});


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    public void logg(View view) {

    }

    public void cre(View view) {
        Intent reree=new Intent(MainActivity3.this, MainActivity4.class);
        startActivity(reree);
    }
}