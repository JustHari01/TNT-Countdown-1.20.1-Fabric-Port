package org.codeberg.chromatic.countdown;

import java.util.Locale;

// Based on chromatic's CountdownFormat. Java 17 port with explicit locale and bounds.
public final class Settings {
    public boolean enabled=true;
    public int units=2, precision=2;
    public String format="%VALUE%", start="00FF00", end="FF0000";
    public void validate(){
        if(units<0 || units>2 || precision<0 || precision>3 || format==null || format.length()>64 ||
           !format.contains("%VALUE%") || !validColor(start) || !validColor(end))
            throw new IllegalArgumentException("Invalid countdown settings");
    }
    static boolean validColor(String s){return s!=null && s.matches("[0-9a-fA-F]{6}");}
    public String text(float ticks){
        float n=switch(units){case 0->ticks*50;case 1->ticks;default->ticks/20;};
        return format.replace("%VALUE%",String.format(Locale.ROOT,"%."+precision+"f",Math.max(0,n)));
    }
    public int color(float ticks){
        int a=Integer.parseInt(start,16),b=Integer.parseInt(end,16),rgb=0xff000000;
        float p=Math.max(0,Math.min(1,1-ticks/80));
        for(int shift=0;shift<24;shift+=8){
            int x=(a>>shift)&255,y=(b>>shift)&255;
            rgb|=Math.round(x+p*(y-x))<<shift;
        }
        return rgb;
    }
}
