package com.cerbon.bosses_of_mass_destruction.internal.cerbons_api.api.multipart_entities.util;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class OrientedBox {
    private final Vec3 center;
    private final Vec3 halfExtents;
    private final QuaternionD rotation;
    private AABB extents;
    private Matrix3d matrix;
    private Matrix3d inverse;
    private Vec3[] vertices;
    private Vec3[] basis;

    public OrientedBox(AABB box) {
        center = box.getCenter();
        halfExtents = new Vec3(box.getXsize() / 2, box.getYsize() / 2, box.getZsize() / 2);
        rotation = QuaternionD.IDENTITY;
    }

    public OrientedBox(Vec3 center, Vec3 halfExtents, QuaternionD rotation) {
        this.center = center;
        this.halfExtents = halfExtents;
        this.rotation = rotation;
    }

    public OrientedBox(double minX, double minY, double minZ, double maxX, double maxY, double maxZ, QuaternionD rotation) {
        center = new Vec3((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
        halfExtents = new Vec3((maxX - minX) / 2, (maxY - minY) / 2, (maxZ - minZ) / 2);
        this.rotation = rotation;
    }

    private OrientedBox(Vec3 center, Vec3 halfExtents, QuaternionD rotation, Matrix3d matrix, Matrix3d inverse, Vec3[] basis) {
        this.center = center;
        this.halfExtents = halfExtents;
        this.rotation = rotation;
        this.matrix = matrix;
        this.inverse = inverse;
        this.basis = basis;
    }

    public Matrix3d getMatrix() {
        if (matrix == null) {
            matrix = new Matrix3d(rotation);
        }
        return matrix;
    }

    public Matrix3d getInverse() {
        if (inverse == null) {
            inverse = getMatrix().invert();
        }
        return inverse;
    }

    public AABB getExtents() {
        if (extents == null) {
            extents = new AABB(halfExtents.multiply(-1, -1, -1), halfExtents);
        }
        return extents;
    }

    public Vec3[] getBasis() {
        if (basis == null) {
            basis = getMatrix().getBasis();
        }
        return basis;
    }

    public OrientedBox rotate(QuaternionD quaternion) {
        if (QuaternionD.IDENTITY.equals(quaternion)) {
            return this;
        }
        return new OrientedBox(center, halfExtents, rotation.hamiltonProduct(quaternion));
    }

    public OrientedBox translate(double x, double y, double z) {
        if (x == 0 && y == 0 && z == 0) {
            return this;
        }
        Matrix3d m = getMatrix();
        double transX = m.transformX(x, y, z);
        double transY = m.transformY(x, y, z);
        double transZ = m.transformZ(x, y, z);
        return new OrientedBox(center.add(transX, transY, transZ), halfExtents, rotation, m, inverse, basis);
    }

    public OrientedBox transform(double x, double y, double z, double pivotX, double pivotY, double pivotZ, QuaternionD quaternion) {
        Vec3 vec = getMatrix().transform(x - pivotX, y - pivotY, z - pivotZ);
        boolean bl = quaternion.equals(QuaternionD.IDENTITY);
        return new OrientedBox(center.add(vec), halfExtents, rotation.hamiltonProduct(quaternion), bl ? matrix : null, bl ? inverse : null, bl ? basis : null)
                .translate(pivotX, pivotY, pivotZ);
    }

    public QuaternionD getRotation() {
        return rotation;
    }

    public Vec3 getCenter() {
        return center;
    }

    public Vec3 getHalfExtents() {
        return halfExtents;
    }

    public OrientedBox offset(double x, double y, double z) {
        return new OrientedBox(center.add(x, y, z), halfExtents, rotation, matrix, inverse, basis);
    }

    private void computeVertices() {
        AABB box = getExtents();
        Vec3[] localVertices = getVertices(box);
        this.vertices = new Vec3[8];
        Matrix3d m = getMatrix();
        for (int i = 0; i < localVertices.length; i++) {
            this.vertices[i] = m.transform(localVertices[i]).add(center);
        }
    }

    public Vec3[] getWorldVertices() {
        if (vertices == null) {
            computeVertices();
        }
        return vertices;
    }

    public static Vec3[] getVertices(AABB box) {
        Vec3[] vertices = new Vec3[8];
        int index = 0;
        Direction.AxisDirection[] axisDirections = Direction.AxisDirection.values();
        for (Direction.AxisDirection x : axisDirections) {
            for (Direction.AxisDirection y : axisDirections) {
                for (Direction.AxisDirection z : axisDirections) {
                    vertices[index++] = new Vec3(getPoint(box, x, Direction.Axis.X), getPoint(box, y, Direction.Axis.Y), getPoint(box, z, Direction.Axis.Z));
                }
            }
        }
        return vertices;
    }

    private static double getPoint(AABB box, Direction.AxisDirection direction, Direction.Axis axis) {
        return direction == Direction.AxisDirection.NEGATIVE ? box.min(axis) : box.max(axis);
    }

    public boolean intersects(AABB other) {
        return intersects(getVertices(other));
    }

    public boolean intersects(Vec3[] otherVertices) {
        if (vertices == null) {
            computeVertices();
        }
        Vec3[] vertices1 = vertices;
        Vec3[] normals1 = getBasis();
        for (Vec3 normal : normals1) {
            if (!sat(normal, vertices1, otherVertices)) {
                return false;
            }
        }
        Vec3[] normals2 = Matrix3d.IDENTITY_BASIS;
        for (Vec3 normal : normals2) {
            if (!sat(normal, vertices1, otherVertices)) {
                return false;
            }
        }
        for (int i = 0; i < normals1.length; i++) {
            for (int j = i; j < normals2.length; j++) {
                Vec3 normal = cross(normals1[i], normals2[j]);
                if (!sat(normal, vertices1, otherVertices)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static Vec3 cross(Vec3 first, Vec3 second) {
        return new Vec3(
                first.y * second.z - first.z * second.y,
                first.z * second.x - first.x * second.z,
                first.x * second.y - first.y * second.x
        );
    }

    private static boolean sat(Vec3 normal, Vec3[] vertices1, Vec3[] vertices2) {
        double min1 = Double.MAX_VALUE;
        double max1 = -Double.MAX_VALUE;
        for (Vec3 d : vertices1) {
            double v = d.dot(normal);
            min1 = Math.min(min1, v);
            max1 = Math.max(max1, v);
        }
        double min2 = Double.MAX_VALUE;
        double max2 = -Double.MAX_VALUE;
        for (Vec3 vec3d : vertices2) {
            double v = vec3d.dot(normal);
            min2 = Math.min(min2, v);
            max2 = Math.max(max2, v);
        }
        return min1 <= min2 && min2 <= max1 || min2 <= min1 && min1 <= max2;
    }

    public double raycast(Vec3 start, Vec3 end) {
        Matrix3d inv = getInverse();
        Vec3 d = inv.transform(start.x - center.x, start.y - center.y, start.z - center.z);
        Vec3 e = inv.transform(end.x - center.x, end.y - center.y, end.z - center.z);
        return raycast0(d, e);
    }

    private double raycast0(Vec3 start, Vec3 end) {
        double d = end.x - start.x;
        double e = end.y - start.y;
        double f = end.z - start.z;
        double[] t = new double[]{1};
        Direction direction = traceCollisionSide(getExtents(), start, t, d, e, f);
        if (direction != null) {
            return t[0];
        }
        return -1;
    }

    @Nullable
    private static Direction traceCollisionSide(AABB box, Vec3 intersectingVector, double[] traceDistanceResult, double xDelta, double yDelta, double zDelta) {
        Direction approachDirection = null;
        if (xDelta > 1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, xDelta, yDelta, zDelta, box.minX, box.minY, box.maxY, box.minZ, box.maxZ, Direction.WEST, intersectingVector.x, intersectingVector.y, intersectingVector.z);
        } else if (xDelta < -1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, xDelta, yDelta, zDelta, box.maxX, box.minY, box.maxY, box.minZ, box.maxZ, Direction.EAST, intersectingVector.x, intersectingVector.y, intersectingVector.z);
        }
        if (yDelta > 1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, yDelta, zDelta, xDelta, box.minY, box.minZ, box.maxZ, box.minX, box.maxX, Direction.DOWN, intersectingVector.y, intersectingVector.z, intersectingVector.x);
        } else if (yDelta < -1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, yDelta, zDelta, xDelta, box.maxY, box.minZ, box.maxZ, box.minX, box.maxX, Direction.UP, intersectingVector.y, intersectingVector.z, intersectingVector.x);
        }
        if (zDelta > 1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, zDelta, xDelta, yDelta, box.minZ, box.minX, box.maxX, box.minY, box.maxY, Direction.NORTH, intersectingVector.z, intersectingVector.x, intersectingVector.y);
        } else if (zDelta < -1.0E-7D) {
            approachDirection = traceCollisionSide(traceDistanceResult, approachDirection, zDelta, xDelta, yDelta, box.maxZ, box.minX, box.maxX, box.minY, box.maxY, Direction.SOUTH, intersectingVector.z, intersectingVector.x, intersectingVector.y);
        }
        return approachDirection;
    }

    @Nullable
    private static Direction traceCollisionSide(double[] traceDistanceResult, Direction approachDirection, double xDelta, double yDelta, double zDelta, double begin, double minX, double maxX, double minZ, double maxZ, Direction resultDirection, double startX, double startY, double startZ) {
        double d = (begin - startX) / xDelta;
        double e = startY + d * yDelta;
        double f = startZ + d * zDelta;
        if (0.0D < d && d < traceDistanceResult[0] && minX - 1.0E-7D < e && e < maxX + 1.0E-7D && minZ - 1.0E-7D < f && f < maxZ + 1.0E-7D) {
            traceDistanceResult[0] = d;
            return resultDirection;
        }
        return approachDirection;
    }

    public boolean contains(double x, double y, double z) {
        x -= center.x;
        y -= center.y;
        z -= center.z;
        double transX = getMatrix().transformX(x, y, z);
        double transY = getMatrix().transformY(x, y, z);
        double transZ = getMatrix().transformZ(x, y, z);
        return getExtents().contains(transX, transY, transZ);
    }

    public double getMax(Direction.Axis axis) {
        Matrix3d m = getMatrix();
        return switch (axis) {
            case X -> Math.max(m.m00, Math.max(m.m01, m.m02)) * halfExtents.x + center.x;
            case Y -> Math.max(m.m10, Math.max(m.m11, m.m12)) * halfExtents.y + center.y;
            case Z -> Math.max(m.m20, Math.max(m.m21, m.m22)) * halfExtents.z + center.z;
        };
    }

    public double getMin(Direction.Axis axis) {
        Matrix3d m = getMatrix();
        return switch (axis) {
            case X -> Math.min(m.m00, Math.min(m.m01, m.m02)) * halfExtents.x + center.x;
            case Y -> Math.min(m.m10, Math.min(m.m11, m.m12)) * halfExtents.y + center.y;
            case Z -> Math.min(m.m20, Math.min(m.m21, m.m22)) * halfExtents.z + center.z;
        };
    }

    public OrientedBox expand(double x, double y, double z) {
        if (x == 0 && y == 0 && z == 0) {
            return this;
        }
        return new OrientedBox(center, halfExtents.add(x / 2, y / 2, z / 2), rotation, matrix, inverse, basis);
    }
}
