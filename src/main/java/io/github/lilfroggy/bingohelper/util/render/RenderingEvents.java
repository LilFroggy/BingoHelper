package io.github.lilfroggy.bingohelper.util.render;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;

public class RenderingEvents {

    public static RenderHandler FILLED = new RenderHandler(RenderLayers.FILLED);
    public static RenderHandler LINE = new RenderHandler(RenderLayers.LINE);
    public static RenderHandler FILLED_NO_DEPTH = new RenderHandler(RenderLayers.FILLED_ESP);
    public static RenderHandler LINE_NO_DEPTH = new RenderHandler(RenderLayers.LINE_ESP);


    public static void init() {
        LevelRenderEvents.COLLECT_SUBMITS.register(FILLED::init);
        LevelRenderEvents.COLLECT_SUBMITS.register(LINE::init);
        LevelRenderEvents.COLLECT_SUBMITS.register(FILLED_NO_DEPTH::init);
        LevelRenderEvents.COLLECT_SUBMITS.register(LINE_NO_DEPTH::init);
    }
}