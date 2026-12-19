package com.duowan.sword.plugin.loop;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.PluginConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public class LoopPluginConfig extends PluginConfig {
    private long loopInterval;

    public LoopPluginConfig() {
        this.loopInterval = 15000;
    }

    public final long getLoopInterval() {
        return this.loopInterval;
    }

    public final void setLoopInterval(long r1) {
        this.loopInterval = r1;
    }
}
