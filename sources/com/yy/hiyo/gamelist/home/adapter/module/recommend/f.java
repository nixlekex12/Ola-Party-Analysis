package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import common.Page;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f {
    @NotNull
    public static final String a(@NotNull Page r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return "Page{snap " + r2.snap + ", offset " + r2.offset + ", limit " + r2.limit + ", total " + r2.total + '}';
    }
}
