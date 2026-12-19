package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.bykv.vk.openvk.preload.a.d.a {
    private static final Reader c = null;
    private static final Object d = null;
    private Object[] e;
    private int f;
    private String[] g;
    private int[] h;

    static {
        c = new AnonymousClass1();
        d = new Object();
    }

    private Object s() {
        Object[] r0 = this.e;
        int r1 = this.f - 1;
        this.f = r1;
        Object r2 = r0[r1];
        r0[r1] = null;
        return r2;
    }

    private String t() {
        return " at path " + p();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void a() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.a);
        a(((com.bykv.vk.openvk.preload.a.i) g()).iterator());
        this.h[this.f - 1] = 0;
    }

    public final void a(com.bykv.vk.openvk.preload.a.d.b r4) throws IOException {
        if (f() != r4) goto L6;
        return;
    L6:
        throw new IllegalStateException("Expected " + r4 + " but was " + f() + t());
    }

    public final void a(Object r4) {
        int r0 = this.f;
        Object[] r1 = this.e;
        if (r0 != r1.length) goto L5;
        int r2 = r0 * 2;
        this.e = Arrays.copyOf(r1, r2);
        this.h = Arrays.copyOf(this.h, r2);
        this.g = (String[]) Arrays.copyOf(this.g, r2);
    L5:
        Object[] r3 = this.e;
        int r5 = this.f;
        this.f = r5 + 1;
        r3[r5] = r4;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void b() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.b);
        s();
        s();
        int r0 = this.f;
        if (r0 <= 0) goto L6;
        int[] r1 = this.h;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void c() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.c);
        a(((com.bykv.vk.openvk.preload.a.n) g()).a.entrySet().iterator());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.e = new Object[]{d};
        this.f = 1;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void d() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.d);
        s();
        s();
        int r0 = this.f;
        if (r0 <= 0) goto L6;
        int[] r1 = this.h;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean e() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = f();
        if (r0 != com.bykv.vk.openvk.preload.a.d.b.d) goto L5;
        return false;
    L5:
        if (r0 == com.bykv.vk.openvk.preload.a.d.b.b) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final com.bykv.vk.openvk.preload.a.d.b f() throws IOException {
    L3:
        if (this.f == 0) goto L5;
        Object r0 = g();
        if ((r0 instanceof Iterator) == false) goto L20;
        boolean r1 = this.e[this.f - 2] instanceof com.bykv.vk.openvk.preload.a.n;
        Iterator r2 = (Iterator) r0;
        if (r2.hasNext() == false) goto L14;
        if (r1 == true) goto L12;
        a(r2.next());
        goto L3
    L12:
        return com.bykv.vk.openvk.preload.a.d.b.e;
    L14:
        if (r1 == false) goto L18;
        return com.bykv.vk.openvk.preload.a.d.b.d;
    L18:
        return com.bykv.vk.openvk.preload.a.d.b.b;
    L20:
        if ((r0 instanceof com.bykv.vk.openvk.preload.a.n) == false) goto L24;
        return com.bykv.vk.openvk.preload.a.d.b.c;
    L24:
        if ((r0 instanceof com.bykv.vk.openvk.preload.a.i) == false) goto L28;
        return com.bykv.vk.openvk.preload.a.d.b.a;
    L28:
        if ((r0 instanceof p) == false) goto L44;
        Object r3 = ((p) r0).a;
        if ((r3 instanceof String) == false) goto L34;
        return com.bykv.vk.openvk.preload.a.d.b.f;
    L34:
        if ((r3 instanceof Boolean) == false) goto L38;
        return com.bykv.vk.openvk.preload.a.d.b.h;
    L38:
        if ((r3 instanceof Number) == false) goto L42;
        return com.bykv.vk.openvk.preload.a.d.b.g;
    L42:
        throw new AssertionError();
    L44:
        if ((r0 instanceof com.bykv.vk.openvk.preload.a.m) == false) goto L48;
        return com.bykv.vk.openvk.preload.a.d.b.i;
    L48:
        if (r0 != d) goto L52;
        throw new IllegalStateException("JsonReader is closed");
    L52:
        throw new AssertionError();
    L5:
        return com.bykv.vk.openvk.preload.a.d.b.j;
    }

    public final Object g() {
        return this.e[this.f - 1];
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String h() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.e);
        Map.Entry r0 = (Map.Entry) ((Iterator) g()).next();
        String r1 = (String) r0.getKey();
        this.g[this.f - 1] = r1;
        a(r0.getValue());
        return r1;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String i() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = f();
        com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.f;
        if (r0 != r1) goto L5;
    L9:
        String r2 = ((p) s()).b();
        int r3 = this.f;
        if (r3 <= 0) goto L12;
        int[] r4 = this.h;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == com.bykv.vk.openvk.preload.a.d.b.g) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + t());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean j() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.h);
        boolean r0 = ((p) s()).f();
        int r1 = this.f;
        if (r1 <= 0) goto L5;
        int[] r2 = this.h;
        int r3 = r1 - 1;
        r2[r3] = r2[r3] + 1;
    L5:
        return r0;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void k() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.i);
        s();
        int r0 = this.f;
        if (r0 <= 0) goto L6;
        int[] r1 = this.h;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final double l() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = f();
        com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.g;
        if (r0 != r1) goto L5;
    L9:
        double r2 = ((p) g()).c();
        if (this.a == false) goto L12;
    L18:
        s();
        int r3 = this.f;
        if (r3 <= 0) goto L21;
        int[] r4 = this.h;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L21:
        return r2;
    L12:
        if (Double.isNaN(r2) == true) goto L17;
        if (Double.isInfinite(r2) == false) goto L18;
    L17:
        throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf(r2)));
    L5:
        if (r0 == com.bykv.vk.openvk.preload.a.d.b.f) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + t());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final long m() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = f();
        com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.g;
        if (r0 != r1) goto L5;
    L9:
        long r2 = ((p) g()).d();
        s();
        int r3 = this.f;
        if (r3 <= 0) goto L12;
        int[] r4 = this.h;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == com.bykv.vk.openvk.preload.a.d.b.f) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + t());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final int n() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b r0 = f();
        com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.g;
        if (r0 != r1) goto L5;
    L9:
        int r2 = ((p) g()).e();
        s();
        int r3 = this.f;
        if (r3 <= 0) goto L12;
        int[] r4 = this.h;
        int r5 = r3 - 1;
        r4[r5] = r4[r5] + 1;
    L12:
        return r2;
    L5:
        if (r0 == com.bykv.vk.openvk.preload.a.d.b.f) goto L9;
        throw new IllegalStateException("Expected " + r1 + " but was " + r0 + t());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void o() throws IOException {
        if (f() != com.bykv.vk.openvk.preload.a.d.b.e) goto L5;
        h();
        this.g[this.f - 2] = "null";
    L8:
        int r0 = this.f;
        if (r0 <= 0) goto L12;
        int[] r1 = this.h;
        int r2 = r0 - 1;
        r1[r2] = r1[r2] + 1;
        return;
    L12:
        return;
    L5:
        s();
        int r3 = this.f;
        if (r3 <= 0) goto L8;
        this.g[r3 - 1] = "null";
        goto L8
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String p() {
        StringBuilder r0 = new StringBuilder("$");
        int r1 = 0;
    L4:
        if (r1 >= this.f) goto L19;
        Object[] r2 = this.e;
        Object r3 = r2[r1];
        if ((r3 instanceof com.bykv.vk.openvk.preload.a.i) == false) goto L11;
        r1 = r1 + 1;
        if ((r2[r1] instanceof Iterator) == false) goto L17;
        r0.append('[');
        r0.append(this.h[r1]);
        r0.append(']');
    L17:
        r1 = r1 + 1;
        goto L4
    L11:
        if ((r3 instanceof com.bykv.vk.openvk.preload.a.n) == false) goto L17;
        r1 = r1 + 1;
        if ((r2[r1] instanceof Iterator) == false) goto L17;
        r0.append('.');
        String r4 = this.g[r1];
        if (r4 == null) goto L17;
        r0.append(r4);
        goto L17
    L19:
        return r0.toString();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String toString() {
        return e.class.getSimpleName();
    }
}
