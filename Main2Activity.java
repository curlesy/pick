package com.curlesyorg.admin.guessed;

import android.os.Handler;
import android.support.annotation.IdRes;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main2Activity extends AppCompatActivity {

    ImageView gee, one, two, three, four, five, six, seven, eight, nine, ten;

    List<Integer> cards;

    int i=0,a=0,b=0,c=0,d=0,e=0,f=0,g=0,h=0,j=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main2);


        one = (ImageView)

                findViewById(R.id.one);

        two = (ImageView)

                findViewById(R.id.two);

        three = (ImageView)

                findViewById(R.id.three);

        four = (ImageView)

                findViewById(R.id.four);

        five = (ImageView)

                findViewById(R.id.five);

        six = (ImageView)

                findViewById(R.id.six);

        seven = (ImageView)

                findViewById(R.id.seven);

        eight = (ImageView)

                findViewById(R.id.eight);

        nine = (ImageView)

                findViewById(R.id.nine);

        ten = (ImageView)

                findViewById(R.id.ten);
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
            }
        });


        one.setOnClickListener(new View.OnClickListener()

        {

            @Override
            public void onClick(View View) {

                if(i == 0) {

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
                    }
                    i++;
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
                }a++;
            }else if(a == 1){

            two.setVisibility(two.INVISIBLE);
            a=0;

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
                }b++;
                }else if(b == 1){

                    three.setVisibility(three.INVISIBLE);
                    b=0;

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
                }j++;
            }else if(j == 1){

            ten.setVisibility(ten.INVISIBLE);
            i=0;

        }

            }
        });


    }

}