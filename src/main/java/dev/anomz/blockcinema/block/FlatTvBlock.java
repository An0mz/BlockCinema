package dev.anomz.blockcinema.block;

import java.util.EnumMap;
import java.util.Map;

import com.mojang.serialization.MapCodec;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A thin TV panel, {@link #DEPTH} pixels deep, against the block behind it: hung on a wall, laid on a floor
 * or stuck to a ceiling. Flat TVs join into big screens like {@link TvBlock}s, but not with them.
 */
public class FlatTvBlock extends TvBlock {
    public static final MapCodec<FlatTvBlock> CODEC = simpleCodec(FlatTvBlock::new);
    /** How deep the panel is, in pixels. */
    public static final int DEPTH = 2;
    private static final Map<Direction, VoxelShape> SHAPES = new EnumMap<>(Direction.class);

    static {
        SHAPES.put(Direction.NORTH, box(0, 0, 16 - DEPTH, 16, 16, 16));
        SHAPES.put(Direction.SOUTH, box(0, 0, 0, 16, 16, DEPTH));
        SHAPES.put(Direction.WEST, box(16 - DEPTH, 0, 0, 16, 16, 16));
        SHAPES.put(Direction.EAST, box(0, 0, 0, DEPTH, 16, 16));
        SHAPES.put(Direction.UP, box(0, 0, 0, 16, DEPTH, 16));
        SHAPES.put(Direction.DOWN, box(0, 16 - DEPTH, 0, 16, 16, 16));
    }

    public FlatTvBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends FlatTvBlock> codec() {
        return CODEC;
    }

    /**
     * Against the face the player clicked, like a painting. Clicking the edge of another flat TV puts the
     * new one beside it, lying the same way, so they join.
     */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        BlockState clicked = context.getLevel().getBlockState(context.getClickedPos().relative(face.getOpposite()));
        FrontAndTop orientation;
        if (clicked.is(this) && clicked.getValue(BlockStateProperties.ORIENTATION).front().getAxis() != face.getAxis()) {
            orientation = clicked.getValue(BlockStateProperties.ORIENTATION);
        } else {
            Direction top = Direction.UP;
            if (face.getAxis() == Direction.Axis.Y) {
                // On a floor or ceiling the top of the picture is the way the player faces, or like the flat
                // TV next to it, so they join.
                top = context.getHorizontalDirection();
                for (Direction side : Direction.Plane.HORIZONTAL) {
                    BlockState neighbor = context.getLevel().getBlockState(context.getClickedPos().relative(side));
                    if (neighbor.is(this) && neighbor.getValue(BlockStateProperties.ORIENTATION).front() == face) {
                        top = neighbor.getValue(BlockStateProperties.ORIENTATION).top();
                        break;
                    }
                }
            }
            orientation = FrontAndTop.fromFrontAndTop(face, top);
        }
        BlockState state = defaultBlockState().setValue(BlockStateProperties.ORIENTATION, orientation);
        return connect(state, context.getLevel(), context.getClickedPos());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(BlockStateProperties.ORIENTATION).front());
    }
}
