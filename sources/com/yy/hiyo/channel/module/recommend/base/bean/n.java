package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private int c;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> d;
    private boolean f;
    private int g;

    @NotNull
    private String h;
    private int i;

    public n() {
        this.a = "";
        this.b = "";
        this.d = new ArrayList();
        this.h = "";
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public abstract long c();

    @NotNull
    public final String d() {
        return this.a;
    }

    public final int e() {
        return this.g;
    }

    public final int f() {
        return this.i;
    }

    @NotNull
    public final String g() {
        return this.h;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.g;
    }

    public final int h() {
        return this.c;
    }

    public final boolean i() {
        return this.f;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void l(int r1) {
        this.g = r1;
    }

    public final void m(boolean r1) {
        this.f = r1;
    }

    public final void n(int r1) {
        this.i = r1;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void p(int r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "Group(id=" + c() + ", name='" + this.a + "', desc='" + this.b + "', channels=" + this.d + ", pos=" + this.g + ')';
    }
}
