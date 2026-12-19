package com.yy.hiyo.game.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameGroupEnterParams {

    @Nullable
    private Integer firstType;

    @NotNull
    private String gameId;

    @Nullable
    private Integer secondType;

    public GameGroupEnterParams() {
        this.gameId = "";
    }

    @Nullable
    public final Integer getFirstType() {
        return this.firstType;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @Nullable
    public final Integer getSecondType() {
        return this.secondType;
    }

    public final void setFirstType(@Nullable Integer r1) {
        this.firstType = r1;
    }

    public final void setGameId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameId = r2;
    }

    public final void setSecondType(@Nullable Integer r1) {
        this.secondType = r1;
    }

    @NotNull
    public String toString() {
        return "GameGroupEnterParams(gameId='" + this.gameId + "', firstType=" + this.firstType + ", secondType=" + this.secondType + ')';
    }
}
