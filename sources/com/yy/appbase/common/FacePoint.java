package com.yy.appbase.common;

import android.graphics.Point;

/* JADX INFO: loaded from: classes5.dex */
public class FacePoint extends Point {
    private int height;
    private int type;
    private int width;

    public FacePoint() {
        this.type = 1;
    }

    public int getHeight() {
        return this.height;
    }

    public int getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public void setHeight(int r1) {
        this.height = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setWidth(int r1) {
        this.width = r1;
    }
}
