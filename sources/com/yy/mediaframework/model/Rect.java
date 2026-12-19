package com.yy.mediaframework.model;

import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class Rect {
    public float bottom;
    public float left;
    public float right;
    public float top;

    public Rect(float r1, float r2, float r3, float r4) {
        this.left = r1;
        this.top = r2;
        this.right = r3;
        this.bottom = r4;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "Rect::left: %f, right %f, top %f, bottom %f", new Object[]{Float.valueOf(this.left), Float.valueOf(this.top), Float.valueOf(this.right), Float.valueOf(this.bottom)});
    }

    public void update(float r1, float r2, float r3, float r4) {
        this.left = r1;
        this.top = r2;
        this.right = r3;
        this.bottom = r4;
    }

    public boolean valueEquals(Rect r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this.left == r4.left) goto L8;
    L15:
        return false;
    L8:
        if (this.bottom != r4.bottom) goto L15;
        if (this.right != r4.right) goto L15;
        if (this.top != r4.top) goto L15;
        return true;
    }
}
