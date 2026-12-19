package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
final class UriUrlEnableHolder {

    @SerializedName("enable")
    @Nullable
    private Boolean enable;

    @SerializedName("uri")
    @Nullable
    private String uri;

    public UriUrlEnableHolder() {
        this.enable = Boolean.FALSE;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getUri() {
        return this.uri;
    }

    public final void setEnable(@Nullable Boolean r1) {
        this.enable = r1;
    }

    public final void setUri(@Nullable String r1) {
        this.uri = r1;
    }
}
