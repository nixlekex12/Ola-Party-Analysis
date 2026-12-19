package com.duowan.hiyo.dress.base.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public class FurnitureBase extends com.yy.base.event.kvo.e {

    @SerializedName("id")
    private final long id;

    @SerializedName("themeId")
    @NotNull
    private String themeId;

    @SerializedName("type")
    private final int type;

    public FurnitureBase(long r1, int r3) {
        this.id = r1;
        this.type = r3;
        this.themeId = "";
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getThemeId() {
        return this.themeId;
    }

    public final int getType() {
        return this.type;
    }

    public final void setThemeId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.themeId = r2;
    }
}
