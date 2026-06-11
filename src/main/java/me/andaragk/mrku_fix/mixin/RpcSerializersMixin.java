package me.andaragk.mrku_fix.mixin;

import net.minecraft.core.DefaultedRegistry;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "cn.chloeprime.commons_impl.rpc.serialization.RpcSerializers", remap = false)
public abstract class RpcSerializersMixin {
    @Redirect(
            method = "bakeSerializersForRegistries",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/core/DefaultedRegistry;get(Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;"
            ),
            remap = false
    )
    private static Object mrkuFix$skipDefaultlessRegistry(DefaultedRegistry<?> registry, ResourceLocation id) {
        try {
            return registry.get(id);
        } catch (NullPointerException exception) {
            if (id == null && exception.getMessage() != null && exception.getMessage().contains("defaultValue")) {
                return new Object();
            }
            throw exception;
        }
    }
}
