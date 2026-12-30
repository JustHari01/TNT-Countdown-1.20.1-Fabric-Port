package org.codeberg.chromatic.countdown;
import java.nio.file.*;
import com.google.gson.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.LoggerFactory;

public class TntCountdownMod implements ClientModInitializer {
    static final Gson JSON=new GsonBuilder().setPrettyPrinting().create();
    public static Settings options=new Settings();
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("countdown-1201.json");
    static void save(){
        try{
            Path tmp=Files.createTempFile(FILE.getParent(),"countdown-",".tmp");
            Files.writeString(tmp,JSON.toJson(options));
            Files.move(tmp,FILE,StandardCopyOption.REPLACE_EXISTING);
        }catch(Exception e){LoggerFactory.getLogger("TntCountdownMod").error("Unable to save settings",e);}
    }
    public void onInitializeClient(){
        if(Files.exists(FILE)){
            try{
                var loaded=JSON.fromJson(Files.readString(FILE),Settings.class);
                loaded.validate();
                options=loaded;
            }catch(Exception e){LoggerFactory.getLogger("TntCountdownMod").warn("Using default countdown settings",e);}
        }
        var key=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.countdown.options",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_UNKNOWN,"category.countdown"));
        ClientTickEvents.END_CLIENT_TICK.register(client->{
            while(key.wasPressed())if(client.currentScreen==null)client.setScreen(new OptionsScreen());
        });
    }
}
