package com.google.gson.internal.bind;

import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class l<T> extends r<T> {
    private final q<T> a;
    private final com.google.gson.j<T> b;
    final com.google.gson.e c;
    private final com.google.gson.reflect.a<T> d;
    private final s e;
    private final l<T>.b f;
    private r<T> g;

    static /* synthetic */ class a {
    }

    private final class b implements p, com.google.gson.i {
        final /* synthetic */ l a;

        private b(l r1) {
            this.a = r1;
        }

        /* synthetic */ b(l r1, a r2) {
            this(r1);
        }
    }

    private static final class c implements s {
        private final com.google.gson.reflect.a<?> a;
        private final boolean b;
        private final Class<?> c;
        private final q<?> d;
        private final com.google.gson.j<?> f;

        c(Object r4, com.google.gson.reflect.a<?> r5, boolean r6, Class<?> r7) {
            com.google.gson.j<?> r1 = null;
            if ((r4 instanceof q) == false) goto L5;
            q<?> r0 = (q) r4;
        L6:
            this.d = r0;
            if ((r4 instanceof com.google.gson.j) == false) goto L9;
            r1 = (com.google.gson.j) r4;
        L9:
            this.f = r1;
            if (r0 != null) goto L14;
            if (r1 != null) goto L14;
            boolean r8 = false;
        L15:
            com.google.gson.internal.a.a(r8);
            this.a = r5;
            this.b = r6;
            this.c = r7;
            return;
        L14:
            r8 = true;
            goto L15
        L5:
            r0 = null;
            goto L6
        }

        @Override // com.google.gson.s
        public <T> r<T> create(com.google.gson.e r8, com.google.gson.reflect.a<T> r9) {
            com.google.gson.reflect.a<?> r0 = this.a;
            if (r0 != null) goto L5;
            boolean r1 = this.c.isAssignableFrom(r9.getRawType());
        L14:
            if (r1 == true) goto L18;
            return null;
        L18:
            return new l(this.d, this.f, r8, r9, this);
        L5:
            if (r0.equals(r9) == false) goto L7;
        L12:
            r1 = true;
            goto L14
        L7:
            if (this.b == true) goto L9;
        L11:
            r1 = false;
            goto L14
        L9:
            if (this.a.getType() != r9.getRawType()) goto L11;
            goto L11
        }
    }

    public l(q<T> r3, com.google.gson.j<T> r4, com.google.gson.e r5, com.google.gson.reflect.a<T> r6, s r7) {
        this.f = new b(this, null);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    private r<T> a() {
        r<T> r0 = this.g;
        if (r0 != null) goto L7;
        r<T> r1 = this.c.p(this.e, this.d);
        this.g = r1;
        return r1;
    L7:
        return r0;
    }

    public static s b(com.google.gson.reflect.a<?> r3, Object r4) {
        if (r3.getType() != r3.getRawType()) goto L5;
        boolean r0 = true;
    L7:
        return new c(r4, r3, r0, null);
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.google.gson.r
    public T read(com.google.gson.stream.a r4) throws IOException {
        if (this.b == null) goto L5;
        com.google.gson.k r5 = com.google.gson.internal.i.a(r4);
        if (r5.i() == false) goto L11;
        return null;
    L11:
        return this.b.a(r5, this.d.getType(), this.f);
    L5:
        return a().read(r4);
    }

    @Override // com.google.gson.r
    public void write(com.google.gson.stream.b r4, T r5) throws IOException {
        q<T> r0 = this.a;
        if (r0 != null) goto L6;
        a().write(r4, r5);
        return;
    L6:
        if (r5 != null) goto L9;
        r4.p();
        return;
    L9:
        com.google.gson.internal.i.b(r0.a(r5, this.d.getType(), this.f), r4);
    }
}
