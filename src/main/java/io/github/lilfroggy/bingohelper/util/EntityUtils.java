package io.github.lilfroggy.bingohelper.util;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;

public class EntityUtils {
    private static final Minecraft CLIENT = Minecraft.getInstance();

    @SuppressWarnings({ "unchecked" })
    public static List<Entity> getAllEntitiesOfType(String type) {
        ClientLevel world = CLIENT.level;
        LocalPlayer player = CLIENT.player;
        if (world == null || player == null) return List.of();

        Identifier id = Identifier.tryParse(type);
        if (id == null) return List.of();
        EntityType<?> entityType = BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null);
        if (entityType == null) return List.of();
    
        return (List<Entity>) world.getEntities(entityType, player.getBoundingBox().inflate(100), entity -> true);
    }

    public static Vec3 getEntityMid(Entity entity) {
        return entity.position().add(0, entity.getBbHeight() / 2, 0);
    }

    public static Vec3 getLerpedPos(Entity entity) {
        double tickProgress = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        double x = Mth.lerp(tickProgress, entity.xOld, entity.getX());
        double y = Mth.lerp(tickProgress, entity.yOld, entity.getY());
        double z = Mth.lerp(tickProgress, entity.zOld, entity.getZ());
        return new Vec3(x, y, z);
    }
}