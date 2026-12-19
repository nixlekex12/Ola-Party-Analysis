package com.yy.android.medialibrary.audiodsp;

/* JADX INFO: loaded from: classes5.dex */
public class AudioPlaybackRateProcessor {
    public AudioPlaybackRateProcessor() {
    }

    private native void clear(long r1);

    private native long create(int r1, int r2, boolean r3);

    private native void destroy(long r1);

    private native void flush(long r1);

    private native int numOfBytesAvailable(long r1);

    private native int numOfBytesUnprocess(long r1);

    private native int numOfMSAvailable(long r1);

    private native int numOfMSUnprocess(long r1);

    private native int pull(long r1, byte[] r3, int r4, int r5);

    private native void push(long r1, byte[] r3, int r4);

    private native void setRate(long r1, float r3);
}
