package org.codeberg.chromatic.countdown;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.*;
import net.minecraft.text.Text;

final class OptionsScreen extends Screen {
    private final Settings s=TntCountdownMod.JSON.fromJson(TntCountdownMod.JSON.toJson(TntCountdownMod.options),Settings.class);
    private static final String[] UNITS={"Milliseconds","Ticks","Seconds"};
    private boolean invalid;
    OptionsScreen(){super(Text.literal("TNT Countdown"));}
    private TextFieldWidget field(int x,int y,int w,String label,String value,int limit,java.util.function.Consumer<String> changed){
        var f=new TextFieldWidget(textRenderer,x,y,w,18,Text.literal(label));
        f.setMaxLength(limit);f.setText(value);f.setChangedListener(changed);
        return addDrawableChild(f);
    }
    protected void init(){
        int x=width/2-146,y=height/2-78;
        addDrawableChild(ButtonWidget.builder(Text.literal(s.enabled?"Enabled":"Disabled"),b->{
            s.enabled=!s.enabled;b.setMessage(Text.literal(s.enabled?"Enabled":"Disabled"));
        }).dimensions(x,y,92,20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal(UNITS[s.units]),b->{
            s.units=(s.units+1)%3;b.setMessage(Text.literal(UNITS[s.units]));
        }).dimensions(x+96,y,96,20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Decimals: "+s.precision),b->{
            s.precision=(s.precision+1)%4;b.setMessage(Text.literal("Decimals: "+s.precision));
        }).dimensions(x+196,y,96,20).build());
        field(x,y+39,292,"Format",s.format,64,v->s.format=v);
        field(x,y+77,140,"Start color",s.start,6,v->s.start=v);
        field(x+152,y+77,140,"End color",s.end,6,v->s.end=v);
        addDrawableChild(ButtonWidget.builder(Text.literal("Cancel"),b->close()).dimensions(x,y+132,140,20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Save"),b->{
            try{s.validate();}catch(IllegalArgumentException e){invalid=true;return;}
            TntCountdownMod.options=s;TntCountdownMod.save();close();
        }).dimensions(x+152,y+132,140,20).build());
    }
    public void render(DrawContext c,int mx,int my,float delta){
        renderBackground(c);
        int x=width/2-146,y=height/2-78;
        c.drawCenteredTextWithShadow(textRenderer,title,width/2,y-16,0xffffff);
        c.drawTextWithShadow(textRenderer,"Label (include %VALUE%)",x,y+26,0xffffff);
        c.drawTextWithShadow(textRenderer,"Start RGB",x,y+64,0xffffff);
        c.drawTextWithShadow(textRenderer,"End RGB",x+152,y+64,0xffffff);
        if(Settings.validColor(s.start)&&Settings.validColor(s.end)&&s.format.contains("%VALUE%")){
            c.drawCenteredTextWithShadow(textRenderer,textRenderer.trimToWidth(s.text(40),290),width/2,y+108,s.color(40));
        }else c.drawCenteredTextWithShadow(textRenderer,invalid?"Cannot save: check label and RGB":"Use %VALUE% and six hex digits per color",width/2,y+108,0xff9977);
        super.render(c,mx,my,delta);
    }
}
