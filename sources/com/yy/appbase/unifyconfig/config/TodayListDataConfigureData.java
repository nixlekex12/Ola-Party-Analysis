package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class TodayListDataConfigureData {

    @SerializedName("channel_recommend")
    @NotNull
    private TodayChannelRecommendConfig channelRecommend;

    public TodayListDataConfigureData(@NotNull TodayChannelRecommendConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "channelRecommend");
        this.channelRecommend = r2;
    }

    @NotNull
    public final TodayChannelRecommendConfig getChannelRecommend() {
        return this.channelRecommend;
    }

    public final void setChannelRecommend(@NotNull TodayChannelRecommendConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelRecommend = r2;
    }
}
