package com.example.np03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    ImageView bone, btwo, bthre, bfour ,bfive , bsix , aa, bb , cc , dd , ee , ff , meme ;
    TextView pr1, pr2, pr3, pr4 , pr5 , pr6 , page  ,tt ,
            pronameone , pronametwo , pronametree , pronamefour , pronamefive , pronamesix
            , ta1 , ta2 , ta3 , ta4 , ta5 , ta6 ;


    ImageButton cart1, cart2, cart3, cart4 , cart5 , cart6 ;


LinearLayout best , c , m , e , s , sun ;

    double p1Price, p2Price, p3Price, p4Price , p5price , p6price ;
    double total = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);

        bone = findViewById(R.id.proone);
        btwo = findViewById(R.id.protwo);
        bthre = findViewById(R.id.prothree);
        bfour = findViewById(R.id.profour);
        bfive =findViewById(R.id.profive);
        bsix =findViewById(R.id.prosix);

        pronameone =findViewById(R.id.pronameone);
        pronametwo = findViewById(R.id.pronametwo);
        pronametree =findViewById(R.id.pronamethree);
        pronamefour =findViewById(R.id.pronamefour);
        pronamefive =findViewById(R.id.pronamefive);
        pronamesix = findViewById(R.id.pronamesix);



        pr1 = findViewById(R.id.propone);
        pr2 = findViewById(R.id.proptwo);
        pr3 = findViewById(R.id.propthree);
        pr4 = findViewById(R.id.propfour);
        pr5=findViewById(R.id.propfive);
        pr6=findViewById(R.id.propsix);



        ta1 =findViewById(R.id.protaone);
        ta2 =findViewById(R.id.protatwo);
        ta3 =findViewById(R.id.protathree);
        ta4 =findViewById(R.id.protafour);
        ta5 =findViewById(R.id.protafive);
        ta6 =findViewById(R.id.protasix);


        cart1=findViewById(R.id.imageButton1);
        cart2=findViewById(R.id.imageButton2);
        cart3=findViewById(R.id.imageButton3);
        cart4=findViewById(R.id.imageButton4);
        cart5=findViewById(R.id.imageButton5);
        cart6=findViewById(R.id.imageButton6);


        aa=findViewById(R.id.imageView14);
        bb=findViewById(R.id.imageView8);
        cc=findViewById(R.id.imageView13);
        dd=findViewById(R.id.imageView17);
        ee=findViewById(R.id.imageView16);
        ff=findViewById(R.id.imageView15);



best=findViewById(R.id.best);
c=findViewById(R.id.cl);
m=findViewById(R.id.ee);
e=findViewById(R.id.sakura);
s=findViewById(R.id.ss);
sun=findViewById(R.id.sun);

        page=findViewById(R.id.textView18);
        tt=findViewById(R.id.textView19);
        meme=findViewById(R.id.menu_icon);

        c.setOnClickListener(v -> {
            bone.setImageResource(R.drawable.cbestthre);
            btwo.setImageResource(R.drawable.cfrom);
            bthre.setImageResource(R.drawable.cmilk);
            bfour.setImageResource(R.drawable.caren);
            bfive.setImageResource(R.drawable.cbeaty);
            bsix.setImageResource(R.drawable.cfree);
            aa.setImageResource(R.drawable.bestp);
            bb.setImageResource(R.drawable.ww);
            cc.setImageResource(R.drawable.ooo);
            dd.setImageResource(R.drawable.mosp);
            ee.setImageResource(R.drawable.serop);
            ff.setImageResource(R.drawable.sunp);




            pronameone.setText("Bonne Rice Cleanser");
            pronametwo.setText("I'm From Rice Whip Facial Cleanser");
            pronametree.setText("Glad2Glow Milk Amino Acids Gentle Cleanser");
            pronamefour.setText("Arencia Royal Rosehip Cleanser");
            pronamefive.setText("Beauty of Joseon Green Plum Refreshing Cleanser");
            pronamesix.setText("Innisfree Cherry Blossom Glow Jam Cleanser");

            ta1.setText("8.7 ★ (2000)");
            ta2.setText("9.0 ★ (2530)");
            ta3.setText("7.5 ★ (1563)");
            ta4.setText("8.8 ★ (2402)");
            ta5.setText("9.5 ★ (3000)");
            ta6.setText("7.5 ★ (1800)");


            p1Price = 5000;
            pr1.setText("5000 ¥");

            p2Price = 7500;
            pr2.setText("7500 ¥");


            p3Price = 4500;
            pr3.setText("4500 ¥");


            p4Price = 5500;
            pr4.setText("5500 ¥");


            p5price = 5000 ;
            pr5.setText("5000 ¥");


            p6price = 6000 ;
            pr6.setText("6000 ¥");

        });


        m.setOnClickListener(v -> {
            bone.setImageResource(R.drawable.mbestone);
            btwo.setImageResource(R.drawable.manua);
            bthre.setImageResource(R.drawable.mpink);
            bfour.setImageResource(R.drawable.mcentella);
            bfive.setImageResource(R.drawable.mtree);
            bsix.setImageResource(R.drawable.mpatric);
            aa.setImageResource(R.drawable.bestp);
            bb.setImageResource(R.drawable.ww);
            cc.setImageResource(R.drawable.cleap);
            dd.setImageResource(R.drawable.oooo);
            ee.setImageResource(R.drawable.serop);
            ff.setImageResource(R.drawable.sunp);



            pronameone.setText("Beauty of Joseon Dynasty Cream");
            pronametwo.setText("Anua Heartleaf 70% Daily Relief Lotion");
            pronametree.setText("innisfree Dewy Glow Jelly Cream");
            pronamefour.setText("SKIN1004 Madagascar Centella Probio-Cica Enrich Cream");
            pronamefive.setText("Isntree Hyaluronic Acid Aqua Gel Cream");
            pronamesix.setText("Purito SEOUL Mighty Bamboo Panthenol");

            ta1.setText("7.9 ★ (1850)");
            ta2.setText("9.0 ★ (2030)");
            ta3.setText("7.5 ★ (1963)");
            ta4.setText("8.6 ★ (2222)");
            ta5.setText("8.0 ★ (3500)");
            ta6.setText("9.5 ★ (1807)");


            p1Price = 6500;
            pr1.setText("6500 ¥");

            p2Price = 4500;
            pr2.setText("4500 ¥");


            p3Price = 10000;
            pr3.setText("10000 ¥");


            p4Price = 5500;
            pr4.setText("5500 ¥");

            p5price = 6000 ;
            pr5.setText("6000 ¥");


            p6price = 7000 ;
            pr6.setText("7000 ¥");



        });

        e.setOnClickListener(v -> {
            bone.setImageResource(R.drawable.sakurad);
            btwo.setImageResource(R.drawable.sakuraa);
            bthre.setImageResource(R.drawable.sakurab);
            bfour.setImageResource(R.drawable.sakurat);
            bfive.setImageResource(R.drawable.sakurao);
            bsix.setImageResource(R.drawable.sakurac);
            aa.setImageResource(R.drawable.bestp);
            bb.setImageResource(R.drawable.oo);
            cc.setImageResource(R.drawable.cleap);
            dd.setImageResource(R.drawable.mosp);
            ee.setImageResource(R.drawable.serop);
            ff.setImageResource(R.drawable.sunp);


            pronameone.setText("LAIKOU Japan Sakura Eye Mask");
            pronametwo.setText("LAIKOU Japan Sakura Eye Cream");
            pronametree.setText("LAIKOU Japan Sakura Sleeping Face Mask");
            pronamefour.setText("LAIKOU Japan Sakura Facial Mist");
            pronamefive.setText("LAIKOU Japan Sakura Toner");
            pronamesix.setText("LAIKOU Japan Sakura Exfoliating Scrub");

            ta1.setText("10.0 ★ (99000)");
            ta2.setText("10.0 ★ (95300)");
            ta3.setText("10.0 ★ (98603)");
            ta4.setText("10.0 ★ (97002)");
            ta5.setText("10.0 ★ (99700)");
            ta6.setText("10.0 ★ (98000)");

            p1Price = 95000;
            pr1.setText("95000 ¥");

            p2Price = 95000;
            pr2.setText("95000 ¥");


            p3Price = 85000;
            pr3.setText("85000 ¥");


            p4Price = 80000 ;
            pr4.setText("80000 ¥");


            p5price = 90000 ;
            pr5.setText("90000 ¥");


            p6price = 85000 ;
            pr6.setText("85000 ¥");

        });

        s.setOnClickListener(v -> {

            bone.setImageResource(R.drawable.sbestone);
            btwo.setImageResource(R.drawable.sbestwo);
            bthre.setImageResource(R.drawable.sbestthre);
            bfour.setImageResource(R.drawable.sbeaty);
            bfive.setImageResource(R.drawable.saha);
            bsix.setImageResource(R.drawable.scenttela);
            aa.setImageResource(R.drawable.bestp);
            bb.setImageResource(R.drawable.ww);
            cc.setImageResource(R.drawable.cleap);
            dd.setImageResource(R.drawable.mosp);
            ee.setImageResource(R.drawable.oooog);
            ff.setImageResource(R.drawable.sunp);

            pronameone.setText("Anua Peach 70% Niacinamide Serum");
            pronametwo.setText("I'm From Rice Serum");
            pronametree.setText("Laneige Glowy Makeup Serum");
            pronamefour.setText("Beauty of Joseon Glow Deep Serum");
            pronamefive.setText("SOME BY MI AHA.BHA.PHA");
            pronamesix.setText("SKIN1004 Madagascar Centella Tea-Trica");

            ta1.setText("8.7 ★ (2000)");
            ta2.setText("8.7 ★ (2000)");
            ta3.setText("9.7 ★ (3000)");
            ta4.setText("7.5 ★ (2402)");
            ta5.setText("9.5 ★ (3400)");
            ta6.setText("7.5 ★ (1800)");


            p1Price = 6000;
            pr1.setText("6000 ¥");

            p2Price = 7000;
            pr2.setText("7000 ¥");


            p3Price = 10000;
            pr3.setText("10000 ¥");


            p4Price = 6500;
            pr4.setText("6500 ¥");

            p5price = 8000 ;
            pr5.setText("8000 ¥");


            p6price = 7500 ;
            pr6.setText("7500 ¥");


        });

        sun.setOnClickListener(v -> {
            bone.setImageResource(R.drawable.sunbestone);
            btwo.setImageResource(R.drawable.sunbeaty);
            bthre.setImageResource(R.drawable.sunfrom);
            bfour.setImageResource(R.drawable.sunblue);
            bfive.setImageResource(R.drawable.sungreen);
            bsix.setImageResource(R.drawable.suncentella);
            aa.setImageResource(R.drawable.bestp);
            bb.setImageResource(R.drawable.ww);
            cc.setImageResource(R.drawable.cleap);
            dd.setImageResource(R.drawable.mosp);
            ee.setImageResource(R.drawable.serop);
            ff.setImageResource(R.drawable.oooooogg);

            pronameone.setText("Beauty of Joseon Day Dew Sunscreen");
            pronametwo.setText("Beauty of Joseon Daily Tinted Fluid Sunscreen");
            pronametree.setText("I'm From Rice Sunscreen");
            pronamefour.setText("ROUND LAB Birch Juice Sunscreen");
            pronamefive.setText("Anua Heartleaf Silky Sunscreen");
            pronamesix.setText("SKIN1004 Madagascar Centella Sunscreen");

            ta1.setText("8.7 ★ (2000)");
            ta2.setText("7.7 ★ (1988)");
            ta3.setText("7.5 ★ (1563)");
            ta4.setText("8.8 ★ (2402)");
            ta5.setText("9.5 ★ (3000)");
            ta6.setText("7.5 ★ (1800)");


            p1Price = 7600;
            pr1.setText("7600 ¥");

            p2Price = 8000;
            pr2.setText("8000 ¥");


            p3Price = 6000;
            pr3.setText("6000 ¥");


            p4Price = 5000;
            pr4.setText("5000 ¥");

            p5price = 6000 ;
            pr5.setText("6000 ¥");


            p6price = 5500 ;
            pr6.setText("5500 ¥");

        });


        best.setOnClickListener(v -> {
            bone.setImageResource(R.drawable.cbestthre);
            btwo.setImageResource(R.drawable.mbestone);
            bthre.setImageResource(R.drawable.sunbeaty);
            bfour.setImageResource(R.drawable.sbestwo);
            bfive.setImageResource(R.drawable.mtree);
            bsix.setImageResource(R.drawable.sunbestone);
            aa.setImageResource(R.drawable.o);
            bb.setImageResource(R.drawable.ww);
            cc.setImageResource(R.drawable.cleap);
            dd.setImageResource(R.drawable.mosp);
            ee.setImageResource(R.drawable.serop);
            ff.setImageResource(R.drawable.sunp);


            pronameone.setText("Bonne Rice Cleanser");
            pronametwo.setText("Beauty of Joseon Dynasty Cream");
            pronametree.setText("Beauty of Joseon Daily Tinted Fluid Sunscreen");
            pronamefour.setText("I'm From Rice Serum");
            pronamefive.setText("Laneige Glowy Makeup Serum");
            pronamesix.setText("Beauty of Joseon Day Dew Sunscreen");

            ta1.setText("8.7 ★ (2000)");
            ta2.setText("7.9 ★ (1850)");
            ta3.setText("7.7 ★ (1988)");
            ta4.setText("8.7 ★ (2000)");
            ta5.setText("9.7 ★ (3000)");
            ta6.setText("8.9 ★ (2500)");


            p1Price = 5000;
            pr1.setText("5000 ¥");

            p2Price = 6500;
            pr2.setText("6500 ¥");


            p3Price = 6000;
            pr3.setText("6000 ¥");


            p4Price = 7000;
            pr4.setText("7000 ¥");

            p5price = 10000 ;
            pr5.setText("10000 ¥");


            p6price = 7600 ;
            pr6.setText("7600 ¥");


        });



        cart1.setOnClickListener(v -> {
                    total += p1Price;


                    Toast.makeText(this, "Added to cart " + total + " ¥", Toast.LENGTH_SHORT).show();
                    tt.setText(total + " ¥");
                });


        cart2.setOnClickListener(v -> {
            total += p2Price;


            Toast.makeText(this, "Added to cart " + total + " ¥", Toast.LENGTH_SHORT).show();
            tt.setText(total + " ¥");

        });


        cart3.setOnClickListener(v -> {
            total += p3Price;


            Toast.makeText(this, " Added to cart" + total + " ¥", Toast.LENGTH_SHORT).show();
            tt.setText(total + " ¥");
        });

        cart4.setOnClickListener(v -> {
            total += p4Price;


            Toast.makeText(this, "Added to cart " + total + " ¥", Toast.LENGTH_SHORT).show();
            tt.setText(total + " ¥");
        });


        cart5.setOnClickListener(v -> {
            total += p5price;


            Toast.makeText(this, "Added to cart " + total + " ¥", Toast.LENGTH_SHORT).show();
            tt.setText(total + " ¥");
        });


        cart6.setOnClickListener(v -> {
            total += p6price;


            Toast.makeText(this, "Added to cart " + total + " ¥", Toast.LENGTH_SHORT).show();
            tt.setText(total + " ¥");
        });



        meme.setOnClickListener(v -> {

            PopupMenu popup = new PopupMenu(MainActivity5.this, v);

            popup.getMenu().add("Home page");
            popup.getMenu().add("My Profile");
            popup.getMenu().add("Sigin");
            popup.getMenu().add("Create Your Serum");





            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Home page")) {

                    Intent o = new Intent(MainActivity5.this, MainActivity.class);
                    startActivity(o);

                    return true;
                }
                else if (item.getTitle().equals("My Profile")) {

                    Intent u = new Intent(MainActivity5.this, MainActivity8.class);
                    startActivity(u);


                    return true;
                }
                else if (item.getTitle().equals("Sigin")) {

                    Intent u = new Intent(MainActivity5.this, MainActivity4.class);
                    startActivity(u);


                    return true;
                }
                else if (item.getTitle().equals("Create Your Serum")) {

                    Intent f = new Intent(MainActivity5.this, MainActivity6.class);
                    startActivity(f);

                    return true;
                }
                return false;
            });


            popup.show();
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        };




    public void se(View view) {
        Intent e=new Intent(MainActivity5.this, MainActivity6.class);
        startActivity(e);
    }

    public void wh(View view) {

        Intent i =new Intent(MainActivity5.this, aboutas.class);
        i.putExtra("total_price_key", "Total Price : " + total + " ¥");
        startActivity(i);


    }

    public void pp(View view) {

        Intent u = new Intent(MainActivity5.this, MainActivity3.class);
        startActivity(u);
    }
}
