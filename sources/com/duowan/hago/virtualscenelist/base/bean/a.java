package com.duowan.hago.virtualscenelist.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @Nullable
    private String a;
    private boolean b;

    @Nullable
    private String c;
    private int d;

    @Nullable
    private com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a e;

    @NotNull
    private SceneType f;
    private boolean g;
    private int h;

    public a() {
        this.a = "";
        this.c = "";
        this.d = -1;
        this.f = SceneType.ALL;
        this.g = true;
        this.h = -1;
    }

    @Nullable
    public final com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a a() {
        return this.e;
    }

    @Nullable
    public final String b() {
        return this.c;
    }

    @Nullable
    public final String c() {
        return this.a;
    }

    public final boolean d() {
        return this.g;
    }

    public final int e() {
        return this.d;
    }

    @NotNull
    public final SceneType f() {
        return this.f;
    }

    public final int g() {
        return this.h;
    }

    public final boolean h() {
        return this.b;
    }

    public final void i(@Nullable com.duowan.hago.virtualscenelist.base.data.a.InterfaceC0263a r1) {
        this.e = r1;
    }

    public final void j(@Nullable String r1) {
        this.c = r1;
    }

    public final void k(@Nullable String r1) {
        this.a = r1;
    }

    public final void l(boolean r1) {
        this.g = r1;
    }

    public final void m(int r1) {
        this.d = r1;
    }

    public final void n(@NotNull SceneType r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void o(int r1) {
        this.h = r1;
    }

    public final void p(boolean r1) {
        this.b = r1;
    }
}
