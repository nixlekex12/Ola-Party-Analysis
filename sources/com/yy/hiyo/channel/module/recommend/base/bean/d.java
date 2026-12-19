package com.yy.hiyo.channel.module.recommend.base.bean;

import net.ihago.room.api.rrec.DeepLinkParam;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private long a;

    @Nullable
    private String b;

    @Nullable
    private String c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    @Nullable
    private String h;

    @Nullable
    private DeepLinkParam i;
    private int j;

    public d() {
        this.f = -1;
        this.j = -1;
    }

    public final int a() {
        return this.j;
    }

    @Nullable
    public final String b() {
        return this.h;
    }

    public final boolean c() {
        return this.g;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    @Nullable
    public final String e() {
        return this.c;
    }

    @Nullable
    public final DeepLinkParam f() {
        return this.i;
    }

    public final int g() {
        return this.d;
    }

    public final long h() {
        return this.a;
    }

    public final int i() {
        return this.e;
    }

    public final int j() {
        return this.f;
    }

    public final void k(int r1) {
        this.j = r1;
    }

    public final void l(@Nullable String r1) {
        this.h = r1;
    }

    public final void m(boolean r1) {
        this.g = r1;
    }

    public final void n(@Nullable String r1) {
        this.b = r1;
    }

    public final void o(@Nullable String r1) {
        this.c = r1;
    }

    public final void p(@Nullable DeepLinkParam r1) {
        this.i = r1;
    }

    public final void q(int r1) {
        this.d = r1;
    }

    public final void r(long r1) {
        this.a = r1;
    }

    public final void s(int r1) {
        this.e = r1;
    }
}
