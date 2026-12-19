package com.yy.hiyo.ktvtool.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class KTV3dPopularData extends com.yy.base.event.kvo.e {

    @NotNull
    private final PopularProgress popularProgress;

    @NotNull
    private final RoomRank roomRank;

    public KTV3dPopularData() {
        this.roomRank = new RoomRank();
        this.popularProgress = new PopularProgress();
    }

    @NotNull
    public final PopularProgress getPopularProgress() {
        return this.popularProgress;
    }

    @NotNull
    public final RoomRank getRoomRank() {
        return this.roomRank;
    }
}
