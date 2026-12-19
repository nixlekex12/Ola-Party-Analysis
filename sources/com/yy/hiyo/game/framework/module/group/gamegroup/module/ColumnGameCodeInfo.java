package com.yy.hiyo.game.framework.module.group.gamegroup.module;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
final class ColumnGameCodeInfo {

    @SerializedName("enable")
    private final boolean enable;

    @SerializedName("game_id")
    @NotNull
    private final String gameId;

    @SerializedName("game_version")
    @NotNull
    private final String gameVersion;

    @SerializedName("uri")
    @NotNull
    private final String uri;

    public ColumnGameCodeInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "gameVersion");
        Intrinsics.checkNotNullParameter(r4, "uri");
        this.gameId = r2;
        this.gameVersion = r3;
        this.uri = r4;
        this.enable = r5;
    }

    public /* synthetic */ ColumnGameCodeInfo(String r2, String r3, String r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4, r5);
    }

    public static /* synthetic */ ColumnGameCodeInfo copy$default(ColumnGameCodeInfo r0, String r1, String r2, String r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.gameId;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.gameVersion;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.uri;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.enable;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.gameId;
    }

    @NotNull
    public final String component2() {
        return this.gameVersion;
    }

    @NotNull
    public final String component3() {
        return this.uri;
    }

    public final boolean component4() {
        return this.enable;
    }

    @NotNull
    public final ColumnGameCodeInfo copy(@NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r3, "gameVersion");
        Intrinsics.checkNotNullParameter(r4, "uri");
        return new ColumnGameCodeInfo(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ColumnGameCodeInfo) == true) goto L8;
        return false;
    L8:
        ColumnGameCodeInfo r6 = (ColumnGameCodeInfo) r5;
        if (Intrinsics.c(this.gameId, r6.gameId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.gameVersion, r6.gameVersion) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.uri, r6.uri) == true) goto L18;
        return false;
    L18:
        if (this.enable == r6.enable) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getGameVersion() {
        return this.gameVersion;
    }

    @NotNull
    public final String getUri() {
        return this.uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = ((((this.gameId.hashCode() * 31) + this.gameVersion.hashCode()) * 31) + this.uri.hashCode()) * 31;
        boolean r1 = this.enable;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "ColumnGameCodeInfo(gameId=" + this.gameId + ", gameVersion=" + this.gameVersion + ", uri=" + this.uri + ", enable=" + this.enable + ')';
    }
}
