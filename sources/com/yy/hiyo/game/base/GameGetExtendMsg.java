package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameGetExtendMsg {

    @SerializedName("extendKey")
    @NotNull
    private String extendKey;

    @SerializedName("extendMode")
    @NotNull
    private String extendMode;

    public GameGetExtendMsg() {
        this.extendKey = "";
        this.extendMode = "";
    }

    @NotNull
    public final String getExtendKey() {
        return this.extendKey;
    }

    @NotNull
    public final String getExtendMode() {
        return this.extendMode;
    }

    public final void setExtendKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extendKey = r2;
    }

    public final void setExtendMode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extendMode = r2;
    }
}
