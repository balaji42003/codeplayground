package com.balu.playground.controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;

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
    public String postMethodName(@RequestParam("code") String code) {
        //TODO: process POST request
        File file ;
        try{
            file = new File("test.java");
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
              } else {
                System.out.println("File already exists.");
              }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("test.java"));
            writer.write(code);
            System.out.println("Code written to file: " + code);
            writer.close();

        // 2️⃣ Compile
        Process compile = Runtime.getRuntime().exec("javac test.java");
        compile.waitFor();

        // 3️⃣ Run
        Process run = Runtime.getRuntime().exec("java test");

        BufferedReader output = new BufferedReader(
                new InputStreamReader(run.getInputStream()));

        StringBuilder result = new StringBuilder();
        String line;

        while ((line = output.readLine()) != null) {
            result.append(line).append("\n");
        }

        return result.toString();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return "Error occurred while processing the code.";
    }

}
