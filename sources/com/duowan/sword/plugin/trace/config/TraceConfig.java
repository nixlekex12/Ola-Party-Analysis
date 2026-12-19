package com.duowan.sword.plugin.trace.config;

import com.duowan.sword.plugin.KeepNotProguard;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.utils.i;
import com.facebook.ads.AdError;
import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
public class TraceConfig extends PluginConfig {
    private boolean FPSEnable;
    private boolean appMethodBeatEnable;
    private int dropFrameThreshold;
    private int evilThresholdMs;
    private boolean fetchDeviceInfo;
    private int frozenThreshold;
    private int highThreshold;
    private int idleHandlerLagThreshold;
    private boolean idleHandlerTraceEnable;
    private boolean isEnableInLowDevice;
    private int maxDelaySecond;
    private int maxSampleThreshold;
    private boolean methodTraceEnable;
    private int middleThreshold;
    private int minDelaySecond;
    private int normalThreshold;

    @Deprecated
    private boolean pauseEnable;

    @Deprecated
    private int pauseInterval;
    private boolean skipFirstFrame;
    private int timeSliceMs;

    public TraceConfig() {
        this.pauseEnable = true;
        this.fetchDeviceInfo = true;
        this.maxSampleThreshold = 100;
        this.idleHandlerLagThreshold = AdError.SERVER_ERROR_CODE;
    }

    public int getDropFrameThreshold() {
        int r0 = i.f("machine_multiple", 1);
        return this.dropFrameThreshold * r0;
    }

    public int getEvilThresholdMs() {
        int r0 = i.f("machine_multiple", 1);
        int r1 = this.evilThresholdMs;
        if (r1 > 0) goto L7;
        return r0 * 700;
    L7:
        return r1 * r0;
    }

    public int getFrozenThreshold() {
        int r0 = this.frozenThreshold;
        if (r0 > 0) goto L6;
        return 42;
    L6:
        return r0;
    }

    public int getHighThreshold() {
        int r0 = this.highThreshold;
        if (r0 > 0) goto L6;
        return 24;
    L6:
        return r0;
    }

    public int getIdleHandlerLagThreshold() {
        return this.idleHandlerLagThreshold;
    }

    public int getMaxDelaySecond() {
        int r0 = this.maxDelaySecond;
        if (r0 > 0) goto L6;
        return 600;
    L6:
        return r0;
    }

    public int getMaxSampleThreshold() {
        return this.maxSampleThreshold;
    }

    public int getMiddleThreshold() {
        int r0 = this.middleThreshold;
        if (r0 > 0) goto L6;
        return 9;
    L6:
        return r0;
    }

    public int getMinDelaySecond() {
        int r0 = this.minDelaySecond;
        if (r0 > 0) goto L6;
        return 10;
    L6:
        return r0;
    }

    public int getNormalThreshold() {
        int r0 = this.normalThreshold;
        if (r0 > 0) goto L6;
        return 3;
    L6:
        return r0;
    }

    public int getPauseInterval() {
        int r0 = this.pauseInterval;
        if (r0 > 0) goto L6;
        return 120000;
    L6:
        return r0;
    }

    public int getTimeSliceMs() {
        int r0 = this.timeSliceMs;
        if (r0 > 0) goto L6;
        return HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    L6:
        return r0;
    }

    public boolean isAppMethodBeatEnable() {
        return this.appMethodBeatEnable;
    }

    public boolean isEnableInLowDevice() {
        return this.isEnableInLowDevice;
    }

    public boolean isEvilMethodTraceEnable() {
        return this.methodTraceEnable;
    }

    public boolean isFPSEnable() {
        return this.FPSEnable;
    }

    public boolean isFetchDeviceInfo() {
        return this.fetchDeviceInfo;
    }

    public boolean isIdleHandlerTraceEnable() {
        return this.idleHandlerTraceEnable;
    }

    public boolean isMethodTraceEnable() {
        return this.methodTraceEnable;
    }

    public boolean isPauseEnable() {
        return this.pauseEnable;
    }

    public boolean isSkipFirstFrame() {
        return this.skipFirstFrame;
    }

    public void setAppMethodBeatEnable(boolean r1) {
        this.appMethodBeatEnable = r1;
    }

    public void setDropFrameThreshold(int r1) {
        this.dropFrameThreshold = r1;
    }

    public void setEnableInLowDevice(boolean r1) {
        this.isEnableInLowDevice = r1;
    }

    public void setEvilThresholdMs(int r1) {
        this.evilThresholdMs = r1;
    }

    public void setFPSEnable(boolean r1) {
        this.FPSEnable = r1;
    }

    public void setFetchDeviceInfo(boolean r1) {
        this.fetchDeviceInfo = r1;
    }

    public void setFrozenThreshold(int r1) {
        this.frozenThreshold = r1;
    }

    public void setHighThreshold(int r1) {
        this.highThreshold = r1;
    }

    public void setIdleHandlerLagThreshold(int r1) {
        this.idleHandlerLagThreshold = r1;
    }

    public void setIdleHandlerTraceEnable(boolean r1) {
        this.idleHandlerTraceEnable = r1;
    }

    public void setMaxDelaySecond(int r1) {
        this.maxDelaySecond = r1;
    }

    public void setMaxSampleThreshold(int r1) {
        this.maxSampleThreshold = r1;
    }

    public void setMethodTraceEnable(boolean r1) {
        this.methodTraceEnable = r1;
    }

    public void setMiddleThreshold(int r1) {
        this.middleThreshold = r1;
    }

    public void setMinDelaySecond(int r1) {
        this.minDelaySecond = r1;
    }

    public void setNormalThreshold(int r1) {
        this.normalThreshold = r1;
    }

    public void setPauseEnable(boolean r1) {
        this.pauseEnable = r1;
    }

    public void setPauseInterval(int r1) {
        this.pauseInterval = r1;
    }

    public void setSkipFirstFrame(boolean r1) {
        this.skipFirstFrame = r1;
    }

    public void setTimeSliceMs(int r1) {
        this.timeSliceMs = r1;
    }

    public String toString() {
        return " \n# TraceConfig\n* isFPSEnable:\t" + this.FPSEnable + "\n* appMethodBeatEnable:\t" + this.appMethodBeatEnable + "\n* evilThresholdMs:\t" + this.evilThresholdMs + "\n* timeSliceMs:\t" + this.timeSliceMs + "\n* frozenThreshold:\t" + this.frozenThreshold + "\n* highThreshold:\t" + this.highThreshold + "\n* middleThreshold:\t" + this.middleThreshold + "\n* normalThreshold:\t" + this.normalThreshold + "\n* methodTraceEnable:\t" + this.methodTraceEnable + "\n* fetchDeviceInfo:\t" + this.fetchDeviceInfo + "\n* maxSampleThreshold:\t" + this.maxSampleThreshold + "\n* minDelaySecond:\t" + this.minDelaySecond + "\n* maxDelaySecond:\t" + this.maxDelaySecond + "\n";
    }
}
