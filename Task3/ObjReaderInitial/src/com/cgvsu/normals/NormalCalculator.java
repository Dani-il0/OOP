package com.cgvsu.normals;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.util.ArrayList;

public class NormalCalculator {

    public static void calculate(Model model) {

        model.normals.clear();

        for (Polygon polygon : model.polygons) {
            var indices = polygon.getVertexIndices();

            Vector3f a = model.vertices.get(indices.get(0));
            Vector3f b = model.vertices.get(indices.get(1));
            Vector3f c = model.vertices.get(indices.get(2));

            float ux = b.x - a.x;
            float uy = b.y - a.y;
            float uz = b.z - a.z;

            float vx = c.x - a.x;
            float vy = c.y - a.y;
            float vz = c.z - a.z;

            float nx = uy * vz - uz * vy;
            float ny = uz * vx - ux * vz;
            float nz = ux * vy - uy * vx;

            float length = (float) Math.sqrt(
                    nx * nx + ny * ny + nz * nz);

            if (length == 0) {
                polygon.setNormalIndices(new ArrayList<>());
                continue;
            }

            nx /= length;
            ny /= length;
            nz /= length;

            int normalIndex = model.normals.size();

            model.normals.add(new Vector3f(nx, ny, nz));

            ArrayList<Integer> normalIndices = new ArrayList<>();

            for (int i = 0; i < indices.size(); i++) {
                normalIndices.add(normalIndex);
            }

            polygon.setNormalIndices(normalIndices);
        }
    }
}