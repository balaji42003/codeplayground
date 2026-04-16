package com.balu.playground.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@CrossOrigin(origins = "*")
@RestController
public class usercontroller {
  @PostMapping("/save")
public String run(@RequestParam("code") String code) {

    try {

        // 1. get class name
        Pattern p = Pattern.compile("public\\s+class\\s+(\\w+)");
        Matcher m = p.matcher(code);

        if (!m.find()) {
            return "No class found";
        }

        String className = m.group(1);

        // 2. add user id
        String newClassName = className + "123"; // static for now

        // 3. replace class name in code
        code = code.replaceFirst(
                "public\\s+class\\s+" + className,
                "class " + newClassName
        );

        // 4. create file
        String fileName = newClassName + ".java";

        BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
        writer.write(code);
        writer.close();

        // 5. compile
        Process compile = Runtime.getRuntime().exec("javac " + fileName);
        compile.waitFor();

        // 6. run
        Process run = Runtime.getRuntime().exec("java " + newClassName);

        BufferedReader output = new BufferedReader(
                new InputStreamReader(run.getInputStream()));

        StringBuilder result = new StringBuilder();
        String line;

        while ((line = output.readLine()) != null) {
            result.append(line).append("\n");
        }

        return result.toString();

    } catch (Exception e) {
        return "Error";
    }
}

}
