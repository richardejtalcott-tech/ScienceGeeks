package com.sciencegeek.app;

import android.content.Context;
import android.graphics.*;
import android.view.View;

public class OxygenSplashView extends View {
    private final Paint p=new Paint(3); private float phase=0;
    public OxygenSplashView(Context c){super(c);p.setTypeface(Typeface.create("sans",Typeface.BOLD));}
    @Override protected void onDraw(Canvas c){super.onDraw(c); float w=getWidth(),h=getHeight(),cx=w/2,cy=h/2-20; c.drawColor(Color.rgb(1,5,14));
        p.setStrokeWidth(2); for(int i=0;i<100;i++){float x=(i*79%997)/997f*w,y=(i*137%991)/991f*h; p.setColor(Color.argb(80+(i%4)*35,180,205,255)); c.drawCircle(x,y,1+(i%3),p);} 
        float r=Math.min(w,h)*.16f; p.setStyle(Paint.Style.FILL); for(int i=0;i<16;i++){double a=i*2*Math.PI/16;float x=cx+(float)Math.cos(a)*r*.34f,y=cy+(float)Math.sin(a)*r*.34f;p.setColor(i%2==0?Color.rgb(180,54,70):Color.rgb(80,105,160));c.drawCircle(x,y,r*.105f,p);} 
        p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(4); for(int k=0;k<3;k++){c.save();c.rotate(k*60+phase,cx,cy);p.setColor(k==0?Color.rgb(210,185,90):(k==1?Color.rgb(85,145,220):Color.rgb(185,75,95)));c.drawOval(cx-r*1.65f,cy-r*.62f,cx+r*1.65f,cy+r*.62f,p);c.restore();}
        p.setStyle(Paint.Style.FILL); for(int i=0;i<8;i++){double a=phase*.025+i*Math.PI/4;float rr=(i<2?r*1.5f:r*.95f);float x=cx+(float)Math.cos(a)*rr,y=cy+(float)Math.sin(a)*rr*.55f;p.setColor(Color.WHITE);c.drawCircle(x,y,r*.045f,p);} 
        p.setTextAlign(Paint.Align.CENTER);p.setColor(Color.WHITE);p.setTextSize(Math.min(w,h)*.075f);c.drawText("SCIENCE GEEK",cx,cy+r*2.15f,p);p.setColor(Color.rgb(214,188,95));p.setTextSize(Math.min(w,h)*.027f);c.drawText("Explore matter from atoms to the universe",cx,cy+r*2.55f,p);
        phase+=1.2f;postInvalidateOnAnimation(); }
}
