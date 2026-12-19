package com.yy.hiyo.bbs.bussiness.musiclist.data;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private long a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private Integer d;

    @Nullable
    private Long e;

    @Nullable
    private String f;

    public c() {
        this.b = "";
        this.c = "";
        this.d = 0;
        this.e = 0L;
        this.f = "";
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final Long b() {
        return this.e;
    }

    @Nullable
    public final String c() {
        return this.b;
    }

    @Nullable
    public final String d() {
        return this.f;
    }

    public final long e() {
        return this.a;
    }

    @Nullable
    public final Integer f() {
        return this.d;
    }

    public final void g(@Nullable String r1) {
        this.c = r1;
    }

    public final void h(@Nullable Long r1) {
        this.e = r1;
    }

    public final void i(@Nullable String r1) {
        this.b = r1;
    }

    public final void j(@Nullable String r1) {
        this.f = r1;
    }

    public final void k(long r1) {
        this.a = r1;
    }

    public final void l(@Nullable Integer r1) {
        this.d = r1;
    }
}
