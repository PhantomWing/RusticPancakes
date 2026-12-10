package com.phantomwing.rusticpancakes.gametest;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.FakePlayer;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

/**
 * The calls a test makes whose shape differs between Minecraft versions, each behind a signature every
 * line shares. This is the one test file that differs from line to line, so the bodies don't have to:
 * when a port turns up another such call, it goes here rather than into a body.
 */
public final class TestCompat {
    private TestCompat() {
    }

    /** Fails the test. {@code GameTestHelper.fail} takes only a Component from 1.21.5 to 1.21.8. */
    public static void fail(GameTestHelper helper, String message) {
        helper.fail(message);
    }

    /**
     * What {@code state} drops at {@code pos}, with {@code blockEntity} in it, broken by nothing. 26.4 asks for the
     * breaker and its tool too.
     */
    public static List<ItemStack> drops(BlockState state, ServerLevel level, BlockPos pos, @Nullable BlockEntity blockEntity) {
        return Block.getDrops(state, level, pos, blockEntity);
    }

    /** What a comparator reads from {@code state}. From 1.21.9 the read takes the side it comes from. */
    public static int analogSignal(BlockState state, ServerLevel level, BlockPos pos) {
        return state.getAnalogOutputSignal(level, pos);
    }
    /**
     * A server player for the test to act as. Forge 1.19.2's player list reaches for the network channel
     * of {@code makeMockServerPlayerInLevel}'s player, which has none, so a test gets a FakePlayer of its
     * own here: a fresh profile each time, so tests running side by side don't share an inventory.
     */
    public static ServerPlayer mockServerPlayer(GameTestHelper helper) {
        return new FakePlayer(helper.getLevel(), new GameProfile(UUID.randomUUID(), "test-mock-player"));
    }

    /**
     * Whether the entities within {@code radius} chunks of the world spawn have loaded, which a mock
     * player, placed near the spawn, needs first. 1.21.9 moved the spawn into the level's respawn
     * data, and 26.1 renamed ChunkPos's factory and packing.
     */
    public static boolean entitiesLoadedAroundSpawn(ServerLevel level, int radius) {
        return ChunkPos.rangeClosed(new ChunkPos(level.getSharedSpawnPos()), radius)
                .allMatch(chunk -> level.areEntitiesLoaded(chunk.toLong()));
    }
}
