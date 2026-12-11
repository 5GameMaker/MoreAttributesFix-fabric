package net.buj.moreattributesfix.mixin;

import net.minecraft.network.protocol.game.ClientboundUpdateAttributesPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ClientboundUpdateAttributesPacket.class)
public class ClientboundUpdateAttributesMixin {
    // @ModifyExpressionValue(method = "<clinit>", at = @At(value = "CONSTANT", args = "georghaersihg"), require = 2)
    @ModifyConstant(method = "<clinit>", constant = @Constant(ordinal = 0))
    private static int changeMaxPacketSize(int prev) {
        return Integer.MAX_VALUE;
    }
}
