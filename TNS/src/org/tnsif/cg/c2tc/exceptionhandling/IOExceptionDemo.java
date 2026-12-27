package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionDemo {
    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new FileReader(
                "C:\\Users\\bhara\\Desktop\\Tech notes\\Java_OOPS_Vscode\\TNS\\ThreadText.txt"))) {

            String data;
            while ((data = br.readLine()) != null) {
                System.out.println(data);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}