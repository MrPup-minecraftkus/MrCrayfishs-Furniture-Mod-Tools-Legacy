package net.mrpup.furniture_mod_tools_legacy.item.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;

public class MultiTool extends Item {

    private static final String TARGET_MOD_ID = "cfm";

    private static final int MODE_A_ROTATE = 0;
    private static final int MODE_B_BREAK = 1;

    private static final String NBT_MODE = "ToolMode";

    public MultiTool(Properties properties) {
        super(properties);
    }

    public static int getCurrentMode(ItemStack stack) {
        if (!stack.hasTag() || !stack.getTag().contains(NBT_MODE)) {
            return MODE_A_ROTATE;
        }

        return stack.getTag().getInt(NBT_MODE);
    }

    public static void setMode(ItemStack stack, int mode) {
        stack.getOrCreateTag().putInt(NBT_MODE, mode);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (player.isShiftKeyDown()) {

            if (!level.isClientSide) {

                int currentMode = getCurrentMode(stack);
                int newMode = (currentMode == MODE_A_ROTATE) ? MODE_B_BREAK : MODE_A_ROTATE;
                setMode(stack, newMode);

                Component modeName = getModeName(newMode);

                player.displayClientMessage(
                        Component.literal("Mode changed to: ")
                                .withStyle(ChatFormatting.GOLD)
                                .append(modeName),
                        true
                );
            }

            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
        }

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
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

        int currentMode = getCurrentMode(context.getItemInHand());

        if (currentMode == MODE_A_ROTATE) {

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

        } else if (currentMode == MODE_B_BREAK) {

            boolean broken = level.destroyBlock(pos, true);

            if (broken) {
                level.playSound(
                        null,
                        pos,
                        SoundEvents.ANCIENT_DEBRIS_BREAK,
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                );

                return InteractionResult.SUCCESS;
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack,
                                Level level,
                                List<Component> tooltip,
                                TooltipFlag flag) {

        int currentMode = getCurrentMode(stack);
        Component modeName = getModeName(currentMode);

        Component modeLine = Component.literal("Currently Mode: ")
                .withStyle(ChatFormatting.GRAY)
                .append(modeName);

        tooltip.add(modeLine);

        Component instructionLine = Component.literal("Hold SHIFT + RIGHT CLICK to change the mode")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC);

        tooltip.add(instructionLine);
    }


    private Component getModeName(int mode) {

        if (mode == MODE_A_ROTATE) {
            return Component.literal("Rotation")
                    .withStyle(ChatFormatting.AQUA);
        }
        else if (mode == MODE_B_BREAK) {
            return Component.literal("Break")
                    .withStyle(ChatFormatting.RED);
        }

        return Component.literal("Error - No Mode")
                .withStyle(ChatFormatting.DARK_PURPLE);
    }

    private boolean isBlockFromTargetMod(BlockState state) {
        ResourceLocation blockId = ForgeRegistries.BLOCKS.getKey(state.getBlock());

        if (blockId == null) {
            return false;
        }

        return blockId.getNamespace().equals(TARGET_MOD_ID);
    }

}