package com.cgvsu.objwriter;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

    class ObjWriterTest {

        private static final String VERTICES = """
            v 0.0 0.0 0.0
            v 1.0 0.0 0.0
            v 0.0 1.0 0.0
            """;

        private static final String TEXTURES = """
            vt 0.0 0.0
            vt 1.0 0.0
            vt 0.0 1.0
            """;

        private static final String NORMALS = """
            vn 0.0 0.0 1.0
            """;

        @Test
        void testVertices() {
            Model model = ObjReader.read(VERTICES);

            Assertions.assertEquals(
                    VERTICES, ObjWriter.write(model));
        }

        @Test
        void testFace() {
            String content = VERTICES + "f 1 2 3\n";
            Model model = ObjReader.read(content);

            Assertions.assertEquals(
                    content, ObjWriter.write(model));
        }

        @Test
        void testFaceWithTextures() {
            String content = VERTICES + TEXTURES
                    + "f 1/1 2/2 3/3\n";

            Model model = ObjReader.read(content);

            Assertions.assertEquals(
                    content, ObjWriter.write(model));
        }

        @Test
        void testFaceWithNormals() {
            String content = VERTICES + NORMALS
                    + "f 1//1 2//1 3//1\n";

            Model model = ObjReader.read(content);

            Assertions.assertEquals(
                    content, ObjWriter.write(model));
        }

        @Test
        void testFullFace() {
            String content = VERTICES + TEXTURES + NORMALS
                    + "f 1/1/1 2/2/1 3/3/1\n";

            Model model = ObjReader.read(content);

            Assertions.assertEquals(
                    content, ObjWriter.write(model));
        }

        @Test
        void testInvalidVertexIndex() {
            Model model = ObjReader.read(
                    VERTICES + "f 1 2 3\n");

            model.polygons.get(0)
                    .getVertexIndices().set(0, 100);

            Assertions.assertThrows(
                    IllegalArgumentException.class,
                    () -> ObjWriter.write(model));
        }

        @Test
        void testEmptyModel() {
            Model model = new Model();

            Assertions.assertEquals("", ObjWriter.write(model));
        }

        @Test
        void testWriteToFile() throws IOException {
            String content = VERTICES + "f 1 2 3\n";
            Model model = ObjReader.read(content);

            Path path = Files.createTempFile("model", ".obj");

            try {
                ObjWriter.writeToFile(model, path);

                Assertions.assertEquals(
                        content, Files.readString(path));
            } finally {
                Files.deleteIfExists(path);
            }
        }
    }

