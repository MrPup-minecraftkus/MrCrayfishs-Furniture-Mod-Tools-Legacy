package net.mrpup.furniture_mod_tools_legacy.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;


public class RotationTool extends Item {

    private static final String TARGET_MOD_ID = "cfm";

    public RotationTool(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();

        if (player == null) {
            return InteractionResult.PASS;
        }

        BlockState oldState = level.getBlockState(pos);

        if (!isBlockFromTargetMod(oldState)) {
            return InteractionResult.PASS;
        }

        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }

        BlockState newState = oldState.rotate(level, pos, Rotation.CLOCKWISE_90);

        if (!oldState.equals(newState)) {

            level.setBlock(pos, newState, 3);

            level.playSound(
                    null,
                    pos,
                    SoundEvents.WOOD_BREAK,
                    SoundSource.BLOCKS,
                    1.0F,
                    0.8F
            );
        }

        return InteractionResult.SUCCESS;
    }

    private boolean isBlockFromTargetMod(BlockState state) {
        ResourceLocation blockId = ForgeRegistries.BLOCKS.getKey(state.getBlock());

        if (blockId == null) {
            return false;
        }

        return blockId.getNamespace().equals(TARGET_MOD_ID);
    }
}
