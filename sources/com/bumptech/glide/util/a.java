package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final AtomicReference<byte[]> a = null;

    /* JADX INFO: renamed from: com.bumptech.glide.util.a$a, reason: collision with other inner class name */
    private static class C0178a extends InputStream {

        @NonNull
        private final ByteBuffer a;
        private int b;

        C0178a(@NonNull ByteBuffer r2) {
            this.b = -1;
            this.a = r2;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int r1) {
            monitor-enter(this);
            this.b = this.a.position();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.a.hasRemaining() == true) goto L7;
            return -1;
        L7:
            return this.a.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        @Override // java.io.InputStream
        public int read(@NonNull byte[] r2, int r3, int r4) {
            if (this.a.hasRemaining() == true) goto L6;
            return -1;
        L6:
            int r5 = Math.min(r4, available());
            this.a.get(r2, r3, r5);
            return r5;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            monitor-enter(this);
            int r0 = this.b;     // Catch: Throwable -> L10
            if (r0 == (-1)) goto L9;
            this.a.position(r0);     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L9:
            throw new IOException("Cannot reset to unset mark position");     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }

        @Override // java.io.InputStream
        public long skip(long r4) {
            if (this.a.hasRemaining() == true) goto L6;
            return -1;
        L6:
            long r5 = Math.min(r4, available());
            ByteBuffer r0 = this.a;
            r0.position((int) (((long) r0.position()) + r5));
            return r5;
        }
    }

    static final class b {
        final int a;
        final int b;
        final byte[] c;

        b(@NonNull byte[] r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }
    }

    static {
        a = new AtomicReference();
    }

    @NonNull
    public static ByteBuffer a(@NonNull File r8) throws IOException {
        FileChannel r0 = null;
        long r5 = r8.length();     // Catch: Throwable -> L18
        if (r5 > 2147483647L) goto L17;
        if (r5 == 0) goto L15;
        RandomAccessFile r7 = new RandomAccessFile(r8, "r");     // Catch: Throwable -> L18
        r0 = r7.getChannel();     // Catch: Throwable -> L12
        MappedByteBuffer r9 = r0.map(FileChannel.MapMode.READ_ONLY, 0, r5).load();     // Catch: Throwable -> L12
        r0.close();     // Catch: IOException -> L27
    L35:
        r7.close();     // Catch: IOException -> L28
    L11:
        return r9;
    L12:
        th = th;
    L20:
        if (r0 != null) goto L39;
    L24:
        if (r7 == null) goto L41;
        r7.close();     // Catch: IOException -> L29
        throw th;
    L42:
        throw th;
    L41:
        throw th;
    L39:
        r0.close();     // Catch: IOException -> L23
        goto L24
    L15:
        throw new IOException("File unsuitable for memory mapping");     // Catch: Throwable -> L18
    L17:
        throw new IOException("File too large to map into memory");     // Catch: Throwable -> L18
    L18:
        th = th;
        r7 = null;
        goto L20
    }

    @Nullable
    private static b b(@NonNull ByteBuffer r3) {
        if (r3.isReadOnly() == false) goto L5;
        return null;
    L5:
        if (r3.hasArray() == true) goto L7;
        return null;
    L7:
        return new b(r3.array(), r3.arrayOffset(), r3.limit());
    }

    public static ByteBuffer c(ByteBuffer r1) {
        return (ByteBuffer) r1.position(0);
    }

    @NonNull
    public static byte[] d(@NonNull ByteBuffer r2) {
        b r0 = b(r2);
        if (r0 != null) goto L5;
    L9:
        ByteBuffer r3 = r2.asReadOnlyBuffer();
        byte[] r1 = new byte[r3.limit()];
        c(r3);
        r3.get(r1);
        return r1;
    L5:
        if (r0.a != 0) goto L9;
        if (r0.b != r0.c.length) goto L9;
        return r2.array();
    }

    public static void e(@NonNull ByteBuffer r3, @NonNull File r4) throws IOException {
        c(r3);
        FileChannel r0 = null;
        RandomAccessFile r1 = new RandomAccessFile(r4, "rw");     // Catch: Throwable -> L10
        r0 = r1.getChannel();     // Catch: Throwable -> L8
        r0.write(r3);     // Catch: Throwable -> L8
        r0.force(false);     // Catch: Throwable -> L8
        r0.close();     // Catch: Throwable -> L8
        r1.close();     // Catch: Throwable -> L8
        r0.close();     // Catch: IOException -> L19
    L28:
        r1.close();     // Catch: IOException -> L20
        return;
    L34:
        return;
    L8:
        th = th;
    L12:
        if (r0 != null) goto L32;
    L16:
        if (r1 == null) goto L35;
        r1.close();     // Catch: IOException -> L21
        throw th;
    L36:
        throw th;
    L35:
        throw th;
    L32:
        r0.close();     // Catch: IOException -> L15
    L10:
        th = th;
        r1 = null;
        goto L12
    }

    @NonNull
    public static InputStream f(@NonNull ByteBuffer r1) {
        return new C0178a(r1);
    }
}
