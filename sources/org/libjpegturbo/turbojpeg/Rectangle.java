package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public class Rectangle {
    public int height;
    public int width;
    public int x;
    public int y;

    public Rectangle() {
    }

    public Rectangle(int r1, int r2, int r3, int r4) {
        this.x = r1;
        this.y = r2;
        this.width = r3;
        this.height = r4;
    }

    public Rectangle(Rectangle r4) {
        this(r4.x, r4.y, r4.width, r4.height);
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setHeight(int r1) {
        this.height = r1;
    }

    public void setWidth(int r1) {
        this.width = r1;
    }

    public void setX(int r1) {
        this.x = r1;
    }

    public void setY(int r1) {
        this.y = r1;
    }
}
