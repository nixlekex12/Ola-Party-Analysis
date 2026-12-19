package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameType {

    @NotNull
    private final String gameType;

    /* JADX WARN: Multi-variable type inference failed */
    public GameType() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GameType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameType");
        this.gameType = r2;
    }

    public /* synthetic */ GameType(String r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        this(r1);
    }

    public static /* synthetic */ GameType copy$default(GameType r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.gameType;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final String component1() {
        return this.gameType;
    }

    @NotNull
    public final GameType copy(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameType");
        return new GameType(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GameType) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.gameType, ((GameType) r4).gameType) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final String getGameType() {
        return this.gameType;
    }

    public int hashCode() {
        return this.gameType.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameType(gameType=" + this.gameType + ')';
    }
}
