package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ChannelAct;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements e0 {

    @NotNull
    private final ChannelAct a;

    public i(@NotNull ChannelAct r2) {
        Intrinsics.checkNotNullParameter(r2, "act");
        this.a = r2;
    }

    @NotNull
    public final ChannelAct a() {
        return this.a;
    }
}
