package downloader.bspatch.bzip2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class b implements Closeable {
    private static final long[] f = null;
    private final f a;
    private final ByteOrder b;
    private long c;
    private int d;

    static {
        f = new long[64];
        int r1 = 1;
    L4:
        if (r1 > 63) goto L6;
        long[] r2 = f;
        r2[r1] = (r2[r1 - 1] << 1) + 1;
        r1 = r1 + 1;
        goto L4
    }

    public b(InputStream r2, ByteOrder r3) {
        this.a = new f(r2);
        this.b = r3;
    }

    private boolean b(int r7) throws IOException {
    L2:
        int r0 = this.d;
        if (r0 >= r7) goto L15;
        if (r0 >= 57) goto L22;
        long r1 = this.a.read();
        if (r1 < 0) goto L8;
        if (this.b != ByteOrder.LITTLE_ENDIAN) goto L13;
        long r2 = this.c;
        r1 = r1 << this.d;
    L14:
        this.c = r1 | r2;
        this.d += 8;
        goto L2
    L13:
        r2 = this.c << 8;
        goto L14
    L8:
        return true;
    L22:
        return false;
    L15:
        return false;
    }

    private long c(int r12) throws IOException {
        int r0 = r12 - this.d;
        int r1 = 8 - r0;
        long r2 = this.a.read();
        if (r2 >= 0) goto L6;
        return r2;
    L6:
        if (this.b != ByteOrder.LITTLE_ENDIAN) goto L8;
        long[] r4 = f;
        long r5 = r4[r0] & r2;
        this.c = (r5 << this.d) | this.c;
        long r3 = (r2 >>> r0) & r4[r1];
    L9:
        long r6 = this.c & f[r12];
        this.c = r3;
        this.d = r1;
        return r6;
    L8:
        long r7 = this.c << r0;
        long[] r8 = f;
        this.c = r7 | ((r2 >>> r1) & r8[r0]);
        r3 = r2 & r8[r1];
        goto L9
    }

    private long e(int r6) {
        if (this.b != ByteOrder.LITTLE_ENDIAN) goto L5;
        long r0 = this.c;
        long r2 = r0 & f[r6];
        this.c = r0 >>> r6;
    L6:
        this.d -= r6;
        return r2;
    L5:
        r2 = (this.c >> (this.d - r6)) & f[r6];
        goto L6
    }

    public void a() {
        this.c = 0;
        this.d = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public long d(int r3) throws IOException {
        if (r3 < 0) goto L16;
        if (r3 > 63) goto L16;
        if (b(r3) == false) goto L10;
        return -1;
    L10:
        if (this.d >= r3) goto L14;
        return c(r3);
    L14:
        return e(r3);
    L16:
        throw new IllegalArgumentException("count must not be negative or greater than 63");
    }
}
