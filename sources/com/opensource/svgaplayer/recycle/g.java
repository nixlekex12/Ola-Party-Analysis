package com.opensource.svgaplayer.recycle;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements a<int[]> {
    public g() {
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public /* bridge */ /* synthetic */ int a(int[] r1) {
        return c(r1);
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public int b() {
        return 4;
    }

    public int c(int[] r1) {
        return r1.length;
    }

    public int[] d(int r1) {
        return new int[r1];
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public String getTag() {
        return "IntegerArrayPool";
    }

    @Override // com.opensource.svgaplayer.recycle.a
    public /* bridge */ /* synthetic */ int[] newArray(int r1) {
        return d(r1);
    }
}
