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
public final class GameMatchAdData {

    @SerializedName("bannerId")
    private int bannerId;

    @SerializedName("bannerPos")
    private int bannerPos;

    @SerializedName("blockGames")
    @NotNull
    private List<String> blockGames;

    @SerializedName("enable")
    private boolean enable;

    @SerializedName("newUserForbidTime")
    private int newUserForbidTime;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private String url;

    public GameMatchAdData() {
        this.blockGames = new ArrayList();
        this.bannerId = -1;
        this.url = "";
    }

    public final int getBannerId() {
        return this.bannerId;
    }

    public final int getBannerPos() {
        return this.bannerPos;
    }

    @NotNull
    public final List<String> getBlockGames() {
        return this.blockGames;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getNewUserForbidTime() {
        return this.newUserForbidTime;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setBannerId(int r1) {
        this.bannerId = r1;
    }

    public final void setBannerPos(int r1) {
        this.bannerPos = r1;
    }

    public final void setBlockGames(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.blockGames = r2;
    }

    public final void setEnable(boolean r1) {
        this.enable = r1;
    }

    public final void setNewUserForbidTime(int r1) {
        this.newUserForbidTime = r1;
    }

    public final void setUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.url = r2;
    }
}
