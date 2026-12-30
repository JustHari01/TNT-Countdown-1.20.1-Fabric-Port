package probe;
import org.codeberg.chromatic.countdown.Settings;
public class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint{
 static void check(boolean ok){if(!ok)throw new AssertionError();}
 public void onPreLaunch(){
  try{
   for(String name:new String[]{"net.minecraft.client.render.entity.TntEntityRenderer","org.codeberg.chromatic.countdown.OptionsScreen"})
    Class.forName(name,false,getClass().getClassLoader()).getDeclaredMethods();
   var s=new Settings();
   s.validate();
   check(s.text(80).equals("4.00"));
   check(s.color(80)==0xff00ff00 && s.color(40)==0xff808000 && s.color(0)==0xffff0000);
   check(s.color(-20)==s.color(0) && s.color(160)==s.color(80));
   s.format="TNT %VALUE%";
   for(int i=0;i<3;i++)for(int n=0;n<4;n++){
    s.units=i;s.precision=n;
    check(s.text(40).equals("TNT "+new String[]{"2000","40","2"}[i]+(n==0?"":"."+"0".repeat(n))));
   }
   check(s.text(0.5f).equals("TNT 0.025"));
   var gson=new com.google.gson.Gson();
   var saved=gson.fromJson(gson.toJson(s),Settings.class);saved.validate();
   check(saved.text(40).equals("TNT 2.000"));
   s.start="X";
   try{s.validate();throw new AssertionError();}catch(IllegalArgumentException ok){}
   System.out.println("PASS renderer transformation, 12 format combinations, partial ticks, color limits and config roundtrip");
   Runtime.getRuntime().halt(0);
  }catch(Throwable t){t.printStackTrace();Runtime.getRuntime().halt(1);}
 }
}
