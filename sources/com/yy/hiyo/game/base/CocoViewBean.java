package com.yy.hiyo.game.base;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class CocoViewBean {
    int height;
    int[] location;
    int width;

    public CocoViewBean() {
        this.location = new int[2];
    }

    public int getHeight() {
        return this.height;
    }

    public int[] getLocation() {
        return this.location;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int r1) {
        this.height = r1;
    }

    public void setLocation(int[] r1) {
        if (r1 == null) goto L5;
        this.location = r1;
        return;
    }

    public void setWidth(int r1) {
        this.width = r1;
    }

    public String toString() {
        return "CocoViewBean{location=" + Arrays.toString(this.location) + ", width=" + this.width + ", height=" + this.height + '}';
    }
}
