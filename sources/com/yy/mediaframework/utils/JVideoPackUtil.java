package com.yy.mediaframework.utils;

/* JADX INFO: loaded from: classes9.dex */
public class JVideoPackUtil {
    static {
        nativeClassInit();
    }

    public JVideoPackUtil() {
    }

    public static native void nativeClassInit();

    public static native byte[] packHeader(byte[] r0, int r1, byte[] r2, int r3);

    public static native byte[] unpackFrame(byte[] r0, int r1);

    public static native byte[] unpackHeader(byte[] r0, int r1);
}
