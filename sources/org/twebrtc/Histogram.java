package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class Histogram {
    public final long handle;

    public Histogram(long r1) {
        this.handle = r1;
    }

    public static Histogram createCounts(String r1, int r2, int r3, int r4) {
        return new Histogram(nativeCreateCounts(r1, r2, r3, r4));
    }

    public static Histogram createEnumeration(String r1, int r2) {
        return new Histogram(nativeCreateEnumeration(r1, r2));
    }

    public static native void nativeAddSample(long r0, int r2);

    public static native long nativeCreateCounts(String r0, int r1, int r2, int r3);

    public static native long nativeCreateEnumeration(String r0, int r1);

    public void addSample(int r3) {
        nativeAddSample(this.handle, r3);
    }
}
