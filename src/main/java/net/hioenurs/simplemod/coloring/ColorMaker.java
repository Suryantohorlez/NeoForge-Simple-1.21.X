package net.hioenurs.simplemod.coloring;

import java.awt.*;

public class ColorMaker {
    String bigName;
    String smallName;
    String normalName;
    int red;
    int green;
    int blue;
    Color color;

    ColorMaker(String name,  int red, int green, int blue) {
        this.bigName = name.toUpperCase();
        this.smallName = name.toLowerCase();
        this.normalName = name;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.color = new Color(red, green, blue);
    }

    public void setBigName(String bigName) {
        this.bigName = bigName;
    }

    public void setSmallName(String smallName) {
        this.smallName = smallName;
    }

    public void setNormalName(String normalName) {
        this.normalName = normalName;
    }

    public Color getColor() {
        return color;
    }

    public int getRed() {
        return red;
    }

    public int getGreen() {
        return green;
    }

    public int getBlue() {
        return blue;
    }
}
