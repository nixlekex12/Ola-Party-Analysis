package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class CallSessionFileRotatingLogSink {
    public long nativeSink;

    public CallSessionFileRotatingLogSink(String r1, int r2, Logging.Severity r3) {
        if (r1 == null) goto L7;
        this.nativeSink = nativeAddSink(r1, r2, r3.ordinal());
        return;
    L7:
        throw new IllegalArgumentException("dirPath may not be null.");
    }

    public static byte[] getLogData(String r1) {
        if (r1 == null) goto L6;
        return nativeGetLogData(r1);
    L6:
        throw new IllegalArgumentException("dirPath may not be null.");
    }

    public static native long nativeAddSink(String r0, int r1, int r2);

    public static native void nativeDeleteSink(long r0);

    public static native byte[] nativeGetLogData(String r0);

    public void dispose() {
        long r0 = this.nativeSink;
        if (r0 == 0) goto L6;
        nativeDeleteSink(r0);
        this.nativeSink = 0;
        return;
    }
}
