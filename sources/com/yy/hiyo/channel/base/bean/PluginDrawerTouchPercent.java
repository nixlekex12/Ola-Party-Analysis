package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class PluginDrawerTouchPercent {

    @SerializedName("percent")
    private float percent;

    @SerializedName("type")
    private int pluginmode;

    public PluginDrawerTouchPercent() {
    }

    public final float getPercent() {
        return this.percent;
    }

    public final int getPluginmode() {
        return this.pluginmode;
    }

    public final void setPercent(float r1) {
        this.percent = r1;
    }

    public final void setPluginmode(int r1) {
        this.pluginmode = r1;
    }
}
