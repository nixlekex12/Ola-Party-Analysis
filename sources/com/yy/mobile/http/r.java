package com.yy.mobile.http;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class r {
    private long a;
    private long b;

    @Nullable
    private byte[] c;

    public r(long r1, long r3) {
        this.a = r1;
        this.b = r3;
    }

    @Nullable
    public byte[] a() {
        return this.c;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.b;
    }

    public void d(@Nullable byte[] r1) {
        this.c = r1;
    }

    public String toString() {
        return "ProgressInfo{progress=" + this.a + ", total=" + this.b + '}';
    }
}
