package com.yy.hiyo.bbs.bussiness.tag.event;

import com.yy.hiyo.bbs.bussiness.tag.bean.ChannelsModuleBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends u {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.tag.bean.i a;

    @Nullable
    private ChannelsModuleBean b;

    public h(@NotNull com.yy.hiyo.bbs.bussiness.tag.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.tag.bean.i a() {
        return this.a;
    }

    @Nullable
    public final ChannelsModuleBean b() {
        return this.b;
    }

    public final void c(@Nullable ChannelsModuleBean r1) {
        this.b = r1;
    }
}
