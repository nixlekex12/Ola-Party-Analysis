package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class c implements com.bykv.vk.openvk.preload.geckox.buffer.a {
    private long a;
    private long b;
    private RandomAccessFile c;
    private AtomicBoolean d;
    private File e;

    c(long r3, File r5) throws IOException {
        this.d = new AtomicBoolean(false);
        this.a = r3;
        this.e = r5;
        r5.getParentFile().mkdirs();
        RandomAccessFile r0 = new RandomAccessFile(r5, "rw");     // Catch: Exception -> L5
        this.c = r0;     // Catch: Exception -> L5
        r0.setLength(r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        CloseableUtils.close(this.c);
        throw new IOException("create raf swap failed! path: " + r5.getAbsolutePath() + " caused by: " + e.getMessage(), e);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] r8, int r9, int r10) throws IOException {
        if (this.d.get() == true) goto L33;
        if (r8 != null) goto L7;
    L31:
        return 0;
    L7:
        if (r8.length == 0) goto L31;
        if (r10 <= 0) goto L31;
        if (r9 < 0) goto L31;
        if (r9 >= r8.length) goto L31;
        if ((r9 + r10) <= r8.length) goto L17;
        r10 = r8.length - r9;
    L17:
        monitor-enter(this);
        long r1 = this.b;     // Catch: Throwable -> L28
        long r3 = this.a;     // Catch: Throwable -> L28
        if (r1 != r3) goto L23;
        monitor-exit(this);     // Catch: Throwable -> L28
        return 0;
    L23:
        if ((((long) r10) + r1) <= r3) goto L25;
        r10 = (int) (r3 - r1);     // Catch: Throwable -> L28
    L25:
        this.c.write(r8, r9, r10);     // Catch: Throwable -> L28
        this.b += (long) r10;     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        return r10;
    L28:
        th = move-exception;
        throw th;
    L33:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final synchronized long a(long r5) throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.d.get() == true) goto L14;
        int r0 = (int) r5;     // Catch: Throwable -> L15
        if (r0 != r5) goto L12;
        int r6 = this.c.skipBytes(r0);     // Catch: Throwable -> L15
        this.b = this.c.getFilePointer();     // Catch: Throwable -> L15
        long r7 = r6;
        monitor-exit(this);
        return r7;
    L12:
        throw new IOException("too large:".concat(String.valueOf(r5)));     // Catch: Throwable -> L15
    L14:
        throw new IOException("released!");     // Catch: Throwable -> L15
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.d.get() == true) goto L6;
        return;
    L6:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(int r3) throws IOException {
        a(new byte[]{(byte) r3});
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a(byte[] r3) throws IOException {
        a(r3, 0, r3.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] r3) throws IOException {
        return b(r3, 0, r3.length);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int b(byte[] r9, int r10, int r11) throws IOException {
        if (this.d.get() == true) goto L34;
        if (r9 == null) goto L31;
        if (r11 <= 0) goto L36;
        if (r10 >= 0) goto L8;
        return 0;
    L8:
        if (r10 < r9.length) goto L11;
        return 0;
    L11:
        if ((r10 + r11) <= r9.length) goto L13;
        r11 = r9.length - r10;
    L13:
        monitor-enter(this);
        long r0 = this.b;     // Catch: Throwable -> L28
        long r2 = this.a;     // Catch: Throwable -> L28
        if (r0 != r2) goto L19;
        monitor-exit(this);     // Catch: Throwable -> L28
        return -1;
    L19:
        if ((((long) r11) + r0) <= r2) goto L21;
        r11 = (int) (r2 - r0);     // Catch: Throwable -> L28
    L21:
        int r12 = this.c.read(r9, r10, r11);     // Catch: Throwable -> L28
        if (r12 != (-1)) goto L25;
        monitor-exit(this);     // Catch: Throwable -> L28
        return -1;
    L25:
        this.b += (long) r12;     // Catch: Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
        return r12;
    L28:
        th = move-exception;
        throw th;
    L36:
        return 0;
    L31:
        return 0;
    L34:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() {
        return this.a;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long r4) throws IOException {
        if (this.d.get() == true) goto L13;
        long r0 = 0;
        if (r4 >= 0) goto L7;
    L6:
        r4 = r0;
    L10:
        this.b = r4;
        this.c.seek(r4);
        return;
    L7:
        r0 = this.a;
        if (r4 <= r0) goto L10;
    L13:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.d.get() == true) goto L7;
        return this.b;
    L7:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] r0 = new byte[1];
        if (b(r0) != 0) goto L7;
        return -1;
    L7:
        return r0[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.d.getAndSet(true) == false) goto L5;
        return;
    L5:
        CloseableUtils.close(this.c);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.e;
    }
}
