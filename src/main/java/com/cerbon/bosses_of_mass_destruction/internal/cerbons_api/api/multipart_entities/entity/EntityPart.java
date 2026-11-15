package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.entity;

import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.OrientedBox;
import com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util.QuaternionD;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

public final class EntityPart {
    private boolean changed = true;
    private double offX;
    private double offY;
    private double offZ;
    private double x;
    private double y;
    private double z;
    private final AABB box;
    private double px;
    private double py;
    private double pz;
    private QuaternionD rotation;
    private @Nullable EntityPart parent;

    EntityPart(@Nullable EntityPart parent, AABB box, boolean center, double offX, double offY, double offZ) {
        this.parent = parent;
        this.offX = offX;
        this.offY = offY;
        this.offZ = offZ;
        this.rotation = QuaternionD.IDENTITY;
        if (center) {
            box = box.move(-box.minX - box.getXsize() / 2, -box.minY - box.getXsize() / 2, -box.minZ - box.getXsize() / 2);
        }
        this.box = box;
        setX(0.0);
        setY(0.0);
        setZ(0.0);
    }

    void setParent(@Nullable EntityPart parent) {
        this.parent = parent;
    }

    public void setOffX(double offX) {
        this.offX = offX;
        changed = true;
    }

    public void setOffY(double offY) {
        this.offY = offY;
        changed = true;
    }

    public void setOffZ(double offZ) {
        this.offZ = offZ;
        changed = true;
    }

    public void setX(double x) {
        this.x = x + offX;
        changed = true;
    }

    public void setY(double y) {
        this.y = y + offY;
        changed = true;
    }

    public void setZ(double z) {
        this.z = z + offZ;
        changed = true;
    }

    public void setPivotX(double px) {
        this.px = px;
        changed = true;
    }

    public void setPivotY(double py) {
        this.py = py;
        changed = true;
    }

    public void setPivotZ(double pz) {
        this.pz = pz;
        changed = true;
    }

    public void setRotation(QuaternionD rotation) {
        this.rotation = rotation;
        changed = true;
    }

    public void rotate(QuaternionD quaternion) {
        rotation = rotation.hamiltonProduct(quaternion);
        changed = true;
    }

    public void rotate(double pitch, double yaw, double roll, boolean degrees) {
        rotation = rotation.hamiltonProduct(new QuaternionD(pitch, yaw, roll, degrees));
        changed = true;
    }

    public void setRotation(double pitch, double yaw, double roll, boolean degrees) {
        rotation = new QuaternionD(pitch, yaw, roll, degrees);
        changed = true;
    }

    void setChanged(boolean changed) {
        this.changed = changed;
    }

    boolean isChanged() {
        return changed;
    }

    public OrientedBox getBox() {
        OrientedBox orientedBox = new OrientedBox(box);
        return transformChild(orientedBox);
    }

    private OrientedBox transformChild(OrientedBox orientedBox) {
        if (parent != null) {
            orientedBox = parent.transformChild(orientedBox);
        }
        return orientedBox.transform(x, y, z, px, py, pz, rotation);
    }
}
