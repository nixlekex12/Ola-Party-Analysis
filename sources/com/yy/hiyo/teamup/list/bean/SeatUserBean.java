package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SeatUserBean extends com.yy.base.event.kvo.e {

    @NotNull
    private String avatarUrl;
    private int sex;
    private long uid;

    public SeatUserBean() {
        this.avatarUrl = "";
        this.sex = 1;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final int getSex() {
        return this.sex;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setAvatarUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatarUrl = r2;
    }

    public final void setSex(int r1) {
        this.sex = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
