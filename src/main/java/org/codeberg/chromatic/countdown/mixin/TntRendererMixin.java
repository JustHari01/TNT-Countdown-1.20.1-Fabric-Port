package org.codeberg.chromatic.countdown.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.TntEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.TntEntity;
import org.codeberg.chromatic.countdown.TntCountdownMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TntEntityRenderer.class)
abstract class TntRendererMixin {
    @Inject(method="render(Lnet/minecraft/entity/TntEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",at=@At("HEAD"))
    private void countdown$render(TntEntity tnt,float yaw,float delta,MatrixStack matrices,VertexConsumerProvider buffers,int light,CallbackInfo ci){
        var options=TntCountdownMod.options;
        var client=MinecraftClient.getInstance();
        var dispatcher=client.getEntityRenderDispatcher();
        if(!options.enabled || client.options.hudHidden || tnt.getFuse()<=0 || dispatcher.getSquaredDistanceToCamera(tnt)>4096)return;
        float ticks=tnt.getFuse()-delta;
        String label=options.text(ticks);
        var font=client.textRenderer;
        matrices.push();
        try {
            matrices.translate(0,tnt.getHeight()+0.45,0);
            matrices.multiply(dispatcher.getRotation());
            matrices.scale(-0.025f,-0.025f,0.025f);
            font.draw(label,-font.getWidth(label)/2f,0,options.color(ticks),true,matrices.peek().getPositionMatrix(),
                buffers,TextRenderer.TextLayerType.NORMAL,0x40000000,light);
        } finally { matrices.pop(); }
    }
}
