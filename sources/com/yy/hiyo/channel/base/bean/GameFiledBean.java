package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class GameFiledBean {

    @SerializedName("filed")
    @NotNull
    private String filed;

    @SerializedName("value")
    @NotNull
    private String value;

    public GameFiledBean() {
        this.filed = "";
        this.value = "";
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof GameFiledBean) == false) goto L12;
        GameFiledBean r4 = (GameFiledBean) r3;
        if (Intrinsics.c(r4.filed, this.filed) == true) goto L7;
    L9:
        return false;
    L7:
        if (Intrinsics.c(r4.value, this.value) == false) goto L9;
        return true;
    L12:
        return super.equals(r3);
    }

    @NotNull
    public final String getFiled() {
        return this.filed;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public final void setFiled(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.filed = r2;
    }

    public final void setValue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.value = r2;
    }
}
