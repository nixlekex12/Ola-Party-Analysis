package com.yy.hiyo.channel.base.bean.plugins;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class ExtRadioData {

    @SerializedName("is_ktv_open")
    private boolean isKtvOpen;

    @SerializedName("is_video_open")
    private boolean isVideoOpen;

    public ExtRadioData() {
    }

    public final boolean isKtvOpen() {
        return this.isKtvOpen;
    }

    public final boolean isVideoOpen() {
        return this.isVideoOpen;
    }

    public final void setKtvOpen(boolean r1) {
        this.isKtvOpen = r1;
    }

    public final void setVideoOpen(boolean r1) {
        this.isVideoOpen = r1;
    }
}
