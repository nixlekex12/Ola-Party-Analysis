package com.yy.hiyo.game.base.config;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GamePublicData {

    @SerializedName("c_session")
    private final int sessionCount;

    public GamePublicData(int r1) {
        this.sessionCount = r1;
    }

    public static /* synthetic */ GamePublicData copy$default(GamePublicData r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.sessionCount;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.sessionCount;
    }

    @NotNull
    public final GamePublicData copy(int r2) {
        return new GamePublicData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof GamePublicData) == true) goto L9;
        return false;
    L9:
        if (this.sessionCount == ((GamePublicData) r4).sessionCount) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public int hashCode() {
        return this.sessionCount;
    }

    @NotNull
    public String toString() {
        return "GamePublicData(sessionCount=" + this.sessionCount + ')';
    }
}
