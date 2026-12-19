package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class RoomGameMatchMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String iconUrl;

    @NotNull
    private String showTips;

    public RoomGameMatchMsg() {
        this.showTips = "";
        this.iconUrl = "";
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @NotNull
    public final String getShowTips() {
        return this.showTips;
    }

    public final void setIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.iconUrl = r2;
    }

    public final void setShowTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.showTips = r2;
    }
}
