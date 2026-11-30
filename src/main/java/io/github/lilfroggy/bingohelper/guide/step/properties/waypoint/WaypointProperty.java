package io.github.lilfroggy.bingohelper.guide.step.properties.waypoint;

import java.util.Arrays;
import java.util.List;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.lilfroggy.bingohelper.guide.step.properties.outlineEntities.OutlineEntitiesProperty;
import io.github.lilfroggy.bingohelper.util.render.RenderingEvent;
import io.github.lilfroggy.bingohelper.util.render.RenderingEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;

public class WaypointProperty implements RenderingEvent {
    protected static final Minecraft CLIENT = Minecraft.getInstance();

    private List<OutlineEntitiesProperty> outlineEntities;

    public WaypointEntry[] list;
    public int index;

    public void init() {
        for (WaypointEntry entry : list) {
            entry.init();
        }
    }

    public void reset() {
        index = 0;
    }

    public WaypointEntry current() {
        if (index < 0) index = 0;
        if (index >= list.length) index = list.length - 1;
        WaypointEntry current = this.list[this.index];
        if (current.isWithinRadius()) advance();
        return this.list[this.index];
    }

    public boolean isOnLast() {
        if (list == null || list.length == 0) return true;
        return this.index == this.list.length - 1;
    }

    public void advance() {
        if (isOnLast()) return;
        this.index++;
    }

    public void register(List<OutlineEntitiesProperty> outlineEntities) {
        init();
        this.outlineEntities = outlineEntities;
        RenderingEvents.LINE.register(this);
    }

    public void unregister() {
        RenderingEvents.LINE.unregister(this);
    }

    @Override
    public void render(LevelRenderContext context, PoseStack.Pose pose, VertexConsumer consumer) {
        WaypointEntry entry = current();
        if (entry.isWithinRadius()) return;

        if (outlineEntities != null && outlineEntities.stream().anyMatch(OutlineEntitiesProperty::hasMatch)) {
            return;
        }

        entry.render(context, pose, consumer);
    }

    @Override
    public String toString() {
        return "WaypointProperty{" +
                "index=" + index +
                ", isOnLast=" + isOnLast() +
                ", list=" + Arrays.toString(list) +
                '}';
    }
}