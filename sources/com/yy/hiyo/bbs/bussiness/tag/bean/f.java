package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements e0 {

    @NotNull
    private String a;

    @NotNull
    private List<k> b;
    private boolean c;
    private boolean d;

    @NotNull
    private String f;
    private int g;
    private long h;

    public f() {
        this.a = "";
        this.b = new ArrayList();
        this.d = true;
        this.f = "";
        this.g = 1;
        this.h = -1;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final List<k> c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public final int e() {
        return this.g;
    }

    public final boolean f() {
        return this.c;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void i(int r1) {
        this.g = r1;
    }

    public final void j(boolean r1) {
        this.c = r1;
    }

    public final void k(long r1) {
        this.h = r1;
    }
}
