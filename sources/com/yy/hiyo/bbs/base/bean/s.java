package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.FollowJoinChannel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements e0 {

    @NotNull
    private final FollowJoinChannel a;

    public s(@NotNull FollowJoinChannel r2) {
        Intrinsics.checkNotNullParameter(r2, "followJoinChannel");
        this.a = r2;
    }

    @NotNull
    public final FollowJoinChannel a() {
        return this.a;
    }
}
