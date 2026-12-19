package com.duowan.sword.plugin.monitor.base;

import com.duowan.sword.plugin.loop.LoopPluginConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class MonitorBaseConfig extends LoopPluginConfig {
    private int fdThreshold;
    private float heapNormalThreshold;
    private float heapThreshold;
    private int maxOverThresholdCount;
    private int threadThreshold;
    private boolean traceOOM;

    public MonitorBaseConfig() {
        MonitorConstants r0 = MonitorConstants.a;
        this.heapThreshold = r0.a();
        this.heapNormalThreshold = r0.b();
        this.fdThreshold = 1000;
        this.threadThreshold = r0.c();
        this.maxOverThresholdCount = 3;
    }

    public final int getFdThreshold() {
        return this.fdThreshold;
    }

    public final float getHeapNormalThreshold() {
        return this.heapNormalThreshold;
    }

    public final float getHeapThreshold() {
        return this.heapThreshold;
    }

    public final int getMaxOverThresholdCount() {
        return this.maxOverThresholdCount;
    }

    public final int getThreadThreshold() {
        return this.threadThreshold;
    }

    public final boolean getTraceOOM() {
        return this.traceOOM;
    }

    public final void setFdThreshold(int r1) {
        this.fdThreshold = r1;
    }

    public final void setHeapNormalThreshold(float r1) {
        this.heapNormalThreshold = r1;
    }

    public final void setHeapThreshold(float r1) {
        this.heapThreshold = r1;
    }

    public final void setMaxOverThresholdCount(int r1) {
        this.maxOverThresholdCount = r1;
    }

    public final void setThreadThreshold(int r1) {
        this.threadThreshold = r1;
    }

    public final void setTraceOOM(boolean r1) {
        this.traceOOM = r1;
    }
}
