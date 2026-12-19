package com.yy.hiyo.mixmodule.oss.google;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes8.dex */
public class a extends z {
    private volatile FileChannel a;
    private final b b;
    private final InterfaceC2104a c;
    private final Object d;
    private long f;
    private long g;
    private long h;
    private long i;

    /* JADX INFO: renamed from: com.yy.hiyo.mixmodule.oss.google.a$a, reason: collision with other inner class name */
    public interface InterfaceC2104a {
        FileChannel getChannel() throws IOException;
    }

    public interface b {
        boolean a(long r1, long r3, long r5);
    }

    a(InterfaceC2104a r3, b r4, long r5) {
        this.f = -1;
        this.i = -1;
        this.d = new Object();
        this.c = r3;
        this.b = r4;
        this.h = r5;
        long r6 = d().size();     // Catch: IOException -> L5
        this.f = r6;     // Catch: IOException -> L5
        this.i = r6 - this.h;     // Catch: IOException -> L5
        d().position(this.h);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        throw new RuntimeException("upload file not find");
    }

    private FileChannel d() throws IOException {
        if (this.a != null) goto L15;
        Object r0 = this.d;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.a != null) goto L9;
        this.a = this.c.getChannel();     // Catch: Throwable -> L11
        this.a.position(this.h);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return this.a;
    }

    @Override // org.chromium.net.z
    public long a() throws IOException {
        return this.i;
    }

    @Override // org.chromium.net.z
    public void b(c0 r11, ByteBuffer r12) throws IOException {
        if (r12.hasRemaining() == false) goto L17;
        FileChannel r0 = d();
        long r6 = r0.position();
        int r2 = 0;
    L5:
        if (r2 != 0) goto L10;
        int r3 = r0.read(r12);
        if (r3 == (-1)) goto L10;
        this.g += (long) r3;
        r2 = r2 + r3;
    L10:
        r11.b(false);
        b r1 = this.b;
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.a(this.g, this.i, r6) == false) goto L24;
        r11.a(new RuntimeException("Cancel upload"));     // Catch: Throwable -> L18
        return;
    L25:
        return;
    L24:
        return;
    L17:
        throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
    }

    @Override // org.chromium.net.z
    public void c(c0 r4) throws IOException {
        d().position(this.h);
        this.g = 0;
        r4.d();
    }

    @Override // org.chromium.net.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        FileChannel r0 = this.a;
        if (r0 == null) goto L6;
        r0.close();
        return;
    }
}
