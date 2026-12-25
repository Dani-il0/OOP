package com.cgvsu.normals;

import com.cgvsu.math.Vector3f;
import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.List;

class NormalCalculatorTest {

    private static final String VERTICES = """
            v 0 0 0
            v 1 0 0
            v 0 1 0
            """;

    @Test
    void testNormal() {
        Model model = ObjReader.read(
                VERTICES + "f 1 2 3\n");

        NormalCalculator.calculate(model);

        Assertions.assertEquals(1, model.normals.size());

        Vector3f normal = model.normals.get(0);

        Assertions.assertEquals(0, normal.x, 0.0001);
        Assertions.assertEquals(0, normal.y, 0.0001);
        Assertions.assertEquals(1, normal.z, 0.0001);
    }

    @Test
    void testReverseNormal() {
        Model model = ObjReader.read(
                VERTICES + "f 1 3 2\n");

        NormalCalculator.calculate(model);

        Assertions.assertEquals(
                -1, model.normals.get(0).z, 0.0001);
    }

    @Test
    void testNormalIndices() {
        Model model = ObjReader.read(
                VERTICES + "f 1 2 3\n");

        NormalCalculator.calculate(model);

        Assertions.assertEquals(
                List.of(0, 0, 0),
                model.polygons.get(0).getNormalIndices());
    }

    @Test
    void testRecalculation() {
        Model model = ObjReader.read(
                VERTICES + "f 1 2 3\n");

        NormalCalculator.calculate(model);
        NormalCalculator.calculate(model);

        Assertions.assertEquals(1, model.normals.size());
    }

    @Test
    void testDegeneratePolygon() {
        Model model = ObjReader.read("""
                v 0 0 0
                v 1 0 0
                v 2 0 0
                f 1 2 3
                """);

        NormalCalculator.calculate(model);

        Assertions.assertTrue(model.normals.isEmpty());
    }
}