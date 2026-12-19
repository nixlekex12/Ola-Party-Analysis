package com.yy.mobile.framework.revenuesdk.payapi.request;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class l {
    private int a;
    private long b;
    private int c;
    private int d;

    @NotNull
    private String e;

    @Nullable
    private String f;

    @Nullable
    private Context g;

    @NotNull
    private String h;
    private int i;
    private int j;
    private int k;
    private int l;

    @Nullable
    private String m;
    private long n;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.baseapi.a<?> o;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.baseapi.b p;
    private int q;

    @NotNull
    private String r;

    public l() {
        this.d = 10002;
        this.e = "";
        this.h = "";
        this.r = "";
    }

    public final void A(int r1) {
        this.i = r1;
    }

    public final void B(int r1) {
        this.k = r1;
    }

    public final void C(@Nullable String r1) {
        this.f = r1;
    }

    public final void D(@Nullable String r1) {
        this.m = r1;
    }

    public final void E(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.b r1) {
        this.p = r1;
    }

    public final void F(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.r = r2;
    }

    public final void G(long r1) {
        this.b = r1;
    }

    public final void H(int r1) {
        this.d = r1;
    }

    public final void a(@NotNull l r3) {
        Intrinsics.checkNotNullParameter(r3, "other");
        this.i = r3.i;
        this.j = r3.j;
        this.l = r3.l;
        this.o = r3.o;
        this.c = r3.c;
        this.b = r3.b;
        this.m = r3.m;
        this.h = r3.h;
        this.f = r3.f;
        this.d = r3.d;
        this.e = r3.e;
        this.g = r3.g;
        this.p = r3.p;
        this.q = r3.q;
        this.r = r3.r;
    }

    public final int b() {
        return this.c;
    }

    @Nullable
    public final com.yy.mobile.framework.revenuesdk.baseapi.a<?> c() {
        return this.o;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    public final int e() {
        return this.a;
    }

    @Nullable
    public final Context f() {
        return this.g;
    }

    @NotNull
    public final String g() {
        return this.h;
    }

    public final int h() {
        return this.j;
    }

    public final long i() {
        return this.n;
    }

    public final int j() {
        return this.i;
    }

    public final int k() {
        return this.k;
    }

    @Nullable
    public final String l() {
        return this.f;
    }

    public final int m() {
        return this.l;
    }

    @Nullable
    public final String n() {
        return this.m;
    }

    @Nullable
    public final com.yy.mobile.framework.revenuesdk.baseapi.b o() {
        return this.p;
    }

    @NotNull
    public final String p() {
        return this.r;
    }

    public final long q() {
        return this.b;
    }

    public final int r() {
        return this.d;
    }

    public final void s(int r1) {
        this.c = r1;
    }

    public final void t(@Nullable com.yy.mobile.framework.revenuesdk.baseapi.a<?> r1) {
        this.o = r1;
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void v(@Nullable Context r1) {
        this.g = r1;
    }

    public final void w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    public final void x(int r1) {
        this.q = r1;
    }

    public final void y(int r1) {
        this.j = r1;
    }

    public final void z(long r1) {
        this.n = r1;
    }
}
