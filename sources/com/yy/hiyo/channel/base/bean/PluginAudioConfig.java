package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class PluginAudioConfig {

    @SerializedName("config")
    @Nullable
    private SceneAudioConfig config;

    @SerializedName("type")
    private int pluginmode;

    public PluginAudioConfig() {
    }

    @Nullable
    public final SceneAudioConfig getConfig() {
        return this.config;
    }

    public final int getPluginmode() {
        return this.pluginmode;
    }

    public final void setConfig(@Nullable SceneAudioConfig r1) {
        this.config = r1;
    }

    public final void setPluginmode(int r1) {
        this.pluginmode = r1;
    }
}
