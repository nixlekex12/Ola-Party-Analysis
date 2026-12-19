package com.yy.hiyo.coins.base;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class CoinActivityInfo {

    @SerializedName("activity_name")
    @NotNull
    private final String activityName;

    @SerializedName("icon_url")
    @NotNull
    private final String coverUrl;

    @SerializedName("game_id")
    @NotNull
    private final String gameId;

    @SerializedName("jump_url")
    @NotNull
    private final String jumpUrl;

    public CoinActivityInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "activityName");
        Intrinsics.checkNotNullParameter(r4, "coverUrl");
        Intrinsics.checkNotNullParameter(r5, "jumpUrl");
        this.gameId = r2;
        this.activityName = r3;
        this.coverUrl = r4;
        this.jumpUrl = r5;
    }

    public static /* synthetic */ CoinActivityInfo copy$default(CoinActivityInfo r0, String r1, String r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.gameId;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.activityName;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.coverUrl;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.jumpUrl;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.gameId;
    }

    @NotNull
    public final String component2() {
        return this.activityName;
    }

    @NotNull
    public final String component3() {
        return this.coverUrl;
    }

    @NotNull
    public final String component4() {
        return this.jumpUrl;
    }

    @NotNull
    public final CoinActivityInfo copy(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "activityName");
        Intrinsics.checkNotNullParameter(r4, "coverUrl");
        Intrinsics.checkNotNullParameter(r5, "jumpUrl");
        return new CoinActivityInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoinActivityInfo) == true) goto L8;
        return false;
    L8:
        CoinActivityInfo r6 = (CoinActivityInfo) r5;
        if (Intrinsics.c(this.gameId, r6.gameId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.activityName, r6.activityName) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.coverUrl, r6.coverUrl) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.jumpUrl, r6.jumpUrl) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String getActivityName() {
        return this.activityName;
    }

    @NotNull
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public int hashCode() {
        return (((((this.gameId.hashCode() * 31) + this.activityName.hashCode()) * 31) + this.coverUrl.hashCode()) * 31) + this.jumpUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "CoinActivityInfo(gameId=" + this.gameId + ", activityName=" + this.activityName + ", coverUrl=" + this.coverUrl + ", jumpUrl=" + this.jumpUrl + ')';
    }
}
