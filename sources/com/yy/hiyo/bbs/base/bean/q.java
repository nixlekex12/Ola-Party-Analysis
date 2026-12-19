package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.FollowCard;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements e0 {

    @NotNull
    private final FollowCard a;

    public q(@NotNull FollowCard r2) {
        Intrinsics.checkNotNullParameter(r2, "followCard");
        this.a = r2;
    }

    @NotNull
    public final FollowCard a() {
        return this.a;
    }
}
