package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.entity;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.CompoundOrientedBox;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.OrientedBox;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public final class EntityBounds {
    private CompoundOrientedBox cache;
    private final Map<String, EntityPart> partMap;
    private final @Nullable MutableBox overrideBox;

    EntityBounds(Map<String, EntityPart> partMap, @Nullable AABB overrideBox) {
        this.partMap = partMap;
        this.overrideBox = overrideBox != null ? new MutableBox(overrideBox) : null;
    }

    public @Nullable MutableBox getOverrideBox() {
        return overrideBox;
    }

    public boolean hasPart(String name) {
        return partMap.get(name) != null;
    }

    public EntityPart getPart(String name) {
        return partMap.get(name);
    }

    public @Nullable String raycast(Vec3 start, Vec3 end) {
        double t = 1.00001;
        String result = null;
        for (Map.Entry<String, EntityPart> entry : partMap.entrySet()) {
            double tmp = entry.getValue().getBox().raycast(start, end);
            if (tmp != -1 && tmp < t) {
                t = tmp;
                result = entry.getKey();
            }
        }
        return result;
    }

    public CompoundOrientedBox getBox(AABB bounds) {
        boolean changed = cache == null;
        for (EntityPart value : partMap.values()) {
            if (value.isChanged()) {
                changed = true;
                value.setChanged(false);
            }
        }
        if (changed) {
            List<OrientedBox> parts = new ObjectArrayList<>(partMap.size());
            for (EntityPart value : partMap.values()) {
                parts.add(value.getBox());
            }
            cache = new CompoundOrientedBox(bounds, parts, overrideBox);
        }
        return cache.withBounds(bounds);
    }

    public static EntityBoundsBuilder builder() {
        return new EntityBoundsBuilder();
    }

    public interface Factory {
        EntityBounds create();
    }

    public static final class EntityBoundsBuilder {
        private final Map<String, EntityPartInfo> partInfos = new Object2ObjectLinkedOpenHashMap<>();
        private AABB overrideBox = null;

        EntityBoundsBuilder addInfo(EntityPartInfo info) {
            if (info.parent != null && !partInfos.containsKey(info.parent)) {
                throw new RuntimeException("Unknown part: " + info.parent + ", did you register a child before a parent");
            }
            partInfos.put(info.name, info);
            return this;
        }

        public EntityBoundsBuilder overrideCollisionBox(AABB box) {
            this.overrideBox = box;
            return this;
        }

        public EntityPartInfoBuilder add(String name) {
            if (partInfos.containsKey(name)) {
                throw new RuntimeException("Duplicate part: " + name);
            }
            return new EntityPartInfoBuilder(this, name);
        }

        public Factory getFactory() {
            Map<String, EntityPartInfo> copy = new Object2ObjectLinkedOpenHashMap<>(partInfos);
            return () -> {
                Map<String, EntityPart> partMap = new Object2ObjectOpenHashMap<>();
                for (Map.Entry<String, EntityPartInfo> entry : copy.entrySet()) {
                    EntityPartInfo info = entry.getValue();
                    EntityPart entityPart = new EntityPart(info.parent != null ? partMap.get(info.parent) : null, info.bounds, false, info.x, info.y, info.z);
                    entityPart.setPivotX(info.px);
                    entityPart.setPivotY(info.py);
                    entityPart.setPivotZ(info.pz);
                    partMap.put(entry.getKey(), entityPart);
                }
                return new EntityBounds(partMap, overrideBox);
            };
        }
    }

    public static final class EntityPartInfoBuilder {
        final EntityBoundsBuilder builder;
        @Nullable String parent;
        final String name;
        double x;
        double y;
        double z;
        double px;
        double py;
        double pz;
        AABB bounds;

        EntityPartInfoBuilder(EntityBoundsBuilder builder, String name) {
            this.builder = builder;
            this.name = name;
        }

        public EntityPartInfoBuilder setOffset(double x, double y, double z) {
            this.x = x;
            this.y = y;
            this.z = z;
            return this;
        }

        public EntityPartInfoBuilder setPivot(double x, double y, double z) {
            this.px = x;
            this.py = y;
            this.pz = z;
            return this;
        }

        public EntityPartInfoBuilder setParent(@Nullable String parent) {
            this.parent = parent;
            return this;
        }

        public EntityPartInfoBuilder setBounds(AABB bounds) {
            this.bounds = bounds;
            return this;
        }

        public EntityPartInfoBuilder setBounds(double xLength, double yLength, double zLength) {
            this.bounds = new AABB(-xLength / 2, -yLength / 2, -zLength / 2, xLength / 2, yLength / 2, zLength / 2);
            return this;
        }

        public EntityBoundsBuilder build() {
            return builder.addInfo(new EntityPartInfo(parent, name, x, y, z, px, py, pz, bounds));
        }
    }

    private record EntityPartInfo(@Nullable String parent, String name, double x, double y, double z, double px, double py, double pz, AABB bounds) {
    }
}
