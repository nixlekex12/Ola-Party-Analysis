package com.yy.hiyo.game.base;

import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class SimpleGameResultBean {

    @NotNull
    private final String gameId;

    @NotNull
    private final GameContextDef$JoinFrom playFrom;

    @NotNull
    private final GameDef.GameResult result;

    public SimpleGameResultBean(@NotNull GameDef.GameResult r2, @NotNull String r3, @NotNull GameContextDef$JoinFrom r4) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "playFrom");
        this.result = r2;
        this.gameId = r3;
        this.playFrom = r4;
    }

    public static /* synthetic */ SimpleGameResultBean copy$default(SimpleGameResultBean r0, GameDef.GameResult r1, String r2, GameContextDef$JoinFrom r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.result;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.gameId;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.playFrom;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final GameDef.GameResult component1() {
        return this.result;
    }

    @NotNull
    public final String component2() {
        return this.gameId;
    }

    @NotNull
    public final GameContextDef$JoinFrom component3() {
        return this.playFrom;
    }

    @NotNull
    public final SimpleGameResultBean copy(@NotNull GameDef.GameResult r2, @NotNull String r3, @NotNull GameContextDef$JoinFrom r4) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "playFrom");
        return new SimpleGameResultBean(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof SimpleGameResultBean) == true) goto L8;
        return false;
    L8:
        SimpleGameResultBean r6 = (SimpleGameResultBean) r5;
        if (this.result == r6.result) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.gameId, r6.gameId) == true) goto L15;
        return false;
    L15:
        if (this.playFrom == r6.playFrom) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final GameContextDef$JoinFrom getPlayFrom() {
        return this.playFrom;
    }

    @NotNull
    public final GameDef.GameResult getResult() {
        return this.result;
    }

    public int hashCode() {
        return (((this.result.hashCode() * 31) + this.gameId.hashCode()) * 31) + this.playFrom.hashCode();
    }

    @NotNull
    public String toString() {
        return "SimpleGameResultBean(result=" + this.result + ", gameId=" + this.gameId + ", playFrom=" + this.playFrom + ')';
    }
}
