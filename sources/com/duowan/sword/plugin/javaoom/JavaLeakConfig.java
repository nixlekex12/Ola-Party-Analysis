package com.duowan.sword.plugin.javaoom;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.loop.LoopPluginConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public final class JavaLeakConfig extends LoopPluginConfig {
    private int analysisMaxTimesPerVersion;
    private final long bgScanIntervalMillis;
    private float deviceMemoryThreshold;
    private boolean enableHprofDumpAnalysis;
    private int fdThreshold;
    private int forceDumpJavaHeapDeltaThreshold;
    private float forceDumpJavaHeapMaxThreshold;
    private float heapThreshold;
    private final boolean keepHprof;
    private int maxOverThresholdCount;
    private final int maxRedetectTimes;
    private final long scanIntervalMillis;
    private int threadThreshold;
    private int vssSizeThreshold;

    public JavaLeakConfig() {
        this.analysisMaxTimesPerVersion = 5;
        PluginConstants r0 = PluginConstants.a;
        this.heapThreshold = r0.c();
        this.vssSizeThreshold = 3650000;
        this.fdThreshold = 1000;
        this.threadThreshold = r0.d();
        this.deviceMemoryThreshold = 0.05f;
        this.forceDumpJavaHeapMaxThreshold = 0.9f;
        this.forceDumpJavaHeapDeltaThreshold = 350000;
        this.maxOverThresholdCount = 3;
        this.enableHprofDumpAnalysis = true;
        this.scanIntervalMillis = r0.a();
        this.bgScanIntervalMillis = r0.b();
        this.maxRedetectTimes = 10;
    }

    public final int getAnalysisMaxTimesPerVersion() {
        return this.analysisMaxTimesPerVersion;
    }

    public final long getBgScanIntervalMillis() {
        return this.bgScanIntervalMillis;
    }

    public final float getDeviceMemoryThreshold() {
        return this.deviceMemoryThreshold;
    }

    public final boolean getEnableHprofDumpAnalysis() {
        return this.enableHprofDumpAnalysis;
    }

    public final int getFdThreshold() {
        return this.fdThreshold;
    }

    public final int getForceDumpJavaHeapDeltaThreshold() {
        return this.forceDumpJavaHeapDeltaThreshold;
    }

    public final float getForceDumpJavaHeapMaxThreshold() {
        return this.forceDumpJavaHeapMaxThreshold;
    }

    public final float getHeapThreshold() {
        return this.heapThreshold;
    }

    public final boolean getKeepHprof() {
        return this.keepHprof;
    }

    public final int getMaxOverThresholdCount() {
        return this.maxOverThresholdCount;
    }

    public final int getMaxRedetectTimes() {
        return this.maxRedetectTimes;
    }

    public final long getScanIntervalMillis() {
        return this.scanIntervalMillis;
    }

    public final int getThreadThreshold() {
        return this.threadThreshold;
    }

    public final int getVssSizeThreshold() {
        return this.vssSizeThreshold;
    }

    public final void setAnalysisMaxTimesPerVersion(int r1) {
        this.analysisMaxTimesPerVersion = r1;
    }

    public final void setDeviceMemoryThreshold(float r1) {
        this.deviceMemoryThreshold = r1;
    }

    public final void setEnableHprofDumpAnalysis(boolean r1) {
        this.enableHprofDumpAnalysis = r1;
    }

    public final void setFdThreshold(int r1) {
        this.fdThreshold = r1;
    }

    public final void setForceDumpJavaHeapDeltaThreshold(int r1) {
        this.forceDumpJavaHeapDeltaThreshold = r1;
    }

    public final void setForceDumpJavaHeapMaxThreshold(float r1) {
        this.forceDumpJavaHeapMaxThreshold = r1;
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

    public final void setVssSizeThreshold(int r1) {
        this.vssSizeThreshold = r1;
    }
}
