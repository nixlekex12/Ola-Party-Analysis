package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioUtils {
    public AudioUtils() {
    }

    public static byte[] adtsHeader(int r0, int r1, int r2) {
        return nativeAdtsHeader(r0, r1, r2);
    }

    public static long getAudioFileTime(String r2) {
        return nativeGetAudioFileTime(r2);
    }

    public static String getDeviceInfo() {
        return nativeGetDeviceInfo();
    }

    public static long getTickCount() {
        return nativeGetTickCount();
    }

    private static native byte[] nativeAdtsHeader(int r0, int r1, int r2);

    private static native long nativeGetAudioFileTime(String r0);

    private static native String nativeGetDeviceInfo();

    private static native long nativeGetTickCount();

    private static native void nativeRunTestCase();

    private static native boolean nativeTransAudioFileToWav(String r0, String r1, long r2);

    private static native byte[] nativeTransPCM2AAC(byte[] r0, int r1, int r2);

    private static native byte[] nativeTransYYStreamToAAc(byte[] r0);

    private static native short[] nativeWavShowInfo(String r0, int r1, int r2);

    public static void runTestCase() {
        nativeRunTestCase();
    }

    public static boolean transAudioFileToWav(String r0, String r1, long r2) {
        return nativeTransAudioFileToWav(r0, r1, r2);
    }

    public static byte[] transPCM2AAC(byte[] r0, int r1, int r2) {
        return nativeTransPCM2AAC(r0, r1, r2);
    }

    public static byte[] transYYStreamToAAc(byte[] r0) {
        return nativeTransYYStreamToAAc(r0);
    }

    public static short[] wavShowInfo(String r0, int r1, int r2) {
        return nativeWavShowInfo(r0, r1, r2);
    }
}
