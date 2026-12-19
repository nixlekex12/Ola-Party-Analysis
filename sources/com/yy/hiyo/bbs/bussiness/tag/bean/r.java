package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements e0 {

    @NotNull
    private List<q> a;

    @NotNull
    private String b;
    private long c;
    private boolean d;
    private boolean f;
    private boolean g;

    public r() {
        this.a = new ArrayList();
        this.b = "";
        this.d = true;
        this.f = true;
        this.g = true;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    @NotNull
    public final List<q> d() {
        return this.a;
    }

    public final boolean e() {
        return this.g;
    }

    public boolean equals(@Nullable Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof r) == false) goto L12;
        if (Intrinsics.c(((r) r3).b, this.b) == false) goto L12;
        return true;
    L12:
        return super.equals(r3);
    }

    public final boolean f() {
        return this.f;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void h(boolean r1) {
        this.g = r1;
    }

    public final void i(boolean r1) {
        this.d = r1;
    }

    public final void j(boolean r1) {
        this.f = r1;
    }

    public final void k(long r1) {
        this.c = r1;
    }

    public final void l(@NotNull List<q> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
