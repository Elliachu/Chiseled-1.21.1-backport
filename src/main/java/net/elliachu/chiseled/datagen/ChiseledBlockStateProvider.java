package net.elliachu.chiseled.datagen;

import net.elliachu.chiseled.Chiseled;
import net.elliachu.chiseled.block.ChiseledBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ChiseledBlockStateProvider extends BlockStateProvider {
    public ChiseledBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Chiseled.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //bricks
        blockWithItem(ChiseledBlocks.POLISHED_STONE);
        blockWithItem(ChiseledBlocks.STONE_TILES);
        blockWithItem(ChiseledBlocks.POLISHED_GRANITE_BRICKS);
        blockWithItem(ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
        blockWithItem(ChiseledBlocks.POLISHED_ANDESITE_TILES);
        //cut bricks
        blockWithItem(ChiseledBlocks.CUT_STONE_BRICKS);
        blockWithItem(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
        //stairs
        stairsBlock(ChiseledBlocks.POLISHED_STONE_STAIRS, ChiseledBlocks.POLISHED_STONE);
        stairsBlock(ChiseledBlocks.CUT_STONE_BRICK_STAIRS, ChiseledBlocks.CUT_STONE_BRICKS);
        stairsBlock(ChiseledBlocks.STONE_TILE_STAIRS, ChiseledBlocks.STONE_TILES);
        stairsBlock(ChiseledBlocks.POLISHED_ANDESITE_BRICK_STAIRS, ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
        stairsBlock(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_STAIRS, ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
        stairsBlock(ChiseledBlocks.POLISHED_ANDESITE_TILE_STAIRS, ChiseledBlocks.POLISHED_ANDESITE_TILES);
        //slabs
        slabBlock(ChiseledBlocks.POLISHED_STONE_SLAB, ChiseledBlocks.POLISHED_STONE);
        slabBlock(ChiseledBlocks.CUT_STONE_BRICK_SLAB, ChiseledBlocks.CUT_STONE_BRICKS);
        slabBlock(ChiseledBlocks.STONE_TILE_SLAB, ChiseledBlocks.STONE_TILES);
        slabBlock(ChiseledBlocks.POLISHED_ANDESITE_BRICK_SLAB, ChiseledBlocks.POLISHED_ANDESITE_BRICKS);
        slabBlock(ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICK_SLAB, ChiseledBlocks.CUT_POLISHED_ANDESITE_BRICKS);
        slabBlock(ChiseledBlocks.POLISHED_ANDESITE_TILE_SLAB, ChiseledBlocks.POLISHED_ANDESITE_TILES);
        //walls
        wallBlock(ChiseledBlocks.POLISHED_STONE_WALL.get(),blockTexture(ChiseledBlocks.POLISHED_STONE.get()));
        wallBlock(ChiseledBlocks.STONE_TILE_WALL.get(),blockTexture(ChiseledBlocks.STONE_TILES.get()));
        wallBlock(ChiseledBlocks.POLISHED_ANDESITE_BRICK_WALL.get(),blockTexture(ChiseledBlocks.POLISHED_ANDESITE_BRICKS.get()));
        wallBlock(ChiseledBlocks.POLISHED_ANDESITE_TILE_WALL.get(),blockTexture(ChiseledBlocks.POLISHED_ANDESITE_TILES.get()));
        //cracked bricks
        blockWithItem(ChiseledBlocks.CRACKED_CUT_STONE_BRICKS);
        blockWithItem(ChiseledBlocks.CRACKED_STONE_TILES);
        //mossy bricks
        blockWithItem(ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
        stairsBlock(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_STAIRS, ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
        slabBlock(ChiseledBlocks.MOSSY_CUT_STONE_BRICK_SLAB, ChiseledBlocks.MOSSY_CUT_STONE_BRICKS);
        blockWithItem(ChiseledBlocks.MOSSY_STONE_TILES);
        stairsBlock(ChiseledBlocks.MOSSY_STONE_TILE_STAIRS, ChiseledBlocks.MOSSY_STONE_TILES);
        slabBlock(ChiseledBlocks.MOSSY_STONE_TILE_SLAB, ChiseledBlocks.MOSSY_STONE_TILES);
        wallBlock(ChiseledBlocks.MOSSY_STONE_TILE_WALL.get(),blockTexture(ChiseledBlocks.MOSSY_STONE_TILES.get()));

        //S I N G U L A R  S T O N E  W A L L
        wallBlock(ChiseledBlocks.STONE_WALL.get(),blockTexture(Blocks.STONE));
        wallBlock(ChiseledBlocks.POLISHED_GRANITE_WALL.get(),blockTexture(Blocks.POLISHED_GRANITE));
        wallBlock(ChiseledBlocks.POLISHED_ANDESITE_WALL.get(),blockTexture(Blocks.POLISHED_ANDESITE));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("chiseled:block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("chiseled:block/" + deferredBlock.getId().getPath()));
    }

    private void rotatedPillarBlock(DeferredBlock<RotatedPillarBlock> block) {
        logBlock(block.get());
        blockItem(block);
    }

    private void stairsBlock(DeferredBlock<StairBlock> block, DeferredBlock<Block> fullBlock) {
        stairsBlock(block.get(), blockTexture(fullBlock.get()));
        blockItem(block);
    }

    private void slabBlock(DeferredBlock<SlabBlock> block, DeferredBlock<Block> fullBlock) {
        slabBlock(block.get(), blockTexture(fullBlock.get()), blockTexture(fullBlock.get()));
        blockItem(block);
    }
}
