package com.yy.hiyo.bbs.bussiness.tag.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    @NotNull
    private String a;
    private boolean b;
    private boolean c;

    @NotNull
    private String d;

    @NotNull
    private List<String> e;

    @NotNull
    private String f;
    private long g;

    @NotNull
    private String h;
    private int i;
    private boolean j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    public k() {
        this.a = "";
        this.d = "";
        this.e = new ArrayList();
        this.f = "";
        this.h = "";
        this.j = true;
        this.k = "";
        this.l = "";
    }

    @NotNull
    public final List<String> a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.k;
    }

    @NotNull
    public final String c() {
        return this.l;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.f;
    }

    @NotNull
    public final String f() {
        return this.h;
    }

    public final int g() {
        return this.i;
    }

    public final long h() {
        return this.g;
    }

    public final boolean i() {
        return this.j;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void p(boolean r1) {
        this.c = r1;
    }

    public final void q(boolean r1) {
        this.b = r1;
    }

    public final void r(boolean r1) {
        this.j = r1;
    }

    public final void s(int r1) {
        this.i = r1;
    }

    public final void t(long r1) {
        this.g = r1;
    }
}
