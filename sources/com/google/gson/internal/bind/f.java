package com.google.gson.internal.bind;

import com.google.gson.o;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.google.gson.stream.b {
    private static final Writer p = null;
    private static final o q = null;
    private final List<com.google.gson.k> m;
    private String n;
    private com.google.gson.k o;

    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] r1, int r2, int r3) {
            throw new AssertionError();
        }
    }

    static {
        p = new a();
        q = new o("closed");
    }

    public f() {
        super(p);
        this.m = new ArrayList();
        this.o = com.google.gson.l.a;
    }

    private com.google.gson.k e0() {
        List<com.google.gson.k> r0 = this.m;
        return r0.get(r0.size() - 1);
    }

    private void f0(com.google.gson.k r3) {
        if (this.n == null) goto L11;
        if (r3.i() == true) goto L7;
    L8:
        ((com.google.gson.m) e0()).l(this.n, r3);
    L9:
        this.n = null;
        return;
    L7:
        if (i() == false) goto L9;
    L11:
        if (this.m.isEmpty() == false) goto L13;
        this.o = r3;
        return;
    L13:
        com.google.gson.k r0 = e0();
        if ((r0 instanceof com.google.gson.h) == false) goto L18;
        ((com.google.gson.h) r0).l(r3);
        return;
    L18:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b R(long r2) throws IOException {
        f0(new o(Long.valueOf(r2)));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b V(Boolean r2) throws IOException {
        if (r2 == null) goto L4;
        f0(new o(r2));
        return this;
    L4:
        return p();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b W(Number r4) throws IOException {
        if (r4 != null) goto L6;
        return p();
    L6:
        if (k() == true) goto L14;
        double r0 = r4.doubleValue();
        if (Double.isNaN(r0) == true) goto L13;
        if (Double.isInfinite(r0) == false) goto L14;
    L13:
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + r4);
    L14:
        f0(new o(r4));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b a0(String r2) throws IOException {
        if (r2 == null) goto L4;
        f0(new o(r2));
        return this;
    L4:
        return p();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b b0(boolean r2) throws IOException {
        f0(new o(Boolean.valueOf(r2)));
        return this;
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b c() throws IOException {
        com.google.gson.h r0 = new com.google.gson.h();
        f0(r0);
        this.m.add(r0);
        return this;
    }

    @Override // com.google.gson.stream.b, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.m.isEmpty() == false) goto L7;
        this.m.add(q);
        return;
    L7:
        throw new IOException("Incomplete document");
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b d() throws IOException {
        com.google.gson.m r0 = new com.google.gson.m();
        f0(r0);
        this.m.add(r0);
        return this;
    }

    public com.google.gson.k d0() {
        if (this.m.isEmpty() == false) goto L7;
        return this.o;
    L7:
        throw new IllegalStateException("Expected one JSON element but was " + this.m);
    }

    @Override // com.google.gson.stream.b, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b g() throws IOException {
        if (this.m.isEmpty() == true) goto L13;
        if (this.n != null) goto L13;
        if ((e0() instanceof com.google.gson.h) == false) goto L11;
        List<com.google.gson.k> r0 = this.m;
        r0.remove(r0.size() - 1);
        return this;
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b h() throws IOException {
        if (this.m.isEmpty() == true) goto L13;
        if (this.n != null) goto L13;
        if ((e0() instanceof com.google.gson.m) == false) goto L11;
        List<com.google.gson.k> r0 = this.m;
        r0.remove(r0.size() - 1);
        return this;
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b m(String r2) throws IOException {
        if (this.m.isEmpty() == true) goto L13;
        if (this.n != null) goto L13;
        if ((e0() instanceof com.google.gson.m) == false) goto L11;
        this.n = r2;
        return this;
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    }

    @Override // com.google.gson.stream.b
    public com.google.gson.stream.b p() throws IOException {
        f0(com.google.gson.l.a);
        return this;
    }
}
