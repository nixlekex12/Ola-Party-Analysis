package com.bykv.vk.openvk.preload.geckox.buffer.a;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class b implements com.bykv.vk.openvk.preload.geckox.buffer.a {
    private RandomAccessFile a;
    private AtomicBoolean b;
    private File c;

    b(File r5) throws IOException {
        this.b = new AtomicBoolean(false);
        this.c = r5;
        r5.getParentFile().mkdirs();
        this.a = new RandomAccessFile(r5, "rw");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        CloseableUtils.close(this.a);
        throw new IOException("create raf mSwap failed! path: " + r5.getAbsolutePath() + " caused by: " + e.getMessage(), e);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int a(byte[] r3, int r4, int r5) throws IOException {
        if (this.b.get() == true) goto L26;
        if (r3 != null) goto L7;
    L24:
        return 0;
    L7:
        if (r3.length == 0) goto L24;
        if (r5 <= 0) goto L24;
        if (r4 < 0) goto L24;
        if (r4 >= r3.length) goto L24;
        if ((r4 + r5) <= r3.length) goto L17;
        r5 = r3.length - r4;
    L17:
        monitor-enter(this);
        this.a.write(r3, r4, r5);     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return r5;
    L21:
        th = move-exception;
        throw th;
    L26:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final synchronized long a(long r5) throws IOException {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.b.get() == true) goto L14;
        int r0 = (int) r5;     // Catch: Throwable -> L15
        if (r0 != r5) goto L12;
        long r6 = this.a.skipBytes(r0);     // Catch: Throwable -> L15
        monitor-exit(this);
        return r6;
    L12:
        throw new IOException("too large:".concat(String.valueOf(r5)));     // Catch: Throwable -> L15
    L14:
        throw new IOException("released!");     // Catch: Throwable -> L15
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void a() throws IOException {
        if (this.b.get() == true) goto L6;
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
    public final int b(byte[] r3, int r4, int r5) throws IOException {
        if (this.b.get() == true) goto L23;
        if (r3 == null) goto L20;
        if (r5 <= 0) goto L26;
        if (r4 >= 0) goto L8;
        return 0;
    L8:
        if (r4 < r3.length) goto L11;
        return 0;
    L11:
        if ((r4 + r5) <= r3.length) goto L13;
        r5 = r3.length - r4;
    L13:
        monitor-enter(this);
        int r6 = this.a.read(r3, r4, r5);     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        return r6;
    L17:
        th = move-exception;
        throw th;
    L26:
        return 0;
    L20:
        return 0;
    L23:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long b() throws IOException {
        return this.a.length();
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void b(long r4) throws IOException {
        if (this.b.get() == true) goto L10;
        if (r4 >= 0) goto L7;
        r4 = 0;
    L7:
        this.a.seek(r4);
        return;
    L10:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final long c() throws IOException {
        if (this.b.get() == true) goto L7;
        return this.a.getFilePointer();
    L7:
        throw new IOException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final int d() throws IOException {
        byte[] r0 = new byte[1];
        if (b(r0) > 0) goto L7;
        return -1;
    L7:
        return r0[0];
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final void e() {
        if (this.b.getAndSet(true) == false) goto L5;
        return;
    L5:
        CloseableUtils.close(this.a);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.a
    public final File f() {
        return this.c;
    }
}
