package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class v implements com.bumptech.glide.load.c {
    private static final com.bumptech.glide.util.h<Class<?>, byte[]> j = null;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b b;
    private final com.bumptech.glide.load.c c;
    private final com.bumptech.glide.load.c d;
    private final int e;
    private final int f;
    private final Class<?> g;
    private final com.bumptech.glide.load.f h;
    private final com.bumptech.glide.load.i<?> i;

    static {
        j = new com.bumptech.glide.util.h(50);
    }

    v(com.bumptech.glide.load.engine.bitmap_recycle.b r1, com.bumptech.glide.load.c r2, com.bumptech.glide.load.c r3, int r4, int r5, com.bumptech.glide.load.i<?> r6, Class<?> r7, com.bumptech.glide.load.f r8) {
        this.b = r1;
        this.c = r2;
        this.d = r3;
        this.e = r4;
        this.f = r5;
        this.i = r6;
        this.g = r7;
        this.h = r8;
    }

    private byte[] c() {
        com.bumptech.glide.util.h<Class<?>, byte[]> r0 = j;
        byte[] r1 = r0.h(this.g);
        if (r1 != null) goto L6;
        byte[] r2 = this.g.getName().getBytes(com.bumptech.glide.load.c.a);
        r0.m(this.g, r2);
        return r2;
    L6:
        return r1;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r4) {
        byte[] r0 = (byte[]) this.b.e(8, byte[].class);
        ByteBuffer.wrap(r0).putInt(this.e).putInt(this.f).array();
        this.d.b(r4);
        this.c.b(r4);
        r4.update(r0);
        com.bumptech.glide.load.i<?> r1 = this.i;
        if (r1 == null) goto L5;
        r1.b(r4);
    L5:
        this.h.b(r4);
        r4.update(c());
        this.b.put(r0);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r4) {
        if ((r4 instanceof v) == false) goto L20;
        v r5 = (v) r4;
        if (this.f == r5.f) goto L7;
        return false;
    L7:
        if (this.e == r5.e) goto L9;
        return false;
    L9:
        if (com.bumptech.glide.util.m.e(this.i, r5.i) == true) goto L11;
        return false;
    L11:
        if (this.g.equals(r5.g) == true) goto L13;
        return false;
    L13:
        if (this.c.equals(r5.c) == true) goto L15;
        return false;
    L15:
        if (this.d.equals(r5.d) == true) goto L17;
        return false;
    L17:
        if (this.h.equals(r5.h) == false) goto L27;
        return true;
    L27:
        return false;
    L20:
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        int r0 = (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        com.bumptech.glide.load.i<?> r1 = this.i;
        if (r1 == null) goto L6;
        r0 = (r0 * 31) + r1.hashCode();
    L6:
        return (((r0 * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
