package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioFileReader {
    private long mCtx;

    public AudioFileReader() {
    }

    private native void nativeClose(long r1);

    private native long nativeOpen(String r1, String r2);

    private native byte[] nativeRead(long r1, long r3);

    private native int nativeSeek(long r1, long r3, int r5);

    public void close() {
        nativeClose(this.mCtx);
    }

    public boolean open(String r4, String r5) {
        long r6 = nativeOpen(r4, r5);
        this.mCtx = r6;
        if (r6 == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public byte[] read(long r3) {
        return nativeRead(this.mCtx, r3);
    }

    public int seek(long r7, int r9) {
        return nativeSeek(this.mCtx, r7, r9);
    }
}
