package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class VideoProfile {
    public int fps;
    public int height;
    public boolean isFrontCamera;
    public int maxBitrate;
    public int minBitrate;
    public int width;

    public VideoProfile(int r1, int r2, int r3, int r4, int r5, boolean r6) {
        this.width = r1;
        this.height = r2;
        this.fps = r3;
        this.minBitrate = r4;
        this.maxBitrate = r5;
        this.isFrontCamera = r6;
    }

    @NonNull
    public String toString() {
        return "VideoProfile{width=" + this.width + ", height=" + this.height + ", fps=" + this.fps + ", minBitrate=" + this.minBitrate + ", maxBitrate=" + this.maxBitrate + ", isFrontCamera=" + this.isFrontCamera + '}';
    }
}
