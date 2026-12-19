package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameSitDownCallback {

    @SerializedName("cid")
    @NotNull
    private String cid;

    @SerializedName("code")
    private long code;

    @SerializedName("index")
    private int index;

    public GameSitDownCallback() {
        this.code = -1;
        this.index = -1;
        this.cid = "";
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    public final long getCode() {
        return this.code;
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setCode(long r1) {
        this.code = r1;
    }

    public final void setIndex(int r1) {
        this.index = r1;
    }
}
