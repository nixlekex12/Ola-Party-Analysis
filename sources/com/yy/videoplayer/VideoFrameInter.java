package com.yy.videoplayer;

import com.yy.videoplayer.render.YMFImageBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class VideoFrameInter {
    static {
    }

    public native int deinitNative(long r1);

    public native int initNative(String r1, String r2, int r3, int r4);

    public native int predictStream(long r1, YMFImageBuffer r3, YMFImageBuffer r4, int r5, int r6);

    public native int resetNative(long r1);
}
