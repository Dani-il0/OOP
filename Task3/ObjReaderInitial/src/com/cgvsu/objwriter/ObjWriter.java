package com.cgvsu.objwriter;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ObjWriter {

    public static String write(Model model) {
        StringBuilder result = new StringBuilder();

        for (var v : model.vertices) {
            result.append("v ")
                    .append(v.x).append(" ")
                    .append(v.y).append(" ")
                    .append(v.z).append("\n");
        }

        for (var vt : model.textureVertices) {
            result.append("vt ")
                    .append(vt.x).append(" ")
                    .append(vt.y).append("\n");
        }

        for (var n : model.normals) {
            result.append("vn ")
                    .append(n.x).append(" ")
                    .append(n.y).append(" ")
                    .append(n.z).append("\n");
        }

        for (Polygon polygon : model.polygons) {
            var vertices = polygon.getVertexIndices();
            var textures = polygon.getTextureVertexIndices();
            var normals = polygon.getNormalIndices();
            if (vertices.size() < 3) {
                throw new IllegalArgumentException(
                        "Polygon must have at least 3 vertices");
            }

            if (!textures.isEmpty() && textures.size() != vertices.size()) {
                throw new IllegalArgumentException(
                        "Invalid texture indices");
            }

            if (!normals.isEmpty() && normals.size() != vertices.size()) {
                throw new IllegalArgumentException(
                        "Invalid normal indices");
            }

            for (int index : vertices) {
                if (index < 0 || index >= model.vertices.size()) {
                    throw new IllegalArgumentException("Invalid vertex index");
                }
            }

            for (int index : textures) {
                if (index < 0 || index >= model.textureVertices.size()) {
                    throw new IllegalArgumentException("Invalid texture index");
                }
            }

            for (int index : normals) {
                if (index < 0 || index >= model.normals.size()) {
                    throw new IllegalArgumentException("Invalid normal index");
                }
            }

            result.append("f");

            for (int i = 0; i < vertices.size(); i++) {
                result.append(" ").append(vertices.get(i) + 1);

                if (!textures.isEmpty() || !normals.isEmpty()) {
                    result.append("/");

                    if (!textures.isEmpty()) {
                        result.append(textures.get(i) + 1);
                    }

                    if (!normals.isEmpty()) {
                        result.append("/")
                                .append(normals.get(i) + 1);
                    }
                }
            }

            result.append("\n");
        }

        return result.toString();
    }

    public static void writeToFile(Model model, Path path)
            throws IOException {
        Files.writeString(path, write(model));
    }
}