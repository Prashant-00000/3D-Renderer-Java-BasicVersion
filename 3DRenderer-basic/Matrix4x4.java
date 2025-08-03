public class Matrix4x4 {
    public float[][] m = new float[4][4];

    public static Vector3D multiplyVector(Matrix4x4 mat, Vector3D i) {
        Vector3D o = new Vector3D(0, 0, 0);
        o.x = i.x * mat.m[0][0] + i.y * mat.m[1][0] + i.z * mat.m[2][0] + mat.m[3][0];
        o.y = i.x * mat.m[0][1] + i.y * mat.m[1][1] + i.z * mat.m[2][1] + mat.m[3][1];
        o.z = i.x * mat.m[0][2] + i.y * mat.m[1][2] + i.z * mat.m[2][2] + mat.m[3][2];
        float w = i.x * mat.m[0][3] + i.y * mat.m[1][3] + i.z * mat.m[2][3] + mat.m[3][3];

        if (w != 0.0f) {
            o.x /= w; o.y /= w; o.z /= w;
        }
        return o;
    }

    public static Matrix4x4 makeRotationZ(float angleRad) {
        Matrix4x4 mat = new Matrix4x4();
        mat.m[0][0] = (float)Math.cos(angleRad);
        mat.m[0][1] = (float)Math.sin(angleRad);
        mat.m[1][0] = (float)-Math.sin(angleRad);
        mat.m[1][1] = (float)Math.cos(angleRad);
        mat.m[2][2] = 1;
        mat.m[3][3] = 1;
        return mat;
    }

    public static Matrix4x4 makeRotationX(float angleRad) {
        Matrix4x4 mat = new Matrix4x4();
        mat.m[0][0] = 1;
        mat.m[1][1] = (float)Math.cos(angleRad);
        mat.m[1][2] = (float)Math.sin(angleRad);
        mat.m[2][1] = (float)-Math.sin(angleRad);
        mat.m[2][2] = (float)Math.cos(angleRad);
        mat.m[3][3] = 1;
        return mat;
    }
} 