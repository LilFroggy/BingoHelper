package io.github.lilfroggy.bingohelper.util.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public class RenderHandler {

    private final RenderType renderType;
    private final List<RenderingEvent> listeners = new CopyOnWriteArrayList<>();

    public RenderHandler(RenderType renderType) {
        this.renderType = renderType;
    }

    public void register(RenderingEvent listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void unregister(RenderingEvent listener) {
        listeners.remove(listener);
    }

    public void invoke(Consumer<RenderingEvent> action) {
        if (listeners.isEmpty()) return;
        for (RenderingEvent listener : listeners) {
            action.accept(listener);
        }
    }

    public void init(LevelRenderContext context) {
        if (listeners.isEmpty()) return;

        LevelRenderState worldState = context.levelState();
        PoseStack matrices = context.poseStack();
        SubmitNodeCollector collector = context.submitNodeCollector();
        if (worldState == null || matrices == null || collector == null) return;

        collector.submitCustomGeometry(matrices, renderType, (pose, consumer) ->
                invoke(listener -> listener.render(context, pose, consumer)));
    }
}