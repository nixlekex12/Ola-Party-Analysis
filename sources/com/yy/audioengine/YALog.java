package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class YALog {
    public YALog() {
    }

    public static void debug(String r0) {
        nativeDebug(r0);
    }

    public static void error(String r0) {
        nativeError(r0);
    }

    public static void info(String r0) {
        nativeInfo(r0);
    }

    private static native void nativeDebug(String r0);

    private static native void nativeError(String r0);

    private static native void nativeInfo(String r0);
}
