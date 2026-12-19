package com.yy.hiyo.gamelist.home.roogamematch.bean;

import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    private final List<c> a;

    @NotNull
    private final Page b;
    private final int c;

    public d(@NotNull List<c> r2, @NotNull Page r3) {
        Intrinsics.checkNotNullParameter(r2, "payerList");
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r2;
        this.b = r3;
        this.c = r2.size();
    }

    @NotNull
    public final Page a() {
        return this.b;
    }

    @NotNull
    public final List<c> b() {
        return this.a;
    }
}
