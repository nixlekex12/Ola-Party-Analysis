package com.duowan.sword.plugin.basicPerf;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.loop.LoopPluginConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public final class BasicPerfConfig extends LoopPluginConfig {
    private boolean enableInLowPhone;
    private int fdThreshold;
    private int maxOverThresholdCount;
    private boolean needThresholdGap;
    private int threadThreshold;

    public BasicPerfConfig() {
        this.fdThreshold = 1000;
        this.threadThreshold = PluginConstants.a.a();
        this.maxOverThresholdCount = 3;
    }

    public final boolean getEnableInLowPhone() {
        return this.enableInLowPhone;
    }

    public final int getFdThreshold() {
        return this.fdThreshold;
    }

    public final int getMaxOverThresholdCount() {
        return this.maxOverThresholdCount;
    }

    public final boolean getNeedThresholdGap() {
        return this.needThresholdGap;
    }

    public final int getThreadThreshold() {
        return this.threadThreshold;
    }

    public final void setEnableInLowPhone(boolean r1) {
        this.enableInLowPhone = r1;
    }

    public final void setFdThreshold(int r1) {
        this.fdThreshold = r1;
    }

    public final void setMaxOverThresholdCount(int r1) {
        this.maxOverThresholdCount = r1;
    }

    public final void setNeedThresholdGap(boolean r1) {
        this.needThresholdGap = r1;
    }

    public final void setThreadThreshold(int r1) {
        this.threadThreshold = r1;
    }
}
