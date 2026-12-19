package com.hiido.snappy;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static SnappyNative a;

    static {
        a = b.b();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new ExceptionInInitializerError(e);
    }

    public static byte[] a(byte[] r1) throws IOException {
        return c(r1, r1.length);
    }

    public static int b(int r1) {
        return a.maxCompressedLength(r1);
    }

    public static byte[] c(Object r7, int r8) throws IOException {
        byte[] r0 = new byte[b(r8)];
        int r9 = a.rawCompress(r7, 0, r8, r0, 0);
        byte[] r10 = new byte[r9];
        System.arraycopy(r0, 0, r10, 0, r9);
        return r10;
    }
}
