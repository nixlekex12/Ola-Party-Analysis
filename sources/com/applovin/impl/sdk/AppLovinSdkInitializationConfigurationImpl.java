package com.applovin.impl.sdk;

import android.content.Context;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinTargetingData;
import com.applovin.sdk.AppLovinUserSegment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkInitializationConfigurationImpl implements AppLovinSdkInitializationConfiguration {
    private final String a;
    private final String b;
    private final String c;
    private final AppLovinUserSegment d;
    private final AppLovinTargetingData e;
    private final List f;
    private final List g;
    private final boolean h;

    public static class BuilderImpl implements AppLovinSdkInitializationConfiguration.Builder {
        private String a;
        private String b;
        private String c;
        private AppLovinUserSegment d;
        private AppLovinTargetingData e;
        private List f;
        private List g;
        private boolean h;

        public BuilderImpl(String r2, Context r3) {
            this.f = Collections.emptyList();
            this.g = Collections.emptyList();
            this.h = true;
            this.a = r2;
            t.e("AppLovinSdkInitializationConfiguration", "Initializing with key: " + r2);
        }

        static /* synthetic */ String a(BuilderImpl r0) {
            return r0.a;
        }

        static /* synthetic */ String b(BuilderImpl r0) {
            return r0.b;
        }

        static /* synthetic */ String c(BuilderImpl r0) {
            return r0.c;
        }

        static /* synthetic */ AppLovinUserSegment d(BuilderImpl r0) {
            return r0.d;
        }

        static /* synthetic */ AppLovinTargetingData e(BuilderImpl r0) {
            return r0.e;
        }

        static /* synthetic */ List f(BuilderImpl r0) {
            return r0.f;
        }

        static /* synthetic */ List g(BuilderImpl r0) {
            return r0.g;
        }

        static /* synthetic */ boolean h(BuilderImpl r0) {
            return r0.h;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration build() {
            return new AppLovinSdkInitializationConfigurationImpl(this, null);
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public List<String> getAdUnitIds() {
            return this.g;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        @Nullable
        public String getMediationProvider() {
            return this.b;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        @Nullable
        public String getPluginVersion() {
            return this.c;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public String getSdkKey() {
            return this.a;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        @Nullable
        public AppLovinTargetingData getTargetingData() {
            return this.e;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public List<String> getTestDeviceAdvertisingIds() {
            return this.f;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        @Nullable
        public AppLovinUserSegment getUserSegment() {
            return this.d;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public boolean isExceptionHandlerEnabled() {
            return this.h;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setAdUnitIds(List<String> r6) {
            t.e("AppLovinSdkInitializationConfiguration", "setAdUnitIds(adUnitIds=" + r6 + ")");
            if (r6 != null) goto L5;
            return this;
        L5:
            ArrayList r0 = new ArrayList(r6.size());
            Iterator<String> r7 = r6.iterator();
        L7:
            if (r7.hasNext() == false) goto L16;
            String r2 = r7.next();
            if (StringUtils.isValidString(r2) == false) goto L7;
            if (r2.length() <= 0) goto L7;
            if (r2.length() == 16) goto L14;
            t.h("AppLovinSdkInitializationConfiguration", "Unable to set initialization ad unit id (" + r2 + ") - please make sure it is in the format of XXXXXXXXXXXXXXXX");
            goto L7
        L14:
            r0.add(r2);
            goto L7
        L16:
            this.g = r0;
            return this;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setExceptionHandlerEnabled(boolean r3) {
            t.e("AppLovinSdkInitializationConfiguration", "setExceptionHandlerEnabled(exceptionHandlerEnabled=" + r3 + ")");
            this.h = r3;
            return this;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setMediationProvider(@Nullable String r4) {
            t.e("AppLovinSdkInitializationConfiguration", "setMediationProvider(mediationProvider=" + r4 + ")");
            if (r4 != null) goto L5;
        L12:
            this.b = r4;
            return this;
        L5:
            if (r4.isEmpty() == false) goto L7;
        L10:
            t.h("AppLovinSdkInitializationConfiguration", "Mediation provider set to invalid value: " + r4 + ". Please use a valid mediation provider (e.g., AppLovinMediationProvider.MAX)");
            return this;
        L7:
            if (r4.length() > 64) goto L10;
            if (StringUtils.isAlphaNumeric(r4) == true) goto L12;
            goto L10
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setPluginVersion(@Nullable String r3) {
            t.e("AppLovinSdkInitializationConfiguration", "setPluginVersion(pluginVersion=" + r3 + ")");
            this.c = r3;
            return this;
        }

        public AppLovinSdkInitializationConfiguration.Builder setSdkKey(String r1) {
            this.a = r1;
            return this;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setTargetingData(@Nullable AppLovinTargetingData r3) {
            t.e("AppLovinSdkInitializationConfiguration", "setTargetingData(targetingData=" + r3 + ")");
            this.e = r3;
            return this;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setTestDeviceAdvertisingIds(List<String> r6) {
            t.e("AppLovinSdkInitializationConfiguration", "setTestDeviceAdvertisingIds(testDeviceAdvertisingIds=" + r6 + ")");
            if (r6 != null) goto L5;
            return this;
        L5:
            ArrayList r0 = new ArrayList(r6.size());
            Iterator<String> r7 = r6.iterator();
        L7:
            if (r7.hasNext() == false) goto L14;
            String r2 = r7.next();
            if (r2 == null) goto L13;
            if (r2.length() != 36) goto L13;
            r0.add(r2);
        L13:
            t.h("AppLovinSdkInitializationConfiguration", "Unable to set test device advertising id (" + r2 + ") - please make sure it is in the format of xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx");
            goto L7
        L14:
            this.f = r0;
            return this;
        }

        @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration.Builder
        public AppLovinSdkInitializationConfiguration.Builder setUserSegment(@Nullable AppLovinUserSegment r3) {
            t.e("AppLovinSdkInitializationConfiguration", "setUserSegment(userSegment=" + r3 + ")");
            this.d = r3;
            return this;
        }

        public String toString() {
            return "AppLovinSdkInitializationConfiguration.Builder{ sdkKey=" + this.a + "mediationProvider=" + this.b + "pluginVersion=" + this.c + "testDeviceAdvertisingIdentifiers=" + this.f + "adUnitIdentifiers=" + this.g + "isExceptionHandlerEnabled=" + this.h + "userSegment=" + this.d + "targetingData=" + this.e + "}";
        }
    }

    static /* synthetic */ class a {
    }

    private AppLovinSdkInitializationConfigurationImpl(BuilderImpl r2) {
        this.a = BuilderImpl.a(r2);
        this.b = BuilderImpl.b(r2);
        this.c = BuilderImpl.c(r2);
        this.d = BuilderImpl.d(r2);
        this.e = BuilderImpl.e(r2);
        this.f = BuilderImpl.f(r2);
        this.g = BuilderImpl.g(r2);
        this.h = BuilderImpl.h(r2);
    }

    /* synthetic */ AppLovinSdkInitializationConfigurationImpl(BuilderImpl r1, a r2) {
        this(r1);
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    public List<String> getAdUnitIds() {
        return this.g;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    @Nullable
    public String getMediationProvider() {
        return this.b;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    @Nullable
    public String getPluginVersion() {
        return this.c;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    @Nullable
    public String getSdkKey() {
        return this.a;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    @Nullable
    public AppLovinTargetingData getTargetingData() {
        return this.e;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    public List<String> getTestDeviceAdvertisingIds() {
        return this.f;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    @Nullable
    public AppLovinUserSegment getUserSegment() {
        return this.d;
    }

    @Override // com.applovin.sdk.AppLovinSdkInitializationConfiguration
    public boolean isExceptionHandlerEnabled() {
        return this.h;
    }

    public String toString() {
        return "AppLovinSdkInitializationConfiguration{ sdkKey=" + this.a + ", mediationProvider=" + this.b + ", pluginVersion=" + this.c + ", testDeviceAdvertisingIdentifiers=" + this.f + ", adUnitIdentifiers=" + this.g + ", isExceptionHandlerEnabled=" + this.h + ", userSegment=" + this.d + ", targetingData=" + this.e + "}";
    }
}
