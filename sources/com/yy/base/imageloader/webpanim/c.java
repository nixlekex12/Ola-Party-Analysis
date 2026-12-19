package com.yy.base.imageloader.webpanim;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;

    public c(int r1, WebPFrame r2) {
        this.a = r1;
        this.b = r2.getXOffset();
        this.c = r2.getYOffset();
        this.d = r2.getWidth();
        this.e = r2.getHeight();
        this.f = r2.getDurationMs();
        this.g = r2.isBlendWithPreviousFrame();
        this.h = r2.shouldDisposeToBackgroundColor();
    }

    public static c a(WebPFrame r1, int r2) {
        return new c(r2, r1);
    }

    public String toString() {
        return "frameNumber=" + this.a + ", xOffset=" + this.b + ", yOffset=" + this.c + ", width=" + this.d + ", height=" + this.e + ", duration=" + this.f + ", blendPreviousFrame=" + this.g + ", disposeBackgroundColor=" + this.h;
    }
}
