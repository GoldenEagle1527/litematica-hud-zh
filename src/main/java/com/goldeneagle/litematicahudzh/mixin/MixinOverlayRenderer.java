package com.goldeneagle.litematicahudzh.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.litematica.render.OverlayRenderer;
import fi.dy.masa.malilib.util.BlockUtils;
import net.minecraft.block.BlockState;

@Mixin(value = OverlayRenderer.class, remap = false)
public abstract class MixinOverlayRenderer {
	@Shadow
	private List<String> blockInfoLines;

	@Inject(
			method = "addBlockInfoLines(Lnet/minecraft/class_2680;)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void litematicaHudZh$localizedBlockName(BlockState state, CallbackInfo ci) {
		this.blockInfoLines.add(state.getBlock().getName().getString());
		this.blockInfoLines.addAll(BlockUtils.getFormattedBlockStateProperties(state));
		ci.cancel();
	}

	@Inject(method = "updateBlockInfoLines", at = @At("RETURN"))
	private void litematicaHudZh$translateTitles(CallbackInfo ci) {
		for (int i = 0; i < this.blockInfoLines.size(); i++) {
			String line = this.blockInfoLines.get(i);
			if (line.contains("Schematic:")) {
				this.blockInfoLines.set(i, line.replace("Schematic:", "原理图:"));
			} else if (line.contains("Client:")) {
				this.blockInfoLines.set(i, line.replace("Client:", "客户端:"));
			}
		}
	}
}
