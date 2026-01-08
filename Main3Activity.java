package com.curlesyorg.admin.guessed;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main3Activity extends AppCompatActivity {

    ImageView gee,one, two, three, four, five, six, seven, eight, nine, ten, eleven, twelve, thritin, fourtin, fiftin, sixtin, seventin, eightin, nintin, twenty;

    List<Integer> cards;
    int i=0,a=0,b=0,c=0,d=0,e=0,f=0,g=0,h=0,j=0,k=0,l=0,m=0,n=0,o=0,p=0,q=0,r=0,s=0,t=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main3);


        one = (ImageView) findViewById(R.id.one);
        two = (ImageView) findViewById(R.id.two);
        three = (ImageView) findViewById(R.id.three);
        four = (ImageView) findViewById(R.id.four);
        five = (ImageView) findViewById(R.id.five);
        six = (ImageView) findViewById(R.id.six);
        seven = (ImageView) findViewById(R.id.seven);
        eight = (ImageView) findViewById(R.id.eight);
        nine = (ImageView) findViewById(R.id.nine);
        ten = (ImageView) findViewById(R.id.ten);
        eleven = (ImageView) findViewById(R.id.eleven);
        twelve = (ImageView) findViewById(R.id.twelve);
        thritin = (ImageView) findViewById(R.id.thriten);
        fourtin = (ImageView) findViewById(R.id.fourtin);
        fiftin = (ImageView) findViewById(R.id.fiftin);
        sixtin = (ImageView) findViewById(R.id.sixtin);
        seventin = (ImageView) findViewById(R.id.sevtin);
        eightin = (ImageView) findViewById(R.id.eigtin);
        nintin = (ImageView) findViewById(R.id.nintin);
        twenty = (ImageView) findViewById(R.id.twenti);
        gee = (ImageView) findViewById(R.id.gee);



        cards = new ArrayList<>();
        cards.add(107);
        cards.add(207);
        cards.add(307);
        cards.add(407);
        cards.add(507);
        cards.add(607);
        cards.add(707);
        cards.add(807);
        cards.add(907);
        cards.add(1007);
        cards.add(91);cards.add(92);cards.add(93);cards.add(94);cards.add(95);cards.add(96);cards.add(97);
        cards.add(98);
        cards.add(99);
        cards.add(100);



        Collections.shuffle(cards);


        gee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                one.setVisibility(one.VISIBLE);
                two.setVisibility(two.VISIBLE);
                three.setVisibility(three.VISIBLE);
               four.setVisibility(four.VISIBLE);
                five.setVisibility(five.VISIBLE);
                six.setVisibility(six.VISIBLE);
                seven.setVisibility(seven.VISIBLE);
                eight.setVisibility(eight.VISIBLE);
                nine.setVisibility(nine.VISIBLE);
                ten.setVisibility(ten.VISIBLE);
                eleven.setVisibility(eleven.VISIBLE);
                twelve.setVisibility(twelve.VISIBLE);
                thritin.setVisibility(thritin.VISIBLE);
                fourtin.setVisibility(fourtin.VISIBLE);
                fiftin.setVisibility(fiftin.VISIBLE);
                sixtin.setVisibility(sixtin.VISIBLE);
               seventin.setVisibility(seventin.VISIBLE);
                eightin.setVisibility(eightin.VISIBLE);
                nintin.setVisibility(nintin.VISIBLE);
                twenty.setVisibility(twenty.VISIBLE);


            }
        });


        one.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(i==0){
                //assign images
                if (cards.get(0) == 107) {
                    one.setImageResource(R.drawable.ia);
                } else if (cards.get(0) == 207) {
                    one.setImageResource(R.drawable.ib);
                } else if (cards.get(0) == 307) {
                    one.setImageResource(R.drawable.ic);
                } else if (cards.get(0) == 407) {
                    one.setImageResource(R.drawable.icc);
                } else if (cards.get(0) == 507) {
                    one.setImageResource(R.drawable.ie);
                } else if (cards.get(0) == 607) {
                    one.setImageResource(R.drawable.iee);
                } else if (cards.get(0) == 707) {
                    one.setImageResource(R.drawable.ig);
                } else if (cards.get(0) == 807) {
                    one.setImageResource(R.drawable.ih);
                } else if (cards.get(0) == 907) {
                    one.setImageResource(R.drawable.ii);
                } else if (cards.get(0) == 1007) {
                    one.setImageResource(R.drawable.ij);
                }else if (cards.get(0) == 91) {
                    one.setImageResource(R.drawable.aa);
                }else if (cards.get(0) == 92) {
                    one.setImageResource(R.drawable.ab);
                }else if (cards.get(0) == 93) {
                    one.setImageResource(R.drawable.ac);
                }else if (cards.get(0) == 94) {
                    one.setImageResource(R.drawable.ad);
                }else if (cards.get(0) == 95) {
                    one.setImageResource(R.drawable.ae);
                }else if (cards.get(0) == 96) {
                    one.setImageResource(R.drawable.af);
                }else if (cards.get(0) == 97) {
                    one.setImageResource(R.drawable.ag);
                }else if (cards.get(0) == 98) {
                    one.setImageResource(R.drawable.ah);
                }else if (cards.get(0) == 99) {
                    one.setImageResource(R.drawable.aii);
                }else if (cards.get(0) == 100) {
                    one.setImageResource(R.drawable.aj);
                }i++;
                }else if(i == 1){

                    one.setVisibility(one.INVISIBLE);
                    i=0;

                }

            }
        });

        two.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(a==0){
                //assign images
                if (cards.get(1) == 107) {
                    two.setImageResource(R.drawable.ia);
                } else if (cards.get(1) == 207) {
                    two.setImageResource(R.drawable.ib);
                } else if (cards.get(1) == 307) {
                    two.setImageResource(R.drawable.ic);
                } else if (cards.get(1) == 407) {
                    two.setImageResource(R.drawable.icc);
                } else if (cards.get(1) == 507) {
                    two.setImageResource(R.drawable.ie);
                } else if (cards.get(1) == 607) {
                    two.setImageResource(R.drawable.iee);
                } else if (cards.get(1) == 707) {
                    two.setImageResource(R.drawable.ig);
                } else if (cards.get(1) == 807) {
                    two.setImageResource(R.drawable.ih);
                } else if (cards.get(1) == 907) {
                    two.setImageResource(R.drawable.ii);
                } else if (cards.get(1) == 1007) {
                    two.setImageResource(R.drawable.ij);
                }else if (cards.get(1) == 91) {
                    two.setImageResource(R.drawable.aa);
                }else if (cards.get(1) == 92) {
                    two.setImageResource(R.drawable.ab);
                }else if (cards.get(1) == 93) {
                    two.setImageResource(R.drawable.ac);
                }else if (cards.get(1) == 94) {
                   two.setImageResource(R.drawable.ad);
                }else if (cards.get(1) == 95) {
                    two.setImageResource(R.drawable.ae);
                }else if (cards.get(1) == 96) {
                   two.setImageResource(R.drawable.af);
                }else if (cards.get(1) == 97) {
                    two.setImageResource(R.drawable.ag);
                }else if (cards.get(1) == 98) {
                    two.setImageResource(R.drawable.ah);
                }else if (cards.get(1) == 99) {
                    two.setImageResource(R.drawable.aii);
                }else if (cards.get(1) == 100) {
                    two.setImageResource(R.drawable.aj);
                }a++;
                }else if(a == 1){

                    two.setVisibility(two.INVISIBLE);
                    i=0;

                }
            }
        });

        three.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(b==0){

                //assign images
                if (cards.get(2) == 107) {
                    three.setImageResource(R.drawable.ia);
                } else if (cards.get(2) == 207) {
                    three.setImageResource(R.drawable.ib);
                } else if (cards.get(2) == 307) {
                    three.setImageResource(R.drawable.ic);
                } else if (cards.get(2) == 407) {
                    three.setImageResource(R.drawable.icc);
                } else if (cards.get(2) == 507) {
                    three.setImageResource(R.drawable.ie);
                } else if (cards.get(2) == 607) {
                    three.setImageResource(R.drawable.iee);
                } else if (cards.get(2) == 707) {
                    three.setImageResource(R.drawable.ig);
                } else if (cards.get(2) == 807) {
                    three.setImageResource(R.drawable.ih);
                } else if (cards.get(2) == 907) {
                    three.setImageResource(R.drawable.ii);
                } else if (cards.get(2) == 1007) {
                    three.setImageResource(R.drawable.ij);
                }else if (cards.get(2) == 91) {
                    three.setImageResource(R.drawable.aa);
                }else if (cards.get(2) == 92) {
                    three.setImageResource(R.drawable.ab);
                }else if (cards.get(2) == 93) {
                    three.setImageResource(R.drawable.ac);
                }else if (cards.get(2) == 94) {
                    three.setImageResource(R.drawable.ad);
                }else if (cards.get(2) == 95) {
                    three.setImageResource(R.drawable.ae);
                }else if (cards.get(2) == 96) {
                    three.setImageResource(R.drawable.af);
                }else if (cards.get(2) == 97) {
                    three.setImageResource(R.drawable.ag);
                }else if (cards.get(2) == 98) {
                    three.setImageResource(R.drawable.ah);
                }else if (cards.get(2) == 99) {
                    three.setImageResource(R.drawable.aii);
                }else if (cards.get(2) == 100) {
                    three.setImageResource(R.drawable.aj);
                }b++;
                }else if(b == 1){

                    three.setVisibility(three.INVISIBLE);
                    i=0;

                }


            }
        });
        four.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(c==0){
                //assign images
                if (cards.get(3) == 107) {
                    four.setImageResource(R.drawable.ia);
                } else if (cards.get(3) == 207) {
                    four.setImageResource(R.drawable.ib);
                } else if (cards.get(3) == 307) {
                    four.setImageResource(R.drawable.ic);
                } else if (cards.get(3) == 407) {
                    four.setImageResource(R.drawable.icc);
                } else if (cards.get(3) == 507) {
                    four.setImageResource(R.drawable.ie);
                } else if (cards.get(3) == 607) {
                    four.setImageResource(R.drawable.iee);
                } else if (cards.get(3) == 707) {
                    four.setImageResource(R.drawable.ig);
                } else if (cards.get(3) == 807) {
                    four.setImageResource(R.drawable.ih);
                } else if (cards.get(3) == 907) {
                    four.setImageResource(R.drawable.ii);
                } else if (cards.get(3) == 1007) {
                    four.setImageResource(R.drawable.ij);
                }else if (cards.get(3) == 91) {
                    four.setImageResource(R.drawable.aa);
                }else if (cards.get(3) == 92) {
                    four.setImageResource(R.drawable.ab);
                }else if (cards.get(3) == 93) {
                    four.setImageResource(R.drawable.ac);
                }else if (cards.get(3) == 94) {
                    four.setImageResource(R.drawable.ad);
                }else if (cards.get(3) == 95) {
                    four.setImageResource(R.drawable.ae);
                }else if (cards.get(3) == 96) {
                    four.setImageResource(R.drawable.af);
                }else if (cards.get(3) == 97) {
                    four.setImageResource(R.drawable.ag);
                }else if (cards.get(3) == 98) {
                    four.setImageResource(R.drawable.ah);
                }else if (cards.get(3) == 99) {
                    four.setImageResource(R.drawable.aii);
                }else if (cards.get(3) == 100) {
                    four.setImageResource(R.drawable.aj);
                }c++;
                }else if(c == 1){

                    four.setVisibility(four.INVISIBLE);
                    i=0;

                }

            }
        });
        five.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(d==0){
                //assign images
                if (cards.get(4) == 107) {
                    five.setImageResource(R.drawable.ia);
                } else if (cards.get(4) == 207) {
                    five.setImageResource(R.drawable.ib);
                } else if (cards.get(4) == 307) {
                    five.setImageResource(R.drawable.ic);
                } else if (cards.get(4) == 407) {
                    five.setImageResource(R.drawable.icc);
                } else if (cards.get(4) == 507) {
                    five.setImageResource(R.drawable.ie);
                } else if (cards.get(4) == 607) {
                    five.setImageResource(R.drawable.iee);
                } else if (cards.get(4) == 707) {
                    five.setImageResource(R.drawable.ig);
                } else if (cards.get(4) == 807) {
                    five.setImageResource(R.drawable.ih);
                } else if (cards.get(4) == 907) {
                    five.setImageResource(R.drawable.ii);
                } else if (cards.get(4) == 1007) {
                    five.setImageResource(R.drawable.ij);
                }else if (cards.get(4) == 91) {
                    five.setImageResource(R.drawable.aa);
                }else if (cards.get(4) == 92) {
                    five.setImageResource(R.drawable.ab);
                }else if (cards.get(4) == 93) {
                    five.setImageResource(R.drawable.ac);
                }else if (cards.get(4) == 94) {
                    five.setImageResource(R.drawable.ad);
                }else if (cards.get(4) == 95) {
                    five.setImageResource(R.drawable.ae);
                }else if (cards.get(4) == 96) {
                    five.setImageResource(R.drawable.af);
                }else if (cards.get(4) == 97) {
                    five.setImageResource(R.drawable.ag);
                }else if (cards.get(4) == 98) {
                    five.setImageResource(R.drawable.ah);
                }else if (cards.get(4) == 99) {
                    five.setImageResource(R.drawable.aii);
                }else if (cards.get(4) == 100) {
                    five.setImageResource(R.drawable.aj);
                }d++;
                }else if(d == 1){

                    five.setVisibility(five.INVISIBLE);
                    i=0;

                }

            }
        });
        six.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(e==0){
                //assign images
                if (cards.get(5) == 107) {
                    six.setImageResource(R.drawable.ia);
                } else if (cards.get(5) == 207) {
                    six.setImageResource(R.drawable.ib);
                } else if (cards.get(5) == 307) {
                    six.setImageResource(R.drawable.ic);
                } else if (cards.get(5) == 407) {
                    six.setImageResource(R.drawable.icc);
                } else if (cards.get(5) == 507) {
                    six.setImageResource(R.drawable.ie);
                } else if (cards.get(5) == 607) {
                    six.setImageResource(R.drawable.iee);
                } else if (cards.get(5) == 707) {
                    six.setImageResource(R.drawable.ig);
                } else if (cards.get(5) == 807) {
                    six.setImageResource(R.drawable.ih);
                } else if (cards.get(5) == 907) {
                    six.setImageResource(R.drawable.ii);
                } else if (cards.get(5) == 1007) {
                    six.setImageResource(R.drawable.ij);
                }else if (cards.get(5) == 91) {
                    six.setImageResource(R.drawable.aa);
                }else if (cards.get(5) == 92) {
                    six.setImageResource(R.drawable.ab);
                }else if (cards.get(5) == 93) {
                    six.setImageResource(R.drawable.ac);
                }else if (cards.get(5) == 94) {
                    six.setImageResource(R.drawable.ad);
                }else if (cards.get(5) == 95) {
                    six.setImageResource(R.drawable.ae);
                }else if (cards.get(5) == 96) {
                    six.setImageResource(R.drawable.af);
                }else if (cards.get(5) == 97) {
                    six.setImageResource(R.drawable.ag);
                }else if (cards.get(5) == 98) {
                    six.setImageResource(R.drawable.ah);
                }else if (cards.get(5) == 99) {
                    six.setImageResource(R.drawable.aii);
                }else if (cards.get(5) == 100) {
                    six.setImageResource(R.drawable.aj);
                }e++;
                }else if(e == 1){

                    six.setVisibility(six.INVISIBLE);
                    i=0;

                }

            }
        });
        seven.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(f==0){
                //assign images
                if (cards.get(6) == 107) {
                    seven.setImageResource(R.drawable.ia);
                } else if (cards.get(6) == 207) {
                    seven.setImageResource(R.drawable.ib);
                } else if (cards.get(6) == 307) {
                    seven.setImageResource(R.drawable.ic);
                } else if (cards.get(6) == 407) {
                    seven.setImageResource(R.drawable.icc);
                } else if (cards.get(6) == 507) {
                    seven.setImageResource(R.drawable.ie);
                } else if (cards.get(6) == 607) {
                    seven.setImageResource(R.drawable.iee);
                } else if (cards.get(6) == 707) {
                    seven.setImageResource(R.drawable.ig);
                } else if (cards.get(6) == 807) {
                    seven.setImageResource(R.drawable.ih);
                } else if (cards.get(6) == 907) {
                    seven.setImageResource(R.drawable.ii);
                } else if (cards.get(6) == 1007) {
                    seven.setImageResource(R.drawable.ij);
                }else if (cards.get(6) == 91) {
                    seven.setImageResource(R.drawable.aa);
                }else if (cards.get(6) == 92) {
                    seven.setImageResource(R.drawable.ab);
                }else if (cards.get(6) == 93) {
                    seven.setImageResource(R.drawable.ac);
                }else if (cards.get(6) == 94) {
                    seven.setImageResource(R.drawable.ad);
                }else if (cards.get(6) == 95) {
                    seven.setImageResource(R.drawable.ae);
                }else if (cards.get(6) == 96) {
                    seven.setImageResource(R.drawable.af);
                }else if (cards.get(6) == 97) {
                    seven.setImageResource(R.drawable.ag);
                }else if (cards.get(6) == 98) {
                    seven.setImageResource(R.drawable.ah);
                }else if (cards.get(6) == 99) {
                    seven.setImageResource(R.drawable.aii);
                }else if (cards.get(6) == 100) {
                    seven.setImageResource(R.drawable.aj);
                }f++;
                }else if(f == 1){

                    seven.setVisibility(seven.INVISIBLE);
                    i=0;

                }

            }
        });
        eight.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(g==0){
                //assign images
                if (cards.get(7) == 107) {
                    eight.setImageResource(R.drawable.ia);
                } else if (cards.get(7) == 207) {
                    eight.setImageResource(R.drawable.ib);
                } else if (cards.get(7) == 307) {
                    eight.setImageResource(R.drawable.ic);
                } else if (cards.get(7) == 407) {
                    eight.setImageResource(R.drawable.icc);
                } else if (cards.get(7) == 507) {
                    eight.setImageResource(R.drawable.ie);
                } else if (cards.get(7) == 607) {
                    eight.setImageResource(R.drawable.iee);
                } else if (cards.get(7) == 707) {
                    eight.setImageResource(R.drawable.ig);
                } else if (cards.get(7) == 807) {
                    eight.setImageResource(R.drawable.ih);
                } else if (cards.get(7) == 907) {
                    eight.setImageResource(R.drawable.ii);
                } else if (cards.get(7) == 1007) {
                    eight.setImageResource(R.drawable.ij);
                }else if (cards.get(7) == 91) {
                    eight.setImageResource(R.drawable.aa);
                }else if (cards.get(7) == 92) {
                    eight.setImageResource(R.drawable.ab);
                }else if (cards.get(7) == 93) {
                    eight.setImageResource(R.drawable.ac);
                }else if (cards.get(7) == 94) {
                    eight.setImageResource(R.drawable.ad);
                }else if (cards.get(7) == 95) {
                    eight.setImageResource(R.drawable.ae);
                }else if (cards.get(7) == 96) {
                    eight.setImageResource(R.drawable.af);
                }else if (cards.get(7) == 97) {
                    eight.setImageResource(R.drawable.ag);
                }else if (cards.get(7) == 98) {
                    eight.setImageResource(R.drawable.ah);
                }else if (cards.get(7) == 99) {
                    eight.setImageResource(R.drawable.aii);
                }else if (cards.get(7) == 100) {
                    eight.setImageResource(R.drawable.aj);
                }g++;
                }else if(g == 1){

                    eight.setVisibility(eight.INVISIBLE);
                    i=0;

                }

            }
        });
        nine.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(h==0){
                //assign images
                if (cards.get(8) == 107) {
                    nine.setImageResource(R.drawable.ia);
                } else if (cards.get(8) == 207) {
                    nine.setImageResource(R.drawable.ib);
                } else if (cards.get(8) == 307) {
                    nine.setImageResource(R.drawable.ic);
                } else if (cards.get(8) == 407) {
                    nine.setImageResource(R.drawable.icc);
                } else if (cards.get(8) == 507) {
                    nine.setImageResource(R.drawable.ie);
                } else if (cards.get(8) == 607) {
                    nine.setImageResource(R.drawable.iee);
                } else if (cards.get(8) == 707) {
                    nine.setImageResource(R.drawable.ig);
                } else if (cards.get(8) == 807) {
                    nine.setImageResource(R.drawable.ih);
                } else if (cards.get(8) == 907) {
                    nine.setImageResource(R.drawable.ii);
                } else if (cards.get(8) == 1007) {
                    nine.setImageResource(R.drawable.ij);
                }else if (cards.get(8) == 91) {
                    nine.setImageResource(R.drawable.aa);
                }else if (cards.get(8) == 92) {
                    nine.setImageResource(R.drawable.ab);
                }else if (cards.get(8) == 93) {
                    nine.setImageResource(R.drawable.ac);
                }else if (cards.get(8) == 94) {
                    nine.setImageResource(R.drawable.ad);
                }else if (cards.get(8) == 95) {
                    nine.setImageResource(R.drawable.ae);
                }else if (cards.get(8) == 96) {
                    nine.setImageResource(R.drawable.af);
                }else if (cards.get(8) == 97) {
                    nine.setImageResource(R.drawable.ag);
                }else if (cards.get(8) == 98) {
                    nine.setImageResource(R.drawable.ah);
                }else if (cards.get(8) == 99) {
                    nine.setImageResource(R.drawable.aii);
                }else if (cards.get(8) == 100) {
                    nine.setImageResource(R.drawable.aj);
                }h++;
                }else if(h == 1){

                    nine.setVisibility(nine.INVISIBLE);
                    i=0;

                }

            }
        });
        ten.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(j==0){
                //assign images
                if (cards.get(9) == 107) {
                    ten.setImageResource(R.drawable.ia);
                } else if (cards.get(9) == 207) {
                    ten.setImageResource(R.drawable.ib);
                } else if (cards.get(9) == 307) {
                    ten.setImageResource(R.drawable.ic);
                } else if (cards.get(9) == 407) {
                    ten.setImageResource(R.drawable.icc);
                } else if (cards.get(9) == 507) {
                    ten.setImageResource(R.drawable.ie);
                } else if (cards.get(9) == 607) {
                    ten.setImageResource(R.drawable.iee);
                } else if (cards.get(9) == 707) {
                    ten.setImageResource(R.drawable.ig);
                } else if (cards.get(9) == 807) {
                    ten.setImageResource(R.drawable.ih);
                } else if (cards.get(9) == 907) {
                    ten.setImageResource(R.drawable.ii);
                } else if (cards.get(9) == 1007) {
                    ten.setImageResource(R.drawable.ij);
                }else if (cards.get(9) == 91) {
                    ten.setImageResource(R.drawable.aa);
                }else if (cards.get(9) == 92) {
                    ten.setImageResource(R.drawable.ab);
                }else if (cards.get(9) == 93) {
                    ten.setImageResource(R.drawable.ac);
                }else if (cards.get(9) == 94) {
                    ten.setImageResource(R.drawable.ad);
                }else if (cards.get(9) == 95) {
                    ten.setImageResource(R.drawable.ae);
                }else if (cards.get(9) == 96) {
                    ten.setImageResource(R.drawable.af);
                }else if (cards.get(9) == 97) {
                    ten.setImageResource(R.drawable.ag);
                }else if (cards.get(9) == 98) {
                    ten.setImageResource(R.drawable.ah);
                }else if (cards.get(9) == 99) {
                    ten.setImageResource(R.drawable.aii);
                }else if (cards.get(9) == 100) {
                    ten.setImageResource(R.drawable.aj);
                }j++;
                }else if(j == 1){

                    ten.setVisibility(ten.INVISIBLE);
                    j=0;

                }

            }
        });

        eleven.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(k==0){
                //assign images
                if (cards.get(10) == 107) {
                    eleven.setImageResource(R.drawable.ia);
                } else if (cards.get(10) == 207) {
                    eleven.setImageResource(R.drawable.ib);
                } else if (cards.get(10) == 307) {
                    eleven.setImageResource(R.drawable.ic);
                } else if (cards.get(10) == 407) {
                    eleven.setImageResource(R.drawable.icc);
                } else if (cards.get(10) == 507) {
                    eleven.setImageResource(R.drawable.ie);
                } else if (cards.get(10) == 607) {
                    eleven.setImageResource(R.drawable.iee);
                } else if (cards.get(10) == 707) {
                    eleven.setImageResource(R.drawable.ig);
                } else if (cards.get(10) == 807) {
                    eleven.setImageResource(R.drawable.ih);
                } else if (cards.get(10) == 907) {
                    eleven.setImageResource(R.drawable.ii);
                } else if (cards.get(10) == 1007) {
                    eleven.setImageResource(R.drawable.ij);
                }else if (cards.get(10) == 91) {
                    eleven.setImageResource(R.drawable.aa);
                }else if (cards.get(10) == 92) {
                    eleven.setImageResource(R.drawable.ab);
                }else if (cards.get(10) == 93) {
                    eleven.setImageResource(R.drawable.ac);
                }else if (cards.get(10) == 94) {
                    eleven.setImageResource(R.drawable.ad);
                }else if (cards.get(10) == 95) {
                    eleven.setImageResource(R.drawable.ae);
                }else if (cards.get(10) == 96) {
                    eleven.setImageResource(R.drawable.af);
                }else if (cards.get(10) == 97) {
                    eleven.setImageResource(R.drawable.ag);
                }else if (cards.get(10) == 98) {
                    eleven.setImageResource(R.drawable.ah);
                }else if (cards.get(10) == 99) {
                    eleven.setImageResource(R.drawable.aii);
                }else if (cards.get(10) == 100) {
                    eleven.setImageResource(R.drawable.aj);
                }k++;
                }else if(k == 1){

                    eleven.setVisibility(eleven.INVISIBLE);
                    i=0;

                }

            }
        });

        twelve.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(l==0){
                //assign images
                if (cards.get(11) == 107) {
                    twelve.setImageResource(R.drawable.ia);
                } else if (cards.get(11) == 207) {
                    twelve.setImageResource(R.drawable.ib);
                } else if (cards.get(11) == 307) {
                    twelve.setImageResource(R.drawable.ic);
                } else if (cards.get(11) == 407) {
                    twelve.setImageResource(R.drawable.icc);
                } else if (cards.get(11) == 507) {
                    twelve.setImageResource(R.drawable.ie);
                } else if (cards.get(11) == 607) {
                    twelve.setImageResource(R.drawable.iee);
                } else if (cards.get(11) == 707) {
                    twelve.setImageResource(R.drawable.ig);
                } else if (cards.get(11) == 807) {
                    twelve.setImageResource(R.drawable.ih);
                } else if (cards.get(11) == 907) {
                    twelve.setImageResource(R.drawable.ii);
                } else if (cards.get(11) == 1007) {
                    twelve.setImageResource(R.drawable.ij);
                }else if (cards.get(11) == 91) {
                    twelve.setImageResource(R.drawable.aa);
                }else if (cards.get(11) == 92) {
                    twelve.setImageResource(R.drawable.ab);
                }else if (cards.get(11) == 93) {
                    twelve.setImageResource(R.drawable.ac);
                }else if (cards.get(11) == 94) {
                    twelve.setImageResource(R.drawable.ad);
                }else if (cards.get(11) == 95) {
                    twelve.setImageResource(R.drawable.ae);
                }else if (cards.get(11) == 96) {
                    twelve.setImageResource(R.drawable.af);
                }else if (cards.get(11) == 97) {
                    twelve.setImageResource(R.drawable.ag);
                }else if (cards.get(11) == 98) {
                    twelve.setImageResource(R.drawable.ah);
                }else if (cards.get(11) == 99) {
                    twelve.setImageResource(R.drawable.aii);
                }else if (cards.get(11) == 100) {
                    twelve.setImageResource(R.drawable.aj);
                }l++;
                }else if(l == 1){

                    twelve.setVisibility(twelve.INVISIBLE);
                    i=0;

                }

            }
        });

        thritin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(m==0){
                //assign images
                if (cards.get(12) == 107) {
                    thritin.setImageResource(R.drawable.ia);
                } else if (cards.get(12) == 207) {
                    thritin.setImageResource(R.drawable.ib);
                } else if (cards.get(12) == 307) {
                    thritin.setImageResource(R.drawable.ic);
                } else if (cards.get(12) == 407) {
                    thritin.setImageResource(R.drawable.icc);
                } else if (cards.get(12) == 507) {
                    thritin.setImageResource(R.drawable.ie);
                } else if (cards.get(12) == 607) {
                    thritin.setImageResource(R.drawable.iee);
                } else if (cards.get(12) == 707) {
                    thritin.setImageResource(R.drawable.ig);
                } else if (cards.get(12) == 807) {
                    thritin.setImageResource(R.drawable.ih);
                } else if (cards.get(12) == 907) {
                    thritin.setImageResource(R.drawable.ii);
                } else if (cards.get(12) == 1007) {
                    thritin.setImageResource(R.drawable.ij);
                }else if (cards.get(12) == 91) {
                    thritin.setImageResource(R.drawable.aa);
                }else if (cards.get(12) == 92) {
                    thritin.setImageResource(R.drawable.ab);
                }else if (cards.get(12) == 93) {
                    thritin.setImageResource(R.drawable.ac);
                }else if (cards.get(12) == 94) {
                    thritin.setImageResource(R.drawable.ad);
                }else if (cards.get(12) == 95) {
                    thritin.setImageResource(R.drawable.ae);
                }else if (cards.get(12) == 96) {
                    thritin.setImageResource(R.drawable.af);
                }else if (cards.get(12) == 97) {
                    thritin.setImageResource(R.drawable.ag);
                }else if (cards.get(12) == 98) {
                    thritin.setImageResource(R.drawable.ah);
                }else if (cards.get(12) == 99) {
                    thritin.setImageResource(R.drawable.aii);
                }else if (cards.get(12) == 100) {
                    thritin.setImageResource(R.drawable.aj);
                }m++;
                }else if(m == 1){

                    thritin.setVisibility(thritin.INVISIBLE);
                    i=0;

                }

            }
        });

       fourtin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(n==0){
                //assign images
                if (cards.get(13) == 107) {
                    fourtin.setImageResource(R.drawable.ia);
                } else if (cards.get(13) == 207) {
                    fourtin.setImageResource(R.drawable.ib);
                } else if (cards.get(13) == 307) {
                    fourtin.setImageResource(R.drawable.ic);
                } else if (cards.get(13) == 407) {
                    fourtin.setImageResource(R.drawable.icc);
                } else if (cards.get(13) == 507) {
                    fourtin.setImageResource(R.drawable.ie);
                } else if (cards.get(13) == 607) {
                    fourtin.setImageResource(R.drawable.iee);
                } else if (cards.get(13) == 707) {
                    fourtin.setImageResource(R.drawable.ig);
                } else if (cards.get(13) == 807) {
                    fourtin.setImageResource(R.drawable.ih);
                } else if (cards.get(13) == 907) {
                    fourtin.setImageResource(R.drawable.ii);
                } else if (cards.get(13) == 1007) {
                    fourtin.setImageResource(R.drawable.ij);
                }else if (cards.get(13) == 91) {
                    fourtin.setImageResource(R.drawable.aa);
                }else if (cards.get(13) == 92) {
                    fourtin.setImageResource(R.drawable.ab);
                }else if (cards.get(13) == 93) {
                    fourtin.setImageResource(R.drawable.ac);
                }else if (cards.get(13) == 94) {
                    fourtin.setImageResource(R.drawable.ad);
                }else if (cards.get(13) == 95) {
                    fourtin.setImageResource(R.drawable.ae);
                }else if (cards.get(13) == 96) {
                    fourtin.setImageResource(R.drawable.af);
                }else if (cards.get(13) == 97) {
                    fourtin.setImageResource(R.drawable.ag);
                }else if (cards.get(13) == 98) {
                    fourtin.setImageResource(R.drawable.ah);
                }else if (cards.get(13) == 99) {
                    fourtin.setImageResource(R.drawable.aii);
                }else if (cards.get(13) == 100) {
                    fourtin.setImageResource(R.drawable.aj);
                }n++;
                }else if(n == 1){

                    fourtin.setVisibility(fourtin.INVISIBLE);
                    i=0;

                }

            }
        });

        fiftin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(o==0){
                //assign images
                if (cards.get(14) == 107) {
                    fiftin.setImageResource(R.drawable.ia);
                } else if (cards.get(14) == 207) {
                    fiftin.setImageResource(R.drawable.ib);
                } else if (cards.get(14) == 307) {
                    fiftin.setImageResource(R.drawable.ic);
                } else if (cards.get(14) == 407) {
                    fiftin.setImageResource(R.drawable.icc);
                } else if (cards.get(14) == 507) {
                    fiftin.setImageResource(R.drawable.ie);
                } else if (cards.get(14) == 607) {
                    fiftin.setImageResource(R.drawable.iee);
                } else if (cards.get(14) == 707) {
                    fiftin.setImageResource(R.drawable.ig);
                } else if (cards.get(14) == 807) {
                    fiftin.setImageResource(R.drawable.ih);
                } else if (cards.get(14) == 907) {
                    fiftin.setImageResource(R.drawable.ii);
                } else if (cards.get(14) == 1007) {
                    fiftin.setImageResource(R.drawable.ij);
                }else if (cards.get(14) == 91) {
                    fiftin.setImageResource(R.drawable.aa);
                }else if (cards.get(14) == 92) {
                    fiftin.setImageResource(R.drawable.ab);
                }else if (cards.get(14) == 93) {
                    fiftin.setImageResource(R.drawable.ac);
                }else if (cards.get(14) == 94) {
                    fiftin.setImageResource(R.drawable.ad);
                }else if (cards.get(14) == 95) {
                    fiftin.setImageResource(R.drawable.ae);
                }else if (cards.get(14) == 96) {
                    fiftin.setImageResource(R.drawable.af);
                }else if (cards.get(14) == 97) {
                    fiftin.setImageResource(R.drawable.ag);
                }else if (cards.get(14) == 98) {
                    fiftin.setImageResource(R.drawable.ah);
                }else if (cards.get(14) == 99) {
                    fiftin.setImageResource(R.drawable.aii);
                }else if (cards.get(14) == 100) {
                    fiftin.setImageResource(R.drawable.aj);
                }o++;
                }else if(o == 1){

                    fiftin.setVisibility(fiftin.INVISIBLE);
                    i=0;

                }

            }
        });

        sixtin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(p==0){
                //assign images
                if (cards.get(15) == 107) {
                    sixtin.setImageResource(R.drawable.ia);
                } else if (cards.get(15) == 207) {
                    sixtin.setImageResource(R.drawable.ib);
                } else if (cards.get(15) == 307) {
                    sixtin.setImageResource(R.drawable.ic);
                } else if (cards.get(15) == 407) {
                    sixtin.setImageResource(R.drawable.icc);
                } else if (cards.get(15) == 507) {
                    sixtin.setImageResource(R.drawable.ie);
                } else if (cards.get(15) == 607) {
                    sixtin.setImageResource(R.drawable.iee);
                } else if (cards.get(15) == 707) {
                    sixtin.setImageResource(R.drawable.ig);
                } else if (cards.get(15) == 807) {
                    sixtin.setImageResource(R.drawable.ih);
                } else if (cards.get(15) == 907) {
                    sixtin.setImageResource(R.drawable.ii);
                } else if (cards.get(15) == 1007) {
                    sixtin.setImageResource(R.drawable.ij);
                }else if (cards.get(15) == 91) {
                    sixtin.setImageResource(R.drawable.aa);
                }else if (cards.get(15) == 92) {
                    sixtin.setImageResource(R.drawable.ab);
                }else if (cards.get(15) == 93) {
                    sixtin.setImageResource(R.drawable.ac);
                }else if (cards.get(15) == 94) {
                    sixtin.setImageResource(R.drawable.ad);
                }else if (cards.get(15) == 95) {
                    sixtin.setImageResource(R.drawable.ae);
                }else if (cards.get(15) == 96) {
                    sixtin.setImageResource(R.drawable.af);
                }else if (cards.get(15) == 97) {
                    sixtin.setImageResource(R.drawable.ag);
                }else if (cards.get(15) == 98) {
                    sixtin.setImageResource(R.drawable.ah);
                }else if (cards.get(15) == 99) {
                    sixtin.setImageResource(R.drawable.aii);
                }else if (cards.get(15) == 100) {
                    sixtin.setImageResource(R.drawable.aj);
                }p++;
                }else if(p == 1){

                    sixtin.setVisibility(sixtin.INVISIBLE);
                    i=0;

                }

            }
        });

        seventin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(q==0){
                //assign images
                if (cards.get(16) == 107) {
                    seventin.setImageResource(R.drawable.ia);
                } else if (cards.get(16) == 207) {
                    seventin.setImageResource(R.drawable.ib);
                } else if (cards.get(16) == 307) {
                    seventin.setImageResource(R.drawable.ic);
                } else if (cards.get(16) == 407) {
                    seventin.setImageResource(R.drawable.icc);
                } else if (cards.get(16) == 507) {
                    seventin.setImageResource(R.drawable.ie);
                } else if (cards.get(16) == 607) {
                    seventin.setImageResource(R.drawable.iee);
                } else if (cards.get(16) == 707) {
                    seventin.setImageResource(R.drawable.ig);
                } else if (cards.get(16) == 807) {
                    seventin.setImageResource(R.drawable.ih);
                } else if (cards.get(16) == 907) {
                    seventin.setImageResource(R.drawable.ii);
                } else if (cards.get(16) == 1007) {
                    seventin.setImageResource(R.drawable.ij);
                }else if (cards.get(16) == 91) {
                    seventin.setImageResource(R.drawable.aa);
                }else if (cards.get(16) == 92) {
                    seventin.setImageResource(R.drawable.ab);
                }else if (cards.get(16) == 93) {
                    seventin.setImageResource(R.drawable.ac);
                }else if (cards.get(16) == 94) {
                    seventin.setImageResource(R.drawable.ad);
                }else if (cards.get(16) == 95) {
                    seventin.setImageResource(R.drawable.ae);
                }else if (cards.get(16) == 96) {
                    seventin.setImageResource(R.drawable.af);
                }else if (cards.get(16) == 97) {
                    seventin.setImageResource(R.drawable.ag);
                }else if (cards.get(16) == 98) {
                    seventin.setImageResource(R.drawable.ah);
                }else if (cards.get(16) == 99) {
                    seventin.setImageResource(R.drawable.aii);
                }else if (cards.get(16) == 100) {
                    seventin.setImageResource(R.drawable.aj);
                }q++;
                }else if(q == 1){

                    seventin.setVisibility(seventin.INVISIBLE);
                    i=0;

                }

            }
        });

        eightin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(r==0){
                //assign images
                if (cards.get(17) == 107) {
                    eightin.setImageResource(R.drawable.ia);
                } else if (cards.get(17) == 207) {
                    eightin.setImageResource(R.drawable.ib);
                } else if (cards.get(17) == 307) {
                    eightin.setImageResource(R.drawable.ic);
                } else if (cards.get(17) == 407) {
                    eightin.setImageResource(R.drawable.icc);
                } else if (cards.get(17) == 507) {
                    eightin.setImageResource(R.drawable.ie);
                } else if (cards.get(17) == 607) {
                    eightin.setImageResource(R.drawable.iee);
                } else if (cards.get(17) == 707) {
                    eightin.setImageResource(R.drawable.ig);
                } else if (cards.get(17) == 807) {
                    eightin.setImageResource(R.drawable.ih);
                } else if (cards.get(17) == 907) {
                    eightin.setImageResource(R.drawable.ii);
                } else if (cards.get(17) == 1007) {
                    eightin.setImageResource(R.drawable.ij);
                }else if (cards.get(17) == 91) {
                    eightin.setImageResource(R.drawable.aa);
                }else if (cards.get(17) == 92) {
                    eightin.setImageResource(R.drawable.ab);
                }else if (cards.get(17) == 93) {
                    eightin.setImageResource(R.drawable.ac);
                }else if (cards.get(17) == 94) {
                    eightin.setImageResource(R.drawable.ad);
                }else if (cards.get(17) == 95) {
                    eightin.setImageResource(R.drawable.ae);
                }else if (cards.get(17) == 96) {
                    eightin.setImageResource(R.drawable.af);
                }else if (cards.get(17) == 97) {
                    eightin.setImageResource(R.drawable.ag);
                }else if (cards.get(17) == 98) {
                    eightin.setImageResource(R.drawable.ah);
                }else if (cards.get(17) == 99) {
                    eightin.setImageResource(R.drawable.aii);
                }else if (cards.get(17) == 100) {
                    eightin.setImageResource(R.drawable.aj);
                }r++;
                }else if(r == 1){

                    eightin.setVisibility(eightin.INVISIBLE);
                    i=0;

                }

            }
        });

        nintin.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(s==0){
                //assign images
                if (cards.get(18) == 107) {
                    nintin.setImageResource(R.drawable.ia);
                } else if (cards.get(18) == 207) {
                    nintin.setImageResource(R.drawable.ib);
                } else if (cards.get(18) == 307) {
                    nintin.setImageResource(R.drawable.ic);
                } else if (cards.get(18) == 407) {
                    nintin.setImageResource(R.drawable.icc);
                } else if (cards.get(18) == 507) {
                    nintin.setImageResource(R.drawable.ie);
                } else if (cards.get(18) == 607) {
                    nintin.setImageResource(R.drawable.iee);
                } else if (cards.get(18) == 707) {
                    nintin.setImageResource(R.drawable.ig);
                } else if (cards.get(18) == 807) {
                    nintin.setImageResource(R.drawable.ih);
                } else if (cards.get(18) == 907) {
                    nintin.setImageResource(R.drawable.ii);
                } else if (cards.get(18) == 1007) {
                    nintin.setImageResource(R.drawable.ij);
                }else if (cards.get(18) == 91) {
                    nintin.setImageResource(R.drawable.aa);
                }else if (cards.get(18) == 92) {
                    nintin.setImageResource(R.drawable.ab);
                }else if (cards.get(18) == 93) {
                    nintin.setImageResource(R.drawable.ac);
                }else if (cards.get(18) == 94) {
                    nintin.setImageResource(R.drawable.ad);
                }else if (cards.get(18) == 95) {
                    nintin.setImageResource(R.drawable.ae);
                }else if (cards.get(18) == 96) {
                    nintin.setImageResource(R.drawable.af);
                }else if (cards.get(18) == 97) {
                    nintin.setImageResource(R.drawable.ag);
                }else if (cards.get(18) == 98) {
                    nintin.setImageResource(R.drawable.ah);
                }else if (cards.get(18) == 99) {
                    nintin.setImageResource(R.drawable.aii);
                }else if (cards.get(18) == 100) {
                    nintin.setImageResource(R.drawable.aj);
                }s++;
                }else if(s == 1){

                    nintin.setVisibility(nintin.INVISIBLE);
                    i=0;

                }

            }
        });

        twenty.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {
                if(t==0){
                //assign images
                if (cards.get(19) == 107) {
                    twenty.setImageResource(R.drawable.ia);
                } else if (cards.get(19) == 207) {
                    twenty.setImageResource(R.drawable.ib);
                } else if (cards.get(19) == 307) {
                    twenty.setImageResource(R.drawable.ic);
                } else if (cards.get(19) == 407) {
                    twenty.setImageResource(R.drawable.icc);
                } else if (cards.get(19) == 507) {
                    twenty.setImageResource(R.drawable.ie);
                } else if (cards.get(19) == 607) {
                    twenty.setImageResource(R.drawable.iee);
                } else if (cards.get(19) == 707) {
                    twenty.setImageResource(R.drawable.ig);
                } else if (cards.get(19) == 807) {
                    twenty.setImageResource(R.drawable.ih);
                } else if (cards.get(19) == 907) {
                    twenty.setImageResource(R.drawable.ii);
                } else if (cards.get(19) == 1007) {
                    twenty.setImageResource(R.drawable.ij);
                }else if (cards.get(19) == 91) {
                    twenty.setImageResource(R.drawable.aa);
                }else if (cards.get(19) == 92) {
                    twenty.setImageResource(R.drawable.ab);
                }else if (cards.get(19) == 93) {
                    twenty.setImageResource(R.drawable.ac);
                }else if (cards.get(19) == 94) {
                    twenty.setImageResource(R.drawable.ad);
                }else if (cards.get(19) == 95) {
                    twenty.setImageResource(R.drawable.ae);
                }else if (cards.get(19) == 96) {
                    twenty.setImageResource(R.drawable.af);
                }else if (cards.get(19) == 97) {
                    twenty.setImageResource(R.drawable.ag);
                }else if (cards.get(19) == 98) {
                    twenty.setImageResource(R.drawable.ah);
                }else if (cards.get(19) == 99) {
                    twenty.setImageResource(R.drawable.aii);
                }else if (cards.get(19) == 100) {
                    twenty.setImageResource(R.drawable.aj);
                }t++;
                }else if(t == 1){

                    twenty.setVisibility(twenty.INVISIBLE);
                    i=0;

                }

            }
        });




    }
}
