package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
final class MarkableInputStream extends InputStream {
    private boolean allowExpire;
    private long defaultMark;
    private final InputStream in;
    private long limit;
    private int limitIncrement;
    private long offset;
    private long reset;

    MarkableInputStream(InputStream r2) {
        this(r2, 4096);
    }

    MarkableInputStream(InputStream r2, int r3) {
        this(r2, r3, Segment.SHARE_MINIMUM);
    }

    private MarkableInputStream(InputStream r3, int r4, int r5) {
        this.defaultMark = -1;
        this.allowExpire = true;
        this.limitIncrement = -1;
        if (r3.markSupported() == true) goto L5;
        r3 = new BufferedInputStream(r3, r4);
    L5:
        this.in = r3;
        this.limitIncrement = r5;
    }

    private void setLimit(long r6) {
        long r0 = this.reset;     // Catch: IOException -> L10
        long r2 = this.offset;     // Catch: IOException -> L10
        if (r0 < r2) goto L5;
    L7:
        this.reset = r2;     // Catch: IOException -> L10
        this.in.mark((int) (r6 - r2));     // Catch: IOException -> L10
    L8:
        this.limit = r6;     // Catch: IOException -> L10
        return;
    L5:
        if (r2 > this.limit) goto L7;
        this.in.reset();     // Catch: IOException -> L10
        this.in.mark((int) (r6 - this.reset));     // Catch: IOException -> L10
        skip(this.reset, this.offset);     // Catch: IOException -> L10
    L10:
        e = move-exception;
        throw new IllegalStateException("Unable to mark: " + e);
    }

    private void skip(long r6, long r8) throws IOException {
    L3:
        if (r6 >= r8) goto L11;
        long r0 = this.in.skip(r8 - r6);
        if (r0 != 0) goto L10;
        if (read() == (-1)) goto L16;
        r0 = 1;
        goto L10
    L16:
        return;
    L10:
        r6 = r6 + r0;
        goto L3
    }

    public void allowMarksToExpire(boolean r1) {
        this.allowExpire = r1;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // java.io.InputStream
    public void mark(int r3) {
        this.defaultMark = savePosition(r3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.allowExpire == true) goto L7;
        long r3 = this.offset + 1;
        long r5 = this.limit;
        if (r3 <= r5) goto L7;
        setLimit(r5 + ((long) this.limitIncrement));
    L7:
        int r0 = this.in.read();
        if (r0 == (-1)) goto L10;
        this.offset++;
    L10:
        return r0;
    }

    @Override // java.io.InputStream
    public int read(byte[] r8) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r0 = this.offset;
        if ((((long) r8.length) + r0) <= this.limit) goto L7;
        setLimit((r0 + ((long) r8.length)) + ((long) this.limitIncrement));
    L7:
        int r9 = this.in.read(r8);
        if (r9 == (-1)) goto L10;
        this.offset += (long) r9;
    L10:
        return r9;
    }

    @Override // java.io.InputStream
    public int read(byte[] r10, int r11, int r12) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r0 = this.offset;
        long r2 = r12;
        if ((r0 + r2) <= this.limit) goto L7;
        setLimit((r0 + r2) + ((long) this.limitIncrement));
    L7:
        int r13 = this.in.read(r10, r11, r12);
        if (r13 == (-1)) goto L10;
        this.offset += (long) r13;
    L10:
        return r13;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        reset(this.defaultMark);
    }

    public void reset(long r6) throws IOException {
        if (this.offset > this.limit) goto L9;
        if (r6 < this.reset) goto L9;
        this.in.reset();
        skip(this.reset, r6);
        this.offset = r6;
        return;
    L9:
        throw new IOException("Cannot reset");
    }

    public long savePosition(int r5) {
        long r0 = this.offset + ((long) r5);
        if (this.limit >= r0) goto L6;
        setLimit(r0);
    L6:
        return this.offset;
    }

    @Override // java.io.InputStream
    public long skip(long r8) throws IOException {
        if (this.allowExpire == true) goto L7;
        long r0 = this.offset;
        if ((r0 + r8) <= this.limit) goto L7;
        setLimit((r0 + r8) + ((long) this.limitIncrement));
    L7:
        long r9 = this.in.skip(r8);
        this.offset += r9;
        return r9;
    }
}
