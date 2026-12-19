package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.ImageHeaderParser;

/* JADX INFO: loaded from: classes.dex */
public class s {
    public double a;
    public double b;
    public ImageHeaderParser.ImageType c;
    public boolean d;

    public s() {
    }

    public s(double r1, double r3, ImageHeaderParser.ImageType r5) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
    }

    public String toString() {
        return "PerformanceData{decodeTime=" + this.a + ", fetchTime=" + this.b + ", mImageType=" + this.c + '}';
    }
}
