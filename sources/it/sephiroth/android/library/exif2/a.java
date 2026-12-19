package it.sephiroth.android.library.exif2;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
class a extends FilterInputStream {
    private final byte[] a;
    private final ByteBuffer b;
    private int c;
    private int d;

    static {
    }

    protected a(InputStream r1) {
        super(r1);
        byte[] r2 = new byte[8];
        this.a = r2;
        this.b = ByteBuffer.wrap(r2);
        this.c = 0;
        this.d = 0;
    }

    public ByteOrder a() {
        return this.b.order();
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public void d(byte[] r3) throws IOException {
        e(r3, 0, r3.length);
    }

    public void e(byte[] r1, int r2, int r3) throws IOException {
        if (read(r1, r2, r3) != r3) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    public String g(int r2, Charset r3) throws IOException {
        byte[] r4 = new byte[r2];
        d(r4);
        return new String(r4, r3);
    }

    public int h() throws IOException {
        e(this.a, 0, 1);
        this.b.rewind();
        return this.b.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public long i() throws IOException {
        return ((long) readInt()) & 4294967295L;
    }

    public int j() throws IOException {
        return readShort() & 65535;
    }

    public void k(ByteOrder r2) {
        this.b.order(r2);
    }

    public void m(int r1) {
        this.d = r1;
    }

    public void n(long r4) throws IOException {
        if (skip(r4) != r4) goto L6;
        return;
    L6:
        throw new EOFException();
    }

    public void p(long r3) throws IOException {
        n(r3 - ((long) this.c));
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int r0 = ((FilterInputStream) this).in.read();
        int r1 = this.c;
        if (r0 < 0) goto L5;
        int r2 = 1;
    L6:
        this.c = r1 + r2;
        return r0;
    L5:
        r2 = 0;
        goto L6
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) throws IOException {
        int r4 = ((FilterInputStream) this).in.read(r3);
        int r0 = this.c;
        if (r4 < 0) goto L5;
        int r1 = r4;
    L6:
        this.c = r0 + r1;
        return r4;
    L5:
        r1 = 0;
        goto L6
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r2, int r3, int r4) throws IOException {
        int r5 = ((FilterInputStream) this).in.read(r2, r3, r4);
        int r6 = this.c;
        if (r5 < 0) goto L5;
        int r7 = r5;
    L6:
        this.c = r6 + r7;
        return r5;
    L5:
        r7 = 0;
        goto L6
    }

    public byte readByte() throws IOException {
        e(this.a, 0, 1);
        this.b.rewind();
        return this.b.get();
    }

    public int readInt() throws IOException {
        e(this.a, 0, 4);
        this.b.rewind();
        return this.b.getInt();
    }

    public short readShort() throws IOException {
        e(this.a, 0, 2);
        this.b.rewind();
        return this.b.getShort();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) throws IOException {
        long r4 = ((FilterInputStream) this).in.skip(r3);
        this.c = (int) (((long) this.c) + r4);
        return r4;
    }
}
