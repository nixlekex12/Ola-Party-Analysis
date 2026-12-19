package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class OnlineUsers {

    @NotNull
    private final PullParams next;

    @NotNull
    private final List<Long> uids;

    public OnlineUsers(@NotNull List<Long> r2, @NotNull PullParams r3) {
        Intrinsics.checkNotNullParameter(r2, "uids");
        Intrinsics.checkNotNullParameter(r3, "next");
        this.uids = r2;
        this.next = r3;
    }

    @NotNull
    public final PullParams getNext() {
        return this.next;
    }

    @NotNull
    public final List<Long> getUids() {
        return this.uids;
    }
}
