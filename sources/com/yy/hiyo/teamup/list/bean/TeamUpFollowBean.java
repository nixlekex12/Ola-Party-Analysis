package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpFollowBean extends com.yy.base.event.kvo.e {

    @NotNull
    private String avatar;
    private long total;

    public TeamUpFollowBean() {
        this.avatar = "";
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    public final long getTotal() {
        return this.total;
    }

    public final void setAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatar = r2;
    }

    public final void setTotal(long r1) {
        this.total = r1;
    }
}
