package com.yy.hiyo.channel.theme.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final List<BackgroundGoodsInfo> b;

    public a(@NotNull String r2, @NotNull List<BackgroundGoodsInfo> r3) {
        Intrinsics.checkNotNullParameter(r2, "tabName");
        Intrinsics.checkNotNullParameter(r3, "goods");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<BackgroundGoodsInfo> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "{tabName=" + this.a + " , goods =" + this.b + '}';
    }
}
