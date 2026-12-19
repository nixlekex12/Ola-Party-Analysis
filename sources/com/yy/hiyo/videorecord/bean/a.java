package com.yy.hiyo.videorecord.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private String a;
    private float b;
    private float c;

    public a() {
        this.a = "";
        this.b = 0.5f;
        this.c = 0.5f;
    }

    public final float a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final float c() {
        return this.b;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
