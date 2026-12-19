package com.tradplus.ads.base.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class TPVideoProgressUpdate {
    public static final TPVideoProgressUpdate VIDEO_TIME_NOT_READY = null;
    private final long currentTimeMs;
    private final long durationMs;

    static {
        VIDEO_TIME_NOT_READY = new TPVideoProgressUpdate(-1, -1);
    }

    public TPVideoProgressUpdate(long r1, long r3) {
        this.currentTimeMs = r1;
        this.durationMs = r3;
    }

    private float getCurrentTimeSecondsFloat() {
        return this.currentTimeMs / 1000.0f;
    }

    private float getDurationSecondsFloat() {
        return this.durationMs / 1000.0f;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L9;
        return false;
    L9:
        if (getClass() == r8.getClass()) goto L11;
        return false;
    L11:
        TPVideoProgressUpdate r9 = (TPVideoProgressUpdate) r8;
        if (this.currentTimeMs == r9.currentTimeMs) goto L15;
        return false;
    L15:
        if (this.durationMs == r9.durationMs) goto L19;
        return false;
    L19:
        return true;
    }

    @Deprecated
    public float getCurrentTime() {
        return getCurrentTimeSecondsFloat();
    }

    public long getCurrentTimeMs() {
        return this.currentTimeMs;
    }

    @Deprecated
    public float getDuration() {
        return getDurationSecondsFloat();
    }

    public long getDurationMs() {
        return this.durationMs;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.currentTimeMs), Long.valueOf(this.durationMs)});
    }
}
