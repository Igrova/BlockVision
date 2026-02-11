package igrova.blockvision.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.AbstractBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlock.AbstractBlockState.class)
public class BlockVisionMixin {

	@Environment(EnvType.CLIENT)
	@Inject(method = "shouldBlockVision", at = @At("HEAD"), cancellable = true)
	private void noBlockVision(BlockView world, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}
}