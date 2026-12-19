package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class TimestampAligner {
    public volatile long nativeTimestampAligner;

    public TimestampAligner() {
        this.nativeTimestampAligner = nativeCreateTimestampAligner();
    }

    private void checkNativeAlignerExists() {
        if (this.nativeTimestampAligner == 0) goto L6;
        return;
    L6:
        throw new IllegalStateException("TimestampAligner has been disposed.");
    }

    public static long getRtcTimeNanos() {
        return nativeRtcTimeNanos();
    }

    public static native long nativeCreateTimestampAligner();

    public static native void nativeReleaseTimestampAligner(long r0);

    public static native long nativeRtcTimeNanos();

    public static native long nativeTranslateTimestamp(long r0, long r2);

    public void dispose() {
        checkNativeAlignerExists();
        nativeReleaseTimestampAligner(this.nativeTimestampAligner);
        this.nativeTimestampAligner = 0;
    }

    public long translateTimestamp(long r3) {
        checkNativeAlignerExists();
        return nativeTranslateTimestamp(this.nativeTimestampAligner, r3);
    }
}
