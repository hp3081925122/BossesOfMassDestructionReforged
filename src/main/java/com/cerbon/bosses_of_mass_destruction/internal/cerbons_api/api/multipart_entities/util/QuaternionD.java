package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util;

import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;

public final class QuaternionD {
    public static final QuaternionD IDENTITY = new QuaternionD(0, 0, 0, 1);
    private final double x;
    private final double y;
    private final double z;
    private final double w;

    public QuaternionD(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public QuaternionD(Vec3 axis, double rotationAngle, boolean degrees) {
        if (degrees) {
            rotationAngle *= 0.017453292F;
        }
        double f = Math.sin(rotationAngle / 2.0);
        x = axis.x * f;
        y = axis.y * f;
        z = axis.z * f;
        w = Math.cos(rotationAngle / 2.0);
    }

    public QuaternionD(double pitch, double yaw, double roll, boolean degrees) {
        if (degrees) {
            pitch *= 0.017453292F;
            yaw *= 0.017453292F;
            roll *= 0.017453292F;
        }
        double f = Math.sin(0.5F * pitch);
        double g = Math.cos(0.5F * pitch);
        double h = Math.sin(0.5F * yaw);
        double i = Math.cos(0.5F * yaw);
        double j = Math.sin(0.5F * roll);
        double k = Math.cos(0.5F * roll);
        x = f * i * k + g * h * j;
        y = g * h * k - f * i * j;
        z = f * h * k + g * i * j;
        w = g * i * k - f * h * j;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getW() {
        return w;
    }

    public QuaternionD hamiltonProduct(QuaternionD other) {
        double f = getX();
        double g = getY();
        double h = getZ();
        double i = getW();
        double j = other.getX();
        double k = other.getY();
        double l = other.getZ();
        double m = other.getW();
        return new QuaternionD(
                i * j + f * m + g * l - h * k,
                i * k - f * l + g * m + h * j,
                i * l + f * k - g * j + h * m,
                i * m - f * j - g * k - h * l
        );
    }

    public Quaternionf toFloatQuat() {
        return new Quaternionf((float) x, (float) y, (float) z, (float) w);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        QuaternionD that = (QuaternionD) o;
        if (Double.compare(that.x, x) != 0) {
            return false;
        }
        if (Double.compare(that.y, y) != 0) {
            return false;
        }
        if (Double.compare(that.z, z) != 0) {
            return false;
        }
        return Double.compare(that.w, w) == 0;
    }

    @Override
    public int hashCode() {
        int result;
        long temp;
        temp = Double.doubleToLongBits(x);
        result = (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(z);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(w);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        return result;
    }
}
