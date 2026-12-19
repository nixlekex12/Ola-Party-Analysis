package com.thunder.livesdk.video;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class VideoFrame {
    byte[] data;
    int height;
    int imageFormat;
    int rotation;
    byte[] seiData;
    int width;

    public VideoFrame(int r1, int r2, byte[] r3, int r4, byte[] r5, int r6) {
        this.width = r1;
        this.height = r2;
        this.data = r3;
        this.imageFormat = r4;
        this.seiData = r5;
        this.rotation = r6;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getHeight() {
        return this.height;
    }

    public int getImageFormat() {
        return this.imageFormat;
    }

    public int getRotation() {
        return this.rotation;
    }

    public int getWidth() {
        return this.width;
    }

    public void setData(byte[] r1) {
        this.data = r1;
    }

    public void setSeiData(byte[] r1) {
        this.seiData = r1;
    }

    public String toString() {
        return "VideoFrame{width=" + this.width + ", height=" + this.height + ", data=" + Arrays.toString(this.data) + ", imageFormat=" + this.imageFormat + ", seiData=" + Arrays.toString(this.seiData) + ", rotation=" + this.rotation + '}';
    }
}
