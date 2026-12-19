package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class l implements com.bumptech.glide.load.c {
    private final Object b;
    private final int c;
    private final int d;
    private final Class<?> e;
    private final Class<?> f;
    private final com.bumptech.glide.load.c g;
    private final Map<Class<?>, com.bumptech.glide.load.i<?>> h;
    private final com.bumptech.glide.load.f i;
    private int j;

    l(Object r1, com.bumptech.glide.load.c r2, int r3, int r4, Map<Class<?>, com.bumptech.glide.load.i<?>> r5, Class<?> r6, Class<?> r7, com.bumptech.glide.load.f r8) {
        this.b = com.bumptech.glide.util.l.d(r1);
        this.g = (com.bumptech.glide.load.c) com.bumptech.glide.util.l.e(r2, "Signature must not be null");
        this.c = r3;
        this.d = r4;
        this.h = (Map) com.bumptech.glide.util.l.d(r5);
        this.e = (Class) com.bumptech.glide.util.l.e(r6, "Resource class must not be null");
        this.f = (Class) com.bumptech.glide.util.l.e(r7, "Transcode class must not be null");
        this.i = (com.bumptech.glide.load.f) com.bumptech.glide.util.l.d(r8);
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r4) {
        if ((r4 instanceof l) == false) goto L22;
        l r5 = (l) r4;
        if (this.b.equals(r5.b) == true) goto L7;
        return false;
    L7:
        if (this.g.equals(r5.g) == true) goto L9;
        return false;
    L9:
        if (this.d == r5.d) goto L11;
        return false;
    L11:
        if (this.c == r5.c) goto L13;
        return false;
    L13:
        if (this.h.equals(r5.h) == true) goto L15;
        return false;
    L15:
        if (this.e.equals(r5.e) == true) goto L17;
        return false;
    L17:
        if (this.f.equals(r5.f) == true) goto L19;
        return false;
    L19:
        if (this.i.equals(r5.i) == false) goto L30;
        return true;
    L30:
        return false;
    L22:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        if (this.j != 0) goto L6;
        int r0 = this.b.hashCode();
        this.j = r0;
        int r1 = (((((r0 * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
        this.j = r1;
        int r2 = (r1 * 31) + this.h.hashCode();
        this.j = r2;
        int r3 = (r2 * 31) + this.e.hashCode();
        this.j = r3;
        int r4 = (r3 * 31) + this.f.hashCode();
        this.j = r4;
        this.j = (r4 * 31) + this.i.hashCode();
    L6:
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
