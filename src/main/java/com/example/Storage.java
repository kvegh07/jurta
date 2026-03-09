package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    //hibakezelés try catchel
    public static List<Employee> readFile() {
        try {
           return tryReadFile();
        } catch (FileNotFoundException e) {
            //System.err.println("Hiba! A fájl nem található!");
            System.err.println(e.getMessage());
            return null;
        }
    }
    public static List<Employee> tryReadFile() throws FileNotFoundException {
        List<Employee> empList = new ArrayList<>();

        File file = new File("jurtabt.txt");
        Scanner sc = new Scanner(file);
        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] lineArray = line.split("#");



            System.out.println(lineArray[0]);
        }



        sc.close();
        return empList;
    }
}
