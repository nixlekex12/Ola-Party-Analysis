package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final com.yy.appbase.safelivedata.a<LoadState> a;

    @NotNull
    private com.yy.appbase.safelivedata.a<g> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<f> c;

    public h() {
        this.a = new com.yy.appbase.safelivedata.a();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<g> a() {
        return this.b;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<f> b() {
        return this.c;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<LoadState> c() {
        return this.a;
    }
}
