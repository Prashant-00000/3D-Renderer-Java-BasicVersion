public class Camera {
    public Vector3D position;
    public Vector3D lookAt;
    public Vector3D up;
    public float fov;
    public float near;
    public float far;

    public Camera() {
        this.position = new Vector3D(0, 0, -5);
        this.lookAt = new Vector3D(0, 0, 0);
        this.up = new Vector3D(0, 1, 0);
        this.fov = 90.0f;
        this.near = 0.1f;
        this.far = 1000.0f;
    }

    public Camera(Vector3D position, Vector3D lookAt, Vector3D up) {
        this.position = position;
        this.lookAt = lookAt;
        this.up = up;
        this.fov = 90.0f;
        this.near = 0.1f;
        this.far = 1000.0f;
    }

    public void setPosition(Vector3D position) {
        this.position = position;
    }

    public void setLookAt(Vector3D lookAt) {
        this.lookAt = lookAt;
    }
} 