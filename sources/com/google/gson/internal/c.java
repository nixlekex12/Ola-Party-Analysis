package com.google.gson.internal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.r;
import com.google.gson.s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements s, Cloneable {
    public static final c h = null;
    private double a;
    private int b;
    private boolean c;
    private boolean d;
    private List<com.google.gson.b> f;
    private List<com.google.gson.b> g;

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends r<T> {
        private r<T> a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ com.google.gson.e d;
        final /* synthetic */ com.google.gson.reflect.a e;
        final /* synthetic */ c f;

        a(c r1, boolean r2, boolean r3, com.google.gson.e r4, com.google.gson.reflect.a r5) {
            this.f = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        private r<T> a() {
            r<T> r0 = this.a;
            if (r0 != null) goto L7;
            r<T> r1 = this.d.p(this.f, this.e);
            this.a = r1;
            return r1;
        L7:
            return r0;
        }

        @Override // com.google.gson.r
        public T read(com.google.gson.stream.a r2) throws IOException {
            if (this.b == false) goto L7;
            r2.h0();
            return null;
        L7:
            return a().read(r2);
        }

        @Override // com.google.gson.r
        public void write(com.google.gson.stream.b r2, T r3) throws IOException {
            if (this.c == false) goto L6;
            r2.p();
            return;
        L6:
            a().write(r2, r3);
        }
    }

    static {
        h = new c();
    }

    public c() {
        this.a = -1.0d;
        this.b = 136;
        this.c = true;
        this.f = Collections.emptyList();
        this.g = Collections.emptyList();
    }

    private boolean e(Class<?> r7) {
        if (this.a == (-1.0d)) goto L8;
        if (m((Since) r7.getAnnotation(Since.class), (Until) r7.getAnnotation(Until.class)) == true) goto L8;
        return true;
    L8:
        if (this.c == true) goto L13;
        if (i(r7) == false) goto L13;
        return true;
    L13:
        if (h(r7) == false) goto L15;
        return true;
    L15:
        return false;
    }

    private boolean f(Class<?> r2, boolean r3) {
        if (r3 == false) goto L4;
        List<com.google.gson.b> r4 = this.f;
    L5:
        Iterator<com.google.gson.b> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        if (r5.next().a(r2) == false) goto L7;
        return true;
    L12:
        return false;
    L4:
        r4 = this.g;
        goto L5
    }

    private boolean h(Class<?> r2) {
        if (Enum.class.isAssignableFrom(r2) == false) goto L5;
    L9:
        return false;
    L5:
        if (r2.isAnonymousClass() == false) goto L7;
    L8:
        return true;
    L7:
        if (r2.isLocalClass() == false) goto L9;
        goto L8
    }

    private boolean i(Class<?> r2) {
        if (r2.isMemberClass() == true) goto L5;
    L7:
        return false;
    L5:
        if (j(r2) == true) goto L7;
        return true;
    }

    private boolean j(Class<?> r1) {
        if ((r1.getModifiers() & 8) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean k(Since r5) {
        if (r5 != null) goto L4;
        return true;
    L4:
        if (r5.value() <= this.a) goto L9;
        return false;
    L9:
        return true;
    }

    private boolean l(Until r5) {
        if (r5 != null) goto L4;
        return true;
    L4:
        if (r5.value() > this.a) goto L9;
        return false;
    L9:
        return true;
    }

    private boolean m(Since r1, Until r2) {
        if (k(r1) == true) goto L5;
    L7:
        return false;
    L5:
        if (l(r2) == false) goto L7;
        return true;
    }

    protected c b() {
        return (c) super.clone();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public boolean c(Class<?> r2, boolean r3) {
        if (e(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if (f(r2, r3) == true) goto L8;
        return false;
    }

    protected /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }

    @Override // com.google.gson.s
    public <T> r<T> create(com.google.gson.e r12, com.google.gson.reflect.a<T> r13) {
        Class<? super T> r0 = r13.getRawType();
        boolean r1 = e(r0);
        if (r1 == false) goto L5;
    L8:
        boolean r8 = true;
    L9:
        if (r1 == false) goto L11;
    L14:
        boolean r7 = true;
    L15:
        if (r8 == true) goto L20;
        if (r7 == true) goto L20;
        return null;
    L20:
        return new a(this, r7, r8, r12, r13);
    L11:
        if (f(r0, false) == true) goto L14;
        r7 = false;
        goto L15
    L5:
        if (f(r0, true) == true) goto L8;
        r8 = false;
        goto L9
    }

    public boolean g(Field r7, boolean r8) {
        if ((this.b & r7.getModifiers()) == 0) goto L6;
        return true;
    L6:
        if (this.a == (-1.0d)) goto L11;
        if (m((Since) r7.getAnnotation(Since.class), (Until) r7.getAnnotation(Until.class)) == true) goto L11;
        return true;
    L11:
        if (r7.isSynthetic() == false) goto L14;
        return true;
    L14:
        if (this.d == false) goto L25;
        Expose r0 = (Expose) r7.getAnnotation(Expose.class);
        if (r0 == null) goto L23;
        if (r8 == false) goto L22;
        if (r0.serialize() == true) goto L25;
    L22:
        if (r0.deserialize() == true) goto L25;
    L23:
        return true;
    L25:
        if (this.c == true) goto L30;
        if (i(r7.getType()) == false) goto L30;
        return true;
    L30:
        if (h(r7.getType()) == false) goto L32;
        return true;
    L32:
        if (r8 == false) goto L34;
        List<com.google.gson.b> r9 = this.f;
    L36:
        if (r9.isEmpty() == true) goto L43;
        com.google.gson.c r1 = new com.google.gson.c(r7);
        Iterator<com.google.gson.b> r10 = r9.iterator();
    L39:
        if (r10.hasNext() == false) goto L48;
        if (r10.next().b(r1) == false) goto L39;
        return true;
    L48:
        return false;
    L43:
        return false;
    L34:
        r9 = this.g;
        goto L36
    }

    public c n(com.google.gson.b r3, boolean r4, boolean r5) {
        c r0 = b();
        if (r4 == false) goto L5;
        ArrayList r6 = new ArrayList(this.f);
        r0.f = r6;
        r6.add(r3);
    L5:
        if (r5 == false) goto L7;
        ArrayList r7 = new ArrayList(this.g);
        r0.g = r7;
        r7.add(r3);
    L7:
        return r0;
    }

    public c o(int... r6) {
        c r0 = b();
        int r1 = 0;
        r0.b = 0;
        int r2 = r6.length;
    L3:
        if (r1 >= r2) goto L5;
        r0.b = r6[r1] | r0.b;
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }
}
