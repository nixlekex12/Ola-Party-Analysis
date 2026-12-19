package com.yy.appbase.recommend.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends g {

    @NotNull
    private final String a;
    private int b;

    @NotNull
    private String c;

    public f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
        this.a = r2;
        this.b = -1;
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    @Override // com.yy.appbase.recommend.bean.g, com.yy.appbase.recommend.bean.c
    @NotNull
    public String getId() {
        return this.a;
    }
}
