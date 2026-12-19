package com.mcxiaoke.packer.support.walle;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class c {
    private static Map<Integer, ByteBuffer> a(File r3) throws IOException {
        FileChannel r0 = null;
        RandomAccessFile r1 = new RandomAccessFile(r3, "r");     // Catch: Throwable -> L9
        r0 = r1.getChannel();     // Catch: Throwable -> L7
        Map<Integer, ByteBuffer> r4 = a.f(a.b(r0).a());     // Catch: Throwable -> L7
        e.a(r0);
        e.a(r1);
        return r4;
    L7:
        th = th;
    L11:
        e.a(r0);
        e.a(r1);
        throw th;
    L9:
        th = th;
        r1 = null;
        goto L11
    }

    public static ByteBuffer b(File r0, int r1) throws IOException {
        Map<Integer, ByteBuffer> r2 = a(r0);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.get(Integer.valueOf(r1));
    }
}
