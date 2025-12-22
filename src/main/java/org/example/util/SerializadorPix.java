package org.example.util;

import org.example.model.Pix;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.time.Instant;

public class SerializadorPix {
    static void main() throws IOException {
        Pix pix = new Pix(1L, "teste@gmail.com", BigDecimal.valueOf(10.99), Instant.now(), "Pix do pão");

       try(FileOutputStream fileOutputStream = new FileOutputStream("pix.ser");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream))
       {
           objectOutputStream.writeObject(pix);
       }
    }
}
