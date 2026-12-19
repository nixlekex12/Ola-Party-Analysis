package com.yy.hiyo.game.base;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameWinLossResult {
    private int drawCount;

    @NotNull
    private final String gid;
    private boolean isExitFromGame;
    private int lossCount;

    @NotNull
    private final List<String> playingUsers;

    @NotNull
    private final List<String> team;
    private int totalCount;
    private int winCount;

    public GameWinLossResult(@NotNull String r2, @NotNull List<String> r3, @NotNull List<String> r4, int r5, int r6, int r7, int r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "playingUsers");
        Intrinsics.checkNotNullParameter(r4, "team");
        this.gid = r2;
        this.playingUsers = r3;
        this.team = r4;
        this.totalCount = r5;
        this.winCount = r6;
        this.lossCount = r7;
        this.drawCount = r8;
        this.isExitFromGame = r9;
    }

    public final int getDrawCount() {
        return this.drawCount;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    public final int getLossCount() {
        return this.lossCount;
    }

    @NotNull
    public final List<String> getPlayingUsers() {
        return this.playingUsers;
    }

    @NotNull
    public final List<String> getTeam() {
        return this.team;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final int getWinCount() {
        return this.winCount;
    }

    public final boolean isExitFromGame() {
        return this.isExitFromGame;
    }

    public final void setDrawCount(int r1) {
        this.drawCount = r1;
    }

    public final void setExitFromGame(boolean r1) {
        this.isExitFromGame = r1;
    }

    public final void setLossCount(int r1) {
        this.lossCount = r1;
    }

    public final void setTotalCount(int r1) {
        this.totalCount = r1;
    }

    public final void setWinCount(int r1) {
        this.winCount = r1;
    }
}
