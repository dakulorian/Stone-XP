package de.dakulorian.stonexp;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

public final class StoneXp implements ModInitializer {
    private static final int XP_PER_BLOCK = 1;

    // Blocks that normally do not drop vanilla XP when mined.
    // Vanilla XP-dropping ores (coal, diamond, emerald, lapis, redstone, etc.)
    // are intentionally excluded to prevent double XP.
    private static final Set<Block> XP_BLOCKS = Set.of(
            Blocks.STONE,
            Blocks.COBBLESTONE,
            Blocks.DEEPSLATE,
            Blocks.COBBLED_DEEPSLATE,
            Blocks.TUFF,
            Blocks.GRANITE,
            Blocks.DIORITE,
            Blocks.ANDESITE,
            Blocks.CALCITE,
            Blocks.DRIPSTONE_BLOCK,
            Blocks.NETHERRACK,
            Blocks.BASALT,
            Blocks.SMOOTH_BASALT,
            Blocks.BLACKSTONE,
            Blocks.END_STONE,
            Blocks.IRON_ORE,
            Blocks.DEEPSLATE_IRON_ORE,
            Blocks.GOLD_ORE,
            Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.COPPER_ORE,
            Blocks.DEEPSLATE_COPPER_ORE,
            Blocks.ANCIENT_DEBRIS
    );

    @Override
    public void onInitialize() {
        PlayerBlockBreakEvents.AFTER.register(
                (Level level, Player player, BlockPos pos,
                 BlockState state, BlockEntity blockEntity) -> {
                    if (level instanceof ServerLevel serverLevel
                            && !player.isCreative()
                            && !player.isSpectator()
                            && XP_BLOCKS.contains(state.getBlock())) {
                        // Spawn a real XP orb so Mending and other XP-orb mechanics work.
                        ExperienceOrb.award(serverLevel, Vec3.atCenterOf(pos), XP_PER_BLOCK);
                    }
                }
        );
    }
}
