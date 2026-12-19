package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioFileWriter {
    private long mCtx;

    public AudioFileWriter() {
    }

    private native void nativeClose(long r1);

    private native long nativeOpen(String r1, String r2);

    private native long nativeWrite(long r1, byte[] r3);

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

    public long write(byte[] r3) {
        return nativeWrite(this.mCtx, r3);
    }
}
