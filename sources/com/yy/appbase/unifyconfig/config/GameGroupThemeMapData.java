package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GameGroupThemeMapData {

    @SerializedName("first_theme_id")
    private int firstThemeId;

    @SerializedName("game_id")
    @NotNull
    private String gameId;

    @SerializedName("second_theme_id")
    private int secondThemeId;

    public GameGroupThemeMapData() {
        this.gameId = "";
    }

    public final int getFirstThemeId() {
        return this.firstThemeId;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    public final int getSecondThemeId() {
        return this.secondThemeId;
    }

    public final boolean isValid() {
        if (this.gameId.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
    L12:
        return false;
    L8:
        if (this.firstThemeId == 0) goto L12;
        if (this.secondThemeId == 0) goto L12;
        return true;
    L5:
        r0 = false;
        goto L6
    }

    public final void setFirstThemeId(int r1) {
        this.firstThemeId = r1;
    }

    public final void setGameId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gameId = r2;
    }

    public final void setSecondThemeId(int r1) {
        this.secondThemeId = r1;
    }
}
