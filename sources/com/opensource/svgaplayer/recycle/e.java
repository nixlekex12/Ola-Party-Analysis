package com.opensource.svgaplayer.recycle;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements a<byte[]> {
    public e() {
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public /* bridge */ /* synthetic */ int a(byte[] r1) {
        return c(r1);
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public int b() {
        return 1;
    }

    public int c(byte[] r1) {
        return r1.length;
    }

    public byte[] d(int r1) {
        return new byte[r1];
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public String getTag() {
        return "ByteArrayPool";
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public /* bridge */ /* synthetic */ byte[] newArray(int r1) {
        return d(r1);
    }
}
