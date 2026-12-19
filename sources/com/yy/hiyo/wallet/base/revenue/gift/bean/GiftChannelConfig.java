package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class GiftChannelConfig {
    private final int channelType;

    @Nullable
    private final String gameId;

    @NotNull
    private final String pluginId;

    @NotNull
    private final String sceneId;

    public GiftChannelConfig(@NotNull String r2, @NotNull String r3, @Nullable String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "pluginId");
        Intrinsics.checkNotNullParameter(r3, "sceneId");
        this.pluginId = r2;
        this.sceneId = r3;
        this.gameId = r4;
        this.channelType = r5;
    }

    public static /* synthetic */ GiftChannelConfig copy$default(GiftChannelConfig r0, String r1, String r2, String r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.pluginId;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.sceneId;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.gameId;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.channelType;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final String component1() {
        return this.pluginId;
    }

    @NotNull
    public final String component2() {
        return this.sceneId;
    }

    @Nullable
    public final String component3() {
        return this.gameId;
    }

    public final int component4() {
        return this.channelType;
    }

    @NotNull
    public final GiftChannelConfig copy(@NotNull String r2, @NotNull String r3, @Nullable String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "pluginId");
        Intrinsics.checkNotNullParameter(r3, "sceneId");
        return new GiftChannelConfig(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftChannelConfig) == true) goto L8;
        return false;
    L8:
        GiftChannelConfig r6 = (GiftChannelConfig) r5;
        if (Intrinsics.c(this.pluginId, r6.pluginId) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.sceneId, r6.sceneId) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.gameId, r6.gameId) == true) goto L18;
        return false;
    L18:
        if (this.channelType == r6.channelType) goto L20;
        return false;
    L20:
        return true;
    }

    public final int getChannelType() {
        return this.channelType;
    }

    @Nullable
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getPluginId() {
        return this.pluginId;
    }

    @NotNull
    public final String getSceneId() {
        return this.sceneId;
    }

    public int hashCode() {
        int r0 = ((this.pluginId.hashCode() * 31) + this.sceneId.hashCode()) * 31;
        String r1 = this.gameId;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + this.channelType;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "GiftChannelConfig(pluginId=" + this.pluginId + ", sceneId=" + this.sceneId + ", gameId=" + this.gameId + ", channelType=" + this.channelType + ')';
    }
}
