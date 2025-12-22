package org.example.util;

import org.example.model.Pix;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DesserializadorPix {
    static void main() throws IOException, ClassNotFoundException {


        try( FileInputStream fileInputStream = new FileInputStream("pix.ser");
             ObjectInputStream in = new ObjectInputStream(fileInputStream);){

            Pix pix = (Pix) in.readObject();
            System.out.println(pix);
            System.out.println(pix.getChaveDestino());

        }

    }
}
