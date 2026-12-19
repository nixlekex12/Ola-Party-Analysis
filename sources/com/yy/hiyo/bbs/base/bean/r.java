package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.FollowCreateChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements e0 {

    @NotNull
    private final FollowCreateChannel a;

    public r(@NotNull FollowCreateChannel r2) {
        Intrinsics.checkNotNullParameter(r2, "followCreateChannel");
        this.a = r2;
    }

    @NotNull
    public final FollowCreateChannel a() {
        return this.a;
    }
}
