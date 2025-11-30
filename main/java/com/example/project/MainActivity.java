package com.example.project;

import static com.example.project.display.colorList;
import static com.example.project.display.current_brush;
import static com.example.project.display.pathList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.pm.ActivityInfo;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import pl.droidsonroids.gif.GifImageView;


public class MainActivity extends AppCompatActivity {


    GifImageView iv,gifReward;
    display helpImage;
    TextView viewTheLatter;
    AppCompatButton b1,b2;
    boolean yes=false;
    int i=0, j=0;
    int images[]={R.raw.latter_a1, R.raw.latter_b, R.raw.latter_b1, R.raw.latter_c,
            R.raw.latter_c1, R.raw.latter_d, R.raw.latter_d1, R.raw.latter_e, R.raw.latter_e1,
            R.raw.latter_z, R.raw.latter_z1, R.raw.latter_h, R.raw.latter_h1, R.raw.latter_l1,
            R.raw.latter_o, R.raw.latter_p1, R.raw.latter_a};
    int help[]={R.raw.helplatter_a, R.raw.helplatter_a1, R.raw.helplatter_b, R.raw.helplatter_b1,
            R.raw.helplatter_c, R.raw.helplatter_c1, R.raw.helplatter_d, R.raw.helplatter_d1,
            R.raw.helplatter_e, R.raw.helplatter_e1, R.raw.helplatter_z, R.raw.helplatter_z1,
            R.raw.helplatter_h, R.raw.helplatter_h1, R.raw.helplatter_l1, R.raw.helplatter_o,
            R.raw.helplatter_p1,};

    String[] text_View ={"Α","β","Β","γ","Γ","δ","Δ","ε","Ε","ζ","Ζ","η","Η","Λ","ο","Ρ"};

    int reward[]={R.raw.minion, R.raw.celeb, R.raw.bf6};
    public static Path path = new Path();
    public static Paint paint_brush = new Paint();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        this.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        ConstraintLayout constraintLayout = findViewById(R.id.mainLayout);

        AnimationDrawable animationDrawable = (AnimationDrawable) constraintLayout.getBackground();
        animationDrawable.setEnterFadeDuration(2500);
        animationDrawable.setExitFadeDuration(5000);
        animationDrawable.start();

        viewTheLatter=(TextView) findViewById(R.id.text_latter);
        helpImage=(display) findViewById(R.id.viewDisplay);
        gifReward=(GifImageView) findViewById(R.id.viewReward);
        iv=(GifImageView) findViewById(R.id.gifImageView);
        b1=(AppCompatButton) findViewById(R.id.next);
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                iv.setVisibility(View.INVISIBLE);
                viewTheLatter.setVisibility(View.INVISIBLE);
                gifReward.setVisibility(View.VISIBLE);
                b1.setVisibility(View.INVISIBLE);
                new Handler().postDelayed(new Runnable(){
                    public void run() {
                        iv.setVisibility(View.VISIBLE);
                        viewTheLatter.setVisibility(View.VISIBLE);
                        gifReward.setVisibility(View.INVISIBLE);
                    }
                }, 1500);
                new Handler().postDelayed(new Runnable(){
                    public void run() {
                        b1.setVisibility(View.VISIBLE);
                    }
                }, 5000);
                viewTheLatter.setText(text_View[i]);
                iv.setImageResource(images[i]);
                gifReward.setImageResource(reward[j]);
                i++;
                j++;
                if(i==17)
                    i=0;
                if(j==4)
                    j=0;
                if(yes){
                    helpImage.setBackgroundColor(Color.WHITE);
                    yes=false;}
                pathList.clear();
                colorList.clear();
                path.reset();
            }
        });

        b2=(AppCompatButton) findViewById(R.id.helpButton);
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                helpImage.setBackgroundResource(help[i]);
               if(!yes){
                   helpImage.setVisibility(View.VISIBLE);
                    yes=true;}
               else{
                   helpImage.setBackgroundColor(Color.WHITE);
                   yes=false;}
            }
        });
    }

    public void pencil(View view) {
        paint_brush.setColor(Color.BLACK);
        currentColor(paint_brush.getColor());
    }

    public void eraser(View view) { /*σβήστρα*/
        pathList.clear();
        colorList.clear();
        path.reset();
        helpImage.setBackgroundColor(Color.WHITE);
    }

    public void redColor(View view) { /*Κόκκινο*/
        paint_brush.setColor(Color.RED);
        currentColor(paint_brush.getColor());
    }

    public void yellowColor(View view) { /*κίτρινο*/
        paint_brush.setColor(Color.YELLOW);
        currentColor(paint_brush.getColor());
    }

    public void greenColor(View view) {/*πράσινο*/
        paint_brush.setColor(Color.GREEN);
        currentColor(paint_brush.getColor());
    }

    public void blueColor(View view) { /*μπλε*/
        paint_brush.setColor(Color.BLUE);
        currentColor(paint_brush.getColor());
    }

    public void purpleColor(View view){ /*μωβ*/
        paint_brush.setColor(Color.rgb( 112, 39, 195 ));
        currentColor(paint_brush.getColor());
    }
    public void currentColor(int c){
        current_brush = c;
        path = new Path();
    }

}