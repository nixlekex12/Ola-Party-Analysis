package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class VirtualRoomViewBean {

    @SerializedName("id")
    @NotNull
    private String id;

    @SerializedName("visible")
    private boolean visible;

    public VirtualRoomViewBean() {
        this.id = "";
        this.visible = true;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }

    public final void setVisible(boolean r1) {
        this.visible = r1;
    }
}
