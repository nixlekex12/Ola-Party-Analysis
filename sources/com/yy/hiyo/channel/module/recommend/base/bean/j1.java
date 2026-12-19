package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j1 implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private String a;

    @NotNull
    private String b;
    private int c;

    public j1() {
        this.a = "";
        this.b = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void e(int r1) {
        this.c = r1;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.c;
    }
}
