package net.kham.adapter;

import computer.Hdmi;
import computer.TV;
import computer.Vga;

/**
 * @author kham
 **/
public class HdmiVgaAdapterH extends TV implements Vga {
    @Override
    public void print(String message) {
        System.out.println("*********Adapter********");
        super.view(message.getBytes());
    }
}

