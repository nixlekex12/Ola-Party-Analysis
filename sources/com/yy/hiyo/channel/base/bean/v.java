package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    @NotNull
    private String a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;
    private int i;

    public v() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
    }

    @Nullable
    public final String a() {
        return this.h;
    }

    @Nullable
    public final String b() {
        return this.g;
    }

    @Nullable
    public final String c() {
        return this.f;
    }

    public final void d(@Nullable String r1) {
        this.h = r1;
    }

    public final void e(@Nullable String r1) {
        this.g = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void g(@Nullable String r1) {
        this.e = r1;
    }

    public final void h(@Nullable String r1) {
        this.b = r1;
    }

    public final void i(@Nullable String r1) {
        this.c = r1;
    }

    public final void j(@Nullable String r1) {
        this.f = r1;
    }

    @NotNull
    public String toString() {
        return "CrawlerGroupBean(cid='" + this.a + "', themeId=" + this.b + ", themeName=" + this.c + ", groupName=" + this.d + ", groupCover=" + this.e + ", topBg=" + this.f + ", bottomBg=" + this.g + ", bgUrl=" + this.h + ", memberNum=" + this.i + ')';
    }
}
