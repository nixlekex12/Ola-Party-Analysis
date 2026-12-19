package com.yy.hiyo.channel.cbase.publicscreen;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @Nullable
    private Long a;

    @Nullable
    private String b;

    public a() {
        this.a = 0L;
        this.b = "";
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @Nullable
    public final Long b() {
        return this.a;
    }

    public final void c(@Nullable String r1) {
        this.b = r1;
    }

    public final void d(@Nullable Long r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "GameMemeberInfo(userId=" + this.a + ", userHeader=" + this.b + ')';
    }
}
