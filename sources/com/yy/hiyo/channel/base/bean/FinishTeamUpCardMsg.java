package com.yy.hiyo.channel.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FinishTeamUpCardMsg extends com.yy.base.event.kvo.e {

    @NotNull
    private String cid;
    private long fromUid;

    @NotNull
    private String gid;
    private boolean isMeJoin;

    @NotNull
    private final List<Long> seatList;

    @NotNull
    private String teamMatchInfo;

    @NotNull
    private String teamTitle;

    public FinishTeamUpCardMsg() {
        this.teamTitle = "";
        this.teamMatchInfo = "";
        this.gid = "";
        this.seatList = new ArrayList();
        this.cid = "";
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    public final long getFromUid() {
        return this.fromUid;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final List<Long> getSeatList() {
        return this.seatList;
    }

    @NotNull
    public final String getTeamMatchInfo() {
        return this.teamMatchInfo;
    }

    @NotNull
    public final String getTeamTitle() {
        return this.teamTitle;
    }

    public final boolean isMeJoin() {
        return this.isMeJoin;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setFromUid(long r1) {
        this.fromUid = r1;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setMeJoin(boolean r1) {
        this.isMeJoin = r1;
    }

    public final void setTeamMatchInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamMatchInfo = r2;
    }

    public final void setTeamTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.teamTitle = r2;
    }
}
