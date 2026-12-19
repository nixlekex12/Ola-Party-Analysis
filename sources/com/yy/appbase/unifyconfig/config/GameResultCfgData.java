package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class GameResultCfgData {

    @SerializedName("bannerConfig")
    @NotNull
    private List<ResultBannerBean> bannerConfig;

    @SerializedName("newUserForbidTime")
    private int newUserForbidTime;

    @DontProguardClass
    public static final class ResultBannerBean {

        @SerializedName("bannerId")
        private int bannerId;

        @SerializedName("bannerPos")
        private int bannerPos;

        @SerializedName("gameId")
        @NotNull
        private String gameId;

        public ResultBannerBean() {
            this.gameId = "";
            this.bannerId = -1;
        }

        public final int getBannerId() {
            return this.bannerId;
        }

        public final int getBannerPos() {
            return this.bannerPos;
        }

        @NotNull
        public final String getGameId() {
            return this.gameId;
        }

        public final void setBannerId(int r1) {
            this.bannerId = r1;
        }

        public final void setBannerPos(int r1) {
            this.bannerPos = r1;
        }

        public final void setGameId(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.gameId = r2;
        }
    }

    public GameResultCfgData() {
        this.bannerConfig = new ArrayList();
    }

    @NotNull
    public final List<ResultBannerBean> getBannerConfig() {
        return this.bannerConfig;
    }

    public final int getNewUserForbidTime() {
        return this.newUserForbidTime;
    }

    public final void setBannerConfig(@NotNull List<ResultBannerBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.bannerConfig = r2;
    }

    public final void setNewUserForbidTime(int r1) {
        this.newUserForbidTime = r1;
    }
}
