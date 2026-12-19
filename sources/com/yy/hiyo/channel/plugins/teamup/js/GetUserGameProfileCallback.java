package com.yy.hiyo.channel.plugins.teamup.js;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@DontProguardClass
final class GetUserGameProfileCallback {

    @SerializedName("gameLogo")
    @NotNull
    private String gameLogo;

    @SerializedName("gangUpPlayer")
    @NotNull
    private String gangUpPlayer;

    public GetUserGameProfileCallback() {
        this.gangUpPlayer = "";
        this.gameLogo = "";
    }

    @NotNull
    public final String getGameLogo() {
        return this.gameLogo;
    }

    @NotNull
    public final String getGangUpPlayer() {
        return this.gangUpPlayer;
    }

    public final void setGameLogo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameLogo = r2;
    }

    public final void setGangUpPlayer(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gangUpPlayer = r2;
    }
}
