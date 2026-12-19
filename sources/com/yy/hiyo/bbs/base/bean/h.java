package com.yy.hiyo.bbs.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements e0 {

    @NotNull
    private String a;

    @NotNull
    private List<q0> b;
    private boolean c;

    @NotNull
    private String d;

    public h() {
        this.a = "";
        this.b = new ArrayList();
        this.c = true;
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    public final boolean b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final List<q0> d() {
        return this.b;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
