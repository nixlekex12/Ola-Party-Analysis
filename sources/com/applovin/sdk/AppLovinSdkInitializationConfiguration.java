package com.applovin.sdk;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinSdkInitializationConfiguration {

    public interface Builder {
        AppLovinSdkInitializationConfiguration build();

        List<String> getAdUnitIds();

        @Nullable
        String getMediationProvider();

        @Nullable
        String getPluginVersion();

        String getSdkKey();

        @Nullable
        AppLovinTargetingData getTargetingData();

        List<String> getTestDeviceAdvertisingIds();

        @Nullable
        AppLovinUserSegment getUserSegment();

        boolean isExceptionHandlerEnabled();

        Builder setAdUnitIds(List<String> r1);

        Builder setExceptionHandlerEnabled(boolean r1);

        Builder setMediationProvider(@Nullable String r1);

        Builder setPluginVersion(@Nullable String r1);

        Builder setTargetingData(@Nullable AppLovinTargetingData r1);

        Builder setTestDeviceAdvertisingIds(List<String> r1);

        Builder setUserSegment(@Nullable AppLovinUserSegment r1);
    }

    List<String> getAdUnitIds();

    @Nullable
    String getMediationProvider();

    @Nullable
    String getPluginVersion();

    @Nullable
    String getSdkKey();

    @Nullable
    AppLovinTargetingData getTargetingData();

    List<String> getTestDeviceAdvertisingIds();

    @Nullable
    AppLovinUserSegment getUserSegment();

    boolean isExceptionHandlerEnabled();
}
