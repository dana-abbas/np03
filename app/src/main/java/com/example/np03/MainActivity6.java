package com.example.np03;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity6 extends AppCompatActivity {

    ConstraintLayout color ;
    RadioGroup skin ;

    ImageView serum ;

    Switch s ;


    Button go ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

color=findViewById(R.id.color);
skin=findViewById(R.id.skin);
serum=findViewById(R.id.imageView9);
go=findViewById(R.id.button5);
s=findViewById(R.id.switch3);

skin.setOnCheckedChangeListener((group, checkedId) -> {

    if (checkedId == R.id.radioButton) {

        color.setBackgroundColor(Color.parseColor("#FADDE7"));

    } else if (checkedId == R.id.radioButton2) {

        color.setBackgroundColor(Color.parseColor("#F6F2D4"));

    } else if (checkedId == R.id.radioButton3) {

        color.setBackgroundColor(Color.parseColor("#B5EFB7"));

    } else if (checkedId == R.id.radioButton4) {

        color.setBackgroundColor(Color.parseColor("#BEDDF4"));
    }


});



        s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked){
                    serum.setImageResource(R.drawable.fuly);

                }
                else {
                    serum.setImageResource(R.drawable.empy);
                }
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void aa(View view) {


            Intent tt = new Intent (MainActivity6.this, aboutas.class);


            tt.putExtra("serum_price", "100,000 ¥ ");


            startActivity(tt);
        };



    public void bb(View view) {
        Intent n = new Intent (MainActivity6.this, MainActivity5.class);
        startActivity(n);

    }
}