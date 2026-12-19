package com.bumptech.glide.load;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.t;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d<T> implements i<T> {
    private final Collection<? extends i<T>> b;

    public d(@NonNull Collection<? extends i<T>> r2) {
        if (r2.isEmpty() == true) goto L7;
        this.b = r2;
        return;
    L7:
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @SafeVarargs
    public d(@NonNull i<T>... r2) {
        if (r2.length == 0) goto L7;
        this.b = Arrays.asList(r2);
        return;
    L7:
        throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
    }

    @Override // com.bumptech.glide.load.i
    @NonNull
    public t<T> a(@NonNull Context r5, @NonNull t<T> r6, int r7, int r8) {
        Iterator<? extends i<T>> r0 = this.b.iterator();
        t<T> r1 = r6;
    L4:
        if (r0.hasNext() == false) goto L13;
        t<T> r2 = r0.next().a(r5, r1, r7, r8);
        if (r1 == null) goto L12;
        if (r1.equals(r6) == true) goto L12;
        if (r1.equals(r2) == true) goto L12;
        r1.a();
    L12:
        r1 = r2;
        goto L4
    L13:
        return r1;
    }

    @Override // com.bumptech.glide.load.c
    public void b(@NonNull MessageDigest r3) {
        Iterator<? extends i<T>> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().b(r3);
        goto L4
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object r2) {
        if ((r2 instanceof d) == true) goto L5;
        return false;
    L5:
        return this.b.equals(((d) r2).b);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
