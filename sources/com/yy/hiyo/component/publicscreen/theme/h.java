package com.yy.hiyo.component.publicscreen.theme;

import android.graphics.drawable.Drawable;
import androidx.annotation.Dimension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    @Nullable
    private Drawable a;

    @Nullable
    private Integer b;
    private int c;

    @Nullable
    private Drawable d;

    @Nullable
    private Integer e;

    @Dimension
    private int f;

    @Dimension
    private int g;

    /* JADX WARN: Multi-variable type inference failed */
    public h() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public h(@Nullable Drawable r1, @Nullable Integer r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ h(Drawable r2, Integer r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    @Nullable
    public final Drawable a() {
        return this.a;
    }

    @Nullable
    public final Integer b() {
        return this.b;
    }

    public final int c() {
        return this.g;
    }

    @Nullable
    public final Integer d() {
        return this.e;
    }

    @Nullable
    public final Drawable e() {
        return this.d;
    }

    public final int f() {
        return this.c;
    }

    public final int g() {
        return this.f;
    }

    public final void h(int r1) {
        this.g = r1;
    }

    public final void i(@Nullable Integer r1) {
        this.e = r1;
    }

    public final void j(@Nullable Drawable r1) {
        this.d = r1;
    }

    public final void k(int r1) {
        this.c = r1;
    }

    public final void l(int r1) {
        this.f = r1;
    }
}
