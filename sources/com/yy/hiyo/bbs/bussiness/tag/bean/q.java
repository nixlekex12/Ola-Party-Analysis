package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements e0 {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private long c;

    @NotNull
    private String d;

    @NotNull
    private String f;
    private boolean g;
    private boolean h;

    @NotNull
    private String i;

    @NotNull
    private List<String> j;

    @NotNull
    private String k;
    private long l;

    @NotNull
    private String m;
    private boolean n;

    @Nullable
    private String o;

    public q() {
        this.a = "";
        this.b = "";
        this.d = "";
        this.f = "";
        this.i = "";
        this.j = new ArrayList();
        this.k = "";
        this.m = "";
        this.n = true;
        this.o = "";
    }

    public final void A(long r1) {
        this.c = r1;
    }

    @NotNull
    public final String a() {
        return this.m;
    }

    @NotNull
    public final List<String> b() {
        return this.j;
    }

    @Nullable
    public final String c() {
        return this.o;
    }

    @NotNull
    public final String d() {
        return this.i;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final boolean f() {
        return this.n;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    public final boolean i() {
        return this.h;
    }

    public final boolean j() {
        return this.g;
    }

    public final long k() {
        return this.l;
    }

    @NotNull
    public final String l() {
        return this.k;
    }

    public final long m() {
        return this.c;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    public final void o(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void p(@Nullable String r1) {
        this.o = r1;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void t(boolean r1) {
        this.n = r1;
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void w(boolean r1) {
        this.h = r1;
    }

    public final void x(boolean r1) {
        this.g = r1;
    }

    public final void y(long r1) {
        this.l = r1;
    }

    public final void z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }
}
