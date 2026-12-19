package com.inmobi.adquality.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class AdQualityControl {

    @Nullable
    private String beacon;
    private boolean enableSdkAdQuality;
    private float screenshotDelayInSeconds;
    private boolean takeScreenshot;

    public AdQualityControl() {
    }

    @Nullable
    public final String getBeacon() {
        return this.beacon;
    }

    public final boolean getEnableSdkAdQuality() {
        return this.enableSdkAdQuality;
    }

    public final float getScreenshotDelayInSeconds() {
        return this.screenshotDelayInSeconds;
    }

    public final boolean getTakeScreenshot() {
        return this.takeScreenshot;
    }

    public final void setBeacon(@Nullable String r1) {
        this.beacon = r1;
    }

    public final void setEnableSdkAdQuality(boolean r1) {
        this.enableSdkAdQuality = r1;
    }

    public final void setScreenshotDelayInSeconds(float r1) {
        this.screenshotDelayInSeconds = r1;
    }

    public final void setTakeScreenshot(boolean r1) {
        this.takeScreenshot = r1;
    }
}
