import java.awt.*;
import javax.swing.*;

public class Renderer extends JPanel {
    private Mesh mesh;
    private float theta = 0;

    public Renderer() {
        mesh = new Mesh();
        new Timer(16, e -> repaint()).start();  // 60 FPS
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        setBackground(Color.BLACK);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.WHITE);

        int width = getWidth();
        int height = getHeight();

        Matrix4x4 rotZ = Matrix4x4.makeRotationZ(theta);
        Matrix4x4 rotX = Matrix4x4.makeRotationX(theta * 0.5f);

        for (Triangle tri : mesh.triangles) {
            Vector3D[] proj = new Vector3D[3];

            for (int i = 0; i < 3; i++) {
                Vector3D rotatedZ = Matrix4x4.multiplyVector(rotZ, tri.points[i]);
                Vector3D rotatedZX = Matrix4x4.multiplyVector(rotX, rotatedZ);
                rotatedZX.z += 3;

                float f = 1.0f / rotatedZX.z;
                int x = (int) ((rotatedZX.x * f + 1) * 0.5f * width);
                int y = (int) ((rotatedZX.y * f + 1) * 0.5f * height);
                proj[i] = new Vector3D(x, y, 0);
            }

            g2d.drawLine((int)proj[0].x, (int)proj[0].y, (int)proj[1].x, (int)proj[1].y);
            g2d.drawLine((int)proj[1].x, (int)proj[1].y, (int)proj[2].x, (int)proj[2].y);
            g2d.drawLine((int)proj[2].x, (int)proj[2].y, (int)proj[0].x, (int)proj[0].y);
        }

        theta += 0.02f;
    }
} 