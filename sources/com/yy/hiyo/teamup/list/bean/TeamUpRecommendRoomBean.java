package com.yy.hiyo.teamup.list.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpRecommendRoomBean extends com.yy.base.event.kvo.e {

    @NotNull
    private String cid;

    @NotNull
    private String gid;

    @NotNull
    private final List<SeatUserBean> list;

    @NotNull
    private String matchMsg;

    @NotNull
    private String matchStatus;

    @NotNull
    private String ownerRank;

    @NotNull
    private String userRank;

    public TeamUpRecommendRoomBean() {
        this.list = new ArrayList();
        this.cid = "";
        this.gid = "";
        this.ownerRank = "";
        this.userRank = "";
        this.matchStatus = "";
        this.matchMsg = "";
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final List<SeatUserBean> getList() {
        return this.list;
    }

    @NotNull
    public final String getMatchMsg() {
        return this.matchMsg;
    }

    @NotNull
    public final String getMatchStatus() {
        return this.matchStatus;
    }

    @NotNull
    public final String getOwnerRank() {
        return this.ownerRank;
    }

    @NotNull
    public final String getUserRank() {
        return this.userRank;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setMatchMsg(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchMsg = r2;
    }

    public final void setMatchStatus(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.matchStatus = r2;
    }

    public final void setOwnerRank(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.ownerRank = r2;
    }

    public final void setUserRank(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userRank = r2;
    }
}
