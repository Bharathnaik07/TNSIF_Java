
package org.tnsif.cg.c2tc.userdefnedinput;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderDemo {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new FileReader("C:\\Users\\bhara\\Desktop\\Tech notes\\Java_OOPS_Vscode\\Class_object\\demo.txt")
        );

        String data;

        while ((data = br.readLine()) != null) {
            System.out.println(data);
        }

        br.close();
    }
}
