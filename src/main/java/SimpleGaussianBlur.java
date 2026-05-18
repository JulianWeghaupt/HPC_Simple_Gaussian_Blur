/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * JOCL - Java bindings for OpenCL
 * 
 * Copyright 2009 Marco Hutter - http://www.jocl.org/
 */

//package org.jocl.samples;

import static org.jocl.CL.*;
import org.jocl.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;

public class SimpleGaussianBlur
{  

    final double[][] kernelFilterValues= {
            {0.075114, 0.123841, 0.075114},
            {0.123841, 0.204180, 0.123841},
            {0.075114, 0.123841, 0.075114}
    };

    private static BufferedImage getImage(String uri) throws IOException {
        return ImageIO.read(new File(uri));
    }
    
    public static void main(String args[])
    {
        BufferedImage img;
        try {
            img= getImage("src/main/resources/test.png");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        BufferedImage result= applyGaussianBlur(img);

        try {
            writeImageToUri(result, "target/output.png");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static BufferedImage applyGaussianBlur(BufferedImage img) {

        BufferedImage resultImage= new BufferedImage(img.getWidth(), img.getHeight(), BufferedImage.TYPE_3BYTE_BGR);

        resultImage.setData(img.getRaster());
         // do funny gaussian blur thingy

        return resultImage;
    }

    private static void writeImageToUri(BufferedImage result, String uri) throws IOException {

        ImageIO.write(result, "PNG", new File(uri));
    }
}

