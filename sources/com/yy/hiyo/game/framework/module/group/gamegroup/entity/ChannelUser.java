package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ChannelUser {
    private long inviter;

    @NotNull
    private String remark;
    private int role;
    private int source;
    private long time;
    private long uid;

    public ChannelUser() {
        this.remark = "";
    }

    public static /* synthetic */ void getRole$annotations() {
    }

    public final long getInviter() {
        return this.inviter;
    }

    @NotNull
    public final String getRemark() {
        return this.remark;
    }

    public final int getRole() {
        return this.role;
    }

    public final int getSource() {
        return this.source;
    }

    public final long getTime() {
        return this.time;
    }

    public final long getUid() {
        return this.uid;
    }

    public final void setInviter(long r1) {
        this.inviter = r1;
    }

    public final void setRemark(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.remark = r2;
    }

    public final void setRole(int r1) {
        this.role = r1;
    }

    public final void setSource(int r1) {
        this.source = r1;
    }

    public final void setTime(long r1) {
        this.time = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
