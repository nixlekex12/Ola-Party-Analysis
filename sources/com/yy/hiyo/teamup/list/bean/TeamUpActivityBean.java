package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TeamUpActivityBean extends com.yy.base.event.kvo.e {

    @NotNull
    private String btnTex;
    private boolean hasSign;

    @NotNull
    private String iconUrl;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String title;

    public TeamUpActivityBean() {
        this.iconUrl = "";
        this.jumpUrl = "";
        this.title = "";
        this.btnTex = "";
    }

    @NotNull
    public final String getBtnTex() {
        return this.btnTex;
    }

    public final boolean getHasSign() {
        return this.hasSign;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setBtnTex(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.btnTex = r2;
    }

    public final void setHasSign(boolean r1) {
        this.hasSign = r1;
    }

    public final void setIconUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.iconUrl = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.title = r2;
    }
}
