package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private Class<?> a;
    private Class<?> b;
    private Class<?> c;

    public j() {
    }

    public j(@NonNull Class<?> r1, @NonNull Class<?> r2, @Nullable Class<?> r3) {
        a(r1, r2, r3);
    }

    public void a(@NonNull Class<?> r1, @NonNull Class<?> r2, @Nullable Class<?> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L20:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L20;
        j r6 = (j) r5;
        if (this.a.equals(r6.a) == true) goto L14;
        return false;
    L14:
        if (this.b.equals(r6.b) == true) goto L17;
        return false;
    L17:
        if (m.e(this.c, r6.c) == true) goto L19;
        return false;
    L19:
        return true;
    }

    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Class<?> r1 = this.c;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    public String toString() {
        return "MultiClassKey{first=" + this.a + ", second=" + this.b + '}';
    }
}
