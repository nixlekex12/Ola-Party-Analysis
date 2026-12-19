package com.opensource.svgaplayer.utils;

import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class a<T> {

    @NotNull
    private final Object[] a;
    private int b;

    public a(int r2) {
        if (r2 <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        this.a = new Object[r2];
        return;
    L10:
        throw new IllegalArgumentException("The max pool size must be > 0".toString());
    L5:
        r0 = false;
        goto L6
    }

    private final boolean b(T r5) {
        int r0 = this.b;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (this.a[r2] == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Nullable
    public T a() {
        int r0 = this.b;
        if (r0 <= 0) goto L6;
        int r2 = r0 - 1;
        Object[] r3 = this.a;
        T r4 = (T) r3[r2];
        r3[r2] = null;
        this.b = r0 - 1;
        return r4;
    L6:
        return null;
    }

    public boolean c(T r5) {
        if ((!b(r5)) == false) goto L11;
        int r0 = this.b;
        Object[] r2 = this.a;
        if (r0 >= r2.length) goto L8;
        r2[r0] = r5;
        this.b = r0 + 1;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalStateException("Already in the pool!".toString());
    }
}
