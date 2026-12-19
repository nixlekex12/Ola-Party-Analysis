package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class f implements c {
    private final androidx.collection.a<e<?>, Object> b;

    public f() {
        this.b = new com.bumptech.glide.util.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(@NonNull e<T> r0, @NonNull Object r1, @NonNull MessageDigest r2) {
        r0.g(r1, r2);
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L6;
        f(this.b.l(r0), this.b.p(r0), r4);
        r0 = r0 + 1;
        goto L4
    }

    @Nullable
    public <T> T c(@NonNull e<T> r2) {
        if (this.b.containsKey(r2) == false) goto L6;
        return (T) this.b.get(r2);
    L6:
        return r2.c();
    }

    public void d(@NonNull f r2) {
        this.b.m(r2.b);
    }

    @NonNull
    public <T> f e(@NonNull e<T> r2, @NonNull T r3) {
        this.b.put(r2, r3);
        return this;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r2) {
        if ((r2 instanceof f) == true) goto L5;
        return false;
    L5:
        return this.b.equals(((f) r2).b);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.b + '}';
    }
}
