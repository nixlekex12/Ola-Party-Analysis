package com.yy.hiyo.plugintools.common.data;

import com.yy.hiyo.channel.base.bean.m1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final List<m1> a;

    public a(@NotNull List<m1> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatList");
        this.a = r2;
    }

    @NotNull
    public final List<m1> a() {
        return this.a;
    }
}
