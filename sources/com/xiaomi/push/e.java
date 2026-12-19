package com.xiaomi.push;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public e() {
    }

    public abstract int a();

    public abstract e a(b r1);

    public e a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    public e a(byte[] r1, int r2, int r3) {
        b r4 = b.a(r1, r2, r3);     // Catch: IOException -> L4 d -> L6
        a(r4);     // Catch: IOException -> L4 d -> L6
        r4.m353a(0);     // Catch: IOException -> L4 d -> L6
        return this;
    L6:
        e = move-exception;
        throw e;
    L5:
        throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
    }

    public abstract void a(c r1);

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m548a(byte[] r1, int r2, int r3) {
        c r4 = c.a(r1, r2, r3);     // Catch: IOException -> L4
        a(r4);     // Catch: IOException -> L4
        r4.b();     // Catch: IOException -> L4
        return;
    L5:
        throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
    }

    protected boolean a(b r1, int r2) {
        return r1.m355a(r2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m549a() {
        int r0 = b();
        byte[] r1 = new byte[r0];
        m548a(r1, 0, r0);
        return r1;
    }

    public abstract int b();
}
