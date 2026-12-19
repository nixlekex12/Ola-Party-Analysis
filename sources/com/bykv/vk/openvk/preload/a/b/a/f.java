package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.bykv.vk.openvk.preload.a.d.c {
    private static final Writer f = null;
    private static final p g = null;
    public final List<com.bykv.vk.openvk.preload.a.k> a;
    public com.bykv.vk.openvk.preload.a.k b;
    private String h;

    static {
        f = new AnonymousClass1();
        g = new p("closed");
    }

    public f() {
        super(f);
        this.a = new ArrayList();
        this.b = com.bykv.vk.openvk.preload.a.m.a;
    }

    private void a(com.bykv.vk.openvk.preload.a.k r3) {
        if (this.h == null) goto L12;
        if ((r3 instanceof com.bykv.vk.openvk.preload.a.m) == true) goto L7;
    L8:
        ((com.bykv.vk.openvk.preload.a.n) f()).a(this.h, r3);
    L9:
        this.h = null;
        return;
    L7:
        if (this.e == false) goto L9;
    L12:
        if (this.a.isEmpty() == false) goto L15;
        this.b = r3;
        return;
    L15:
        com.bykv.vk.openvk.preload.a.k r0 = f();
        if ((r0 instanceof com.bykv.vk.openvk.preload.a.i) == false) goto L20;
        ((com.bykv.vk.openvk.preload.a.i) r0).a(r3);
        return;
    L20:
        throw new IllegalStateException();
    }

    private com.bykv.vk.openvk.preload.a.k f() {
        List<com.bykv.vk.openvk.preload.a.k> r0 = this.a;
        return r0.get(r0.size() - 1);
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a() throws IOException {
        com.bykv.vk.openvk.preload.a.i r0 = new com.bykv.vk.openvk.preload.a.i();
        a(r0);
        this.a.add(r0);
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a(long r2) throws IOException {
        a(new p(Long.valueOf(r2)));
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a(Boolean r2) throws IOException {
        if (r2 == null) goto L4;
        a(new p(r2));
        return this;
    L4:
        return e();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a(Number r4) throws IOException {
        if (r4 != null) goto L6;
        return e();
    L6:
        if (this.c == true) goto L14;
        double r0 = r4.doubleValue();
        if (Double.isNaN(r0) == true) goto L13;
        if (Double.isInfinite(r0) == false) goto L14;
    L13:
        throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(r4)));
    L14:
        a(new p(r4));
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a(String r2) throws IOException {
        if (r2 == null) goto L16;
        if (this.a.isEmpty() == true) goto L14;
        if (this.h != null) goto L14;
        if ((f() instanceof com.bykv.vk.openvk.preload.a.n) == false) goto L12;
        this.h = r2;
        return this;
    L12:
        throw new IllegalStateException();
    L14:
        throw new IllegalStateException();
    L16:
        throw new NullPointerException("name == null");
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c a(boolean r2) throws IOException {
        a(new p(Boolean.valueOf(r2)));
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c b() throws IOException {
        if (this.a.isEmpty() == true) goto L13;
        if (this.h != null) goto L13;
        if ((f() instanceof com.bykv.vk.openvk.preload.a.i) == false) goto L11;
        List<com.bykv.vk.openvk.preload.a.k> r0 = this.a;
        r0.remove(r0.size() - 1);
        return this;
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c b(String r2) throws IOException {
        if (r2 == null) goto L4;
        a(new p(r2));
        return this;
    L4:
        return e();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c c() throws IOException {
        com.bykv.vk.openvk.preload.a.n r0 = new com.bykv.vk.openvk.preload.a.n();
        a(r0);
        this.a.add(r0);
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.a.isEmpty() == false) goto L7;
        this.a.add(g);
        return;
    L7:
        throw new IOException("Incomplete document");
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c d() throws IOException {
        if (this.a.isEmpty() == true) goto L13;
        if (this.h != null) goto L13;
        if ((f() instanceof com.bykv.vk.openvk.preload.a.n) == false) goto L11;
        List<com.bykv.vk.openvk.preload.a.k> r0 = this.a;
        r0.remove(r0.size() - 1);
        return this;
    L11:
        throw new IllegalStateException();
    L13:
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c
    public final com.bykv.vk.openvk.preload.a.d.c e() throws IOException {
        a(com.bykv.vk.openvk.preload.a.m.a);
        return this;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.c, java.io.Flushable
    public final void flush() throws IOException {
    }
}
