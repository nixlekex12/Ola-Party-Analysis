package com.yy.hiyo.channel.module.recommend.base.bean;

import com.yy.appbase.common.DataStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h1 {
    private final int a;

    @NotNull
    private DataStatus b;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.p> c;

    public h1(int r1) {
        this.a = r1;
        this.b = DataStatus.NONE;
        this.c = new ArrayList();
    }

    @NotNull
    public final DataStatus a() {
        return this.b;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.p> b() {
        return this.c;
    }

    public final void c(@NotNull DataStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
