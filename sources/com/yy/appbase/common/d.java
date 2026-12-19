package com.yy.appbase.common;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d<T> {

    @Nullable
    private T a;
    private int b;

    @Nullable
    private String c;

    public d(int r1, @Nullable String r2) {
        this.b = r1;
        this.c = r2;
    }

    public /* synthetic */ d(int r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = -1;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = null;
    L8:
        this(r1, r2);
    }

    public d(@Nullable T r1, int r2, @Nullable String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final int a() {
        return this.b;
    }

    @Nullable
    public final T b() {
        return this.a;
    }

    public final void c(int r1) {
        this.b = r1;
    }

    public final void d(@Nullable T r1) {
        this.a = r1;
    }
}
