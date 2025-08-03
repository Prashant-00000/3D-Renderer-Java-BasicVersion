public class Triangle {
    public Vector3D[] points = new Vector3D[3];

    public Triangle(Vector3D v1, Vector3D v2, Vector3D v3) {
        points[0] = v1;
        points[1] = v2;
        points[2] = v3;
    }
} 