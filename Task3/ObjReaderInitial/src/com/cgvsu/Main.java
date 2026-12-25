package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;
import com.cgvsu.normals.NormalCalculator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws IOException {

        Path fileName = Path.of(args.length > 0 ? args[0] : "input.obj");
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model ...");
        Model model = ObjReader.read(fileContent);
        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Polygons: " + model.polygons.size());
        System.out.println("Normals before: " + model.normals.size());

        NormalCalculator.calculate(model);

        System.out.println("Normals after: " + model.normals.size());

        Path output = Path.of("result_normals.obj");
        ObjWriter.writeToFile(model, output);

        System.out.println("Model saved successfully!");

        Model savedModel = ObjReader.read(
                Files.readString(output));

        System.out.println("Round-trip successful: "
                + ObjWriter.write(model)
                .equals(ObjWriter.write(savedModel)));
    }
}
