package com.saurabhsvision.stheme;
import android.graphics.*;
import android.content.*;
import java.util.Random;
public final class ThemeArt {
 public static final String[] NAMES={"Aurora Bloom","Sakura Sunrise","Neon Butterfly","Golden Cosmos","Ocean Dream","Mystic Forest","Crystal Lotus","Rainbow Waves","Royal Peacock","Moonlight Deer","Solar Flames","Galaxy Garden"};
 static final int[] BASE={0xff10113b,0xff35124e,0xff0d0840,0xff0e1538,0xff082a55,0xff051e34,0xff240b48,0xff10164a,0xff031d42,0xff08152c,0xff47152a,0xff160d3f};
 static final int[] GLOW={0xffff48c6,0xffff8e76,0xff22dfff,0xffffc44a,0xff12e2c2,0xff42df9d,0xffcf76ff,0xfffa6cb8,0xff43d1ff,0xff8bcbff,0xffff914d,0xff9d5eff};
 public static int base(int t){return BASE[Math.floorMod(t,12)];}
 public static int accent(int t){return GLOW[Math.floorMod(t,12)];}
 public static Bitmap render(int index,int w,int h){
  int t=Math.floorMod(index,12);Bitmap b=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);Paint p=new Paint(3);
  p.setShader(new LinearGradient(0,0,w,h,new int[]{BASE[t],mix(BASE[t],GLOW[t],.38f),0xff060b19},null,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
  Random r=new Random(t*773L+101);for(int i=0;i<34;i++){float x=r.nextFloat()*w,y=r.nextFloat()*h,rad=(.09f+r.nextFloat()*.36f)*w;p.setColor((GLOW[t]&0x00ffffff)|0x16000000);p.setShader(new RadialGradient(x,y,rad,new int[]{(GLOW[t]&0xffffff)|0x65000000,(GLOW[t]&0xffffff)|0x09000000,0x00000000},null,Shader.TileMode.CLAMP));c.drawCircle(x,y,rad,p);}p.setShader(null);
  for(int i=0;i<135;i++){p.setColor(i%3==0?0x99ffffff:(GLOW[t]&0xffffff)|0x88000000);float x=r.nextFloat()*w,y=r.nextFloat()*h;p.setStyle(Paint.Style.FILL);c.drawCircle(x,y,r.nextFloat()*2.7f+.4f,p);}
  // Curved glowing botanical / cosmic ribbons; no source-image copies.
  for(int k=0;k<6;k++){Path path=new Path();float x=w*(.14f+k*.15f);path.moveTo(x,h*1.04f);path.cubicTo(x-w*.45f,h*.76f,x+w*.46f,h*.43f,x-w*.12f,h*.12f);
    p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeWidth(w*(.055f-k*.005f));p.setColor((GLOW[(t+k)%12]&0xffffff)|0x42000000);p.setMaskFilter(new BlurMaskFilter(w*.025f,BlurMaskFilter.Blur.NORMAL));c.drawPath(path,p);p.setMaskFilter(null);p.setStrokeWidth(w*.004f);p.setColor((GLOW[(t+k)%12]&0xffffff)|0xbb000000);c.drawPath(path,p);}
  p.setStyle(Paint.Style.FILL);
  float cx=w*(t%2==0?.53f:.65f),cy=h*.49f,sz=w*.21f;
  for(int j=0;j<10;j++){c.save();c.rotate(j*36,cx,cy);p.setShader(new LinearGradient(cx,cy-sz,cx,cy,new int[]{GLOW[t],0x44ffffff,GLOW[(t+3)%12]},null,Shader.TileMode.CLAMP));c.drawOval(cx-sz*.29f,cy-sz*1.3f,cx+sz*.29f,cy+sz*.08f,p);p.setShader(null);c.restore();}
  p.setShader(new RadialGradient(cx,cy,sz*.29f,new int[]{0xffffffff,GLOW[t],0x00ffffff},null,Shader.TileMode.CLAMP));c.drawCircle(cx,cy,sz*.29f,p);p.setShader(null);return b;
 }
 static int mix(int a,int b,float q){return Color.rgb((int)(Color.red(a)*(1-q)+Color.red(b)*q),(int)(Color.green(a)*(1-q)+Color.green(b)*q),(int)(Color.blue(a)*(1-q)+Color.blue(b)*q));}
}
