package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class AdData {

    @SerializedName("adRefreshTime")
    private int adRefreshTime;

    @SerializedName("bannerId")
    private int bannerId;

    @SerializedName("blockGames")
    @NotNull
    private List<String> blockGames;

    @SerializedName("enable")
    private boolean enable;

    @SerializedName("exitWaitTime")
    private int exitWaitTime;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private String url;

    public AdData() {
        this.blockGames = new ArrayList();
        this.bannerId = -1;
        this.url = "";
        this.adRefreshTime = 5;
        this.exitWaitTime = 5;
    }

    public final int getAdRefreshTime() {
        return this.adRefreshTime;
    }

    public final int getBannerId() {
        return this.bannerId;
    }

    @NotNull
    public final List<String> getBlockGames() {
        return this.blockGames;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getExitWaitTime() {
        return this.exitWaitTime;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setAdRefreshTime(int r1) {
        this.adRefreshTime = r1;
    }

    public final void setBannerId(int r1) {
        this.bannerId = r1;
    }

    public final void setBlockGames(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.blockGames = r2;
    }

    public final void setEnable(boolean r1) {
        this.enable = r1;
    }

    public final void setExitWaitTime(int r1) {
        this.exitWaitTime = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }
}
