package com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond;

import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    @NotNull
    private final CommodityItem a;

    @NotNull
    private final DressResourceInfo b;
    private final long c;

    @Nullable
    private final Object d;

    public c(@NotNull CommodityItem r2, @NotNull DressResourceInfo r3, long r4, @Nullable Object r6) {
        Intrinsics.checkNotNullParameter(r2, "commodity");
        Intrinsics.checkNotNullParameter(r3, "resource");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
    }

    @NotNull
    public final CommodityItem a() {
        return this.a;
    }

    @Nullable
    public final Object b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    @NotNull
    public final DressResourceInfo d() {
        return this.b;
    }
}
