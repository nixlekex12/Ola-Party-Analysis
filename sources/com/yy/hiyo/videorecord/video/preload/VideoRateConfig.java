package com.yy.hiyo.videorecord.video.preload;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class VideoRateConfig {

    @SerializedName("H264")
    @Nullable
    private List<a> rateListH264;

    @SerializedName("H265")
    @Nullable
    private List<a> rateListH265;

    public VideoRateConfig() {
    }

    @Nullable
    public final List<a> getRateListH264() {
        return this.rateListH264;
    }

    @Nullable
    public final List<a> getRateListH265() {
        return this.rateListH265;
    }

    public final void setRateListH264(@Nullable List<a> r1) {
        this.rateListH264 = r1;
    }

    public final void setRateListH265(@Nullable List<a> r1) {
        this.rateListH265 = r1;
    }
}
