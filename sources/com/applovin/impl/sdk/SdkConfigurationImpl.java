package com.applovin.impl.sdk;

import androidx.annotation.Nullable;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkConfiguration;
import java.util.List;
import lombok.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class SdkConfigurationImpl implements AppLovinSdkConfiguration {
    private final List a;
    private final k b;

    public SdkConfigurationImpl(@Nullable List<String> r1, k r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public AppLovinSdkConfiguration.ConsentDialogState getConsentDialogState() {
        String r0 = this.b.g0().getExtraParameters().get("consent_dialog_state");
        if (StringUtils.isValidString(r0) == true) goto L7;
        r0 = (String) this.b.a(oj.s6);
    L7:
        if ("applies".equalsIgnoreCase(r0) == false) goto L11;
        return AppLovinSdkConfiguration.ConsentDialogState.APPLIES;
    L11:
        if ("does_not_apply".equalsIgnoreCase(r0) == false) goto L15;
        return AppLovinSdkConfiguration.ConsentDialogState.DOES_NOT_APPLY;
    L15:
        return AppLovinSdkConfiguration.ConsentDialogState.UNKNOWN;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public AppLovinSdkConfiguration.ConsentFlowUserGeography getConsentFlowUserGeography() {
        String r0 = (String) this.b.a(oj.s6);
        if ("applies".equalsIgnoreCase(r0) == false) goto L7;
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
    L7:
        if ("does_not_apply".equalsIgnoreCase(r0) == false) goto L11;
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
    L11:
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public String getCountryCode() {
        return (String) this.b.a(oj.t6);
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    @Nullable
    public List<String> getEnabledAmazonAdUnitIds() {
        return this.a;
    }

    @Override // com.applovin.sdk.AppLovinSdkConfiguration
    public boolean isTestModeEnabled() {
        return this.b.n0().c();
    }

    @NonNull
    public String toString() {
        return "AppLovinSdkConfiguration{, countryCode=" + getCountryCode() + ", enabledAmazonAdUnitIds=" + getEnabledAmazonAdUnitIds() + ", testModeEnabled=" + isTestModeEnabled() + '}';
    }
}
