package com.facebook.ads;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.settings.MultithreadedBundleWrapper;
import com.facebook.infer.annotation.Nullsafe;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdSettings {
    public static final boolean DEBUG = false;

    @Keep
    public static final enum IntegrationErrorMode extends Enum<IntegrationErrorMode> {
        private static final /* synthetic */ IntegrationErrorMode[] $VALUES = null;
        public static final IntegrationErrorMode INTEGRATION_ERROR_CALLBACK_MODE = null;
        public static final IntegrationErrorMode INTEGRATION_ERROR_CRASH_DEBUG_MODE = null;
        public static final long serialVersionUID = 1;

        static {
            IntegrationErrorMode r0 = new IntegrationErrorMode("INTEGRATION_ERROR_CRASH_DEBUG_MODE", 0);
            INTEGRATION_ERROR_CRASH_DEBUG_MODE = r0;
            IntegrationErrorMode r1 = new IntegrationErrorMode("INTEGRATION_ERROR_CALLBACK_MODE", 1);
            INTEGRATION_ERROR_CALLBACK_MODE = r1;
            $VALUES = new IntegrationErrorMode[]{r0, r1};
        }

        private IntegrationErrorMode(String r1, int r2) {
            super(r1, r2);
        }

        public static IntegrationErrorMode valueOf(String r1) {
            return (IntegrationErrorMode) Enum.valueOf(IntegrationErrorMode.class, r1);
        }

        public static IntegrationErrorMode[] values() {
            return (IntegrationErrorMode[]) $VALUES.clone();
        }
    }

    @Keep
    public static final enum TestAdType extends Enum<TestAdType> {
        private static final /* synthetic */ TestAdType[] $VALUES = null;
        public static final TestAdType CAROUSEL_IMG_SQUARE_APP_INSTALL = null;
        public static final TestAdType CAROUSEL_IMG_SQUARE_LINK = null;
        public static final TestAdType DEFAULT = null;
        public static final TestAdType IMG_16_9_APP_INSTALL = null;
        public static final TestAdType IMG_16_9_LINK = null;
        public static final TestAdType PLAYABLE = null;
        public static final TestAdType VIDEO_HD_16_9_15S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_15S_LINK = null;
        public static final TestAdType VIDEO_HD_16_9_46S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_16_9_46S_LINK = null;
        public static final TestAdType VIDEO_HD_9_16_39S_APP_INSTALL = null;
        public static final TestAdType VIDEO_HD_9_16_39S_LINK = null;
        public static final long serialVersionUID = 1;
        private final String adTypeString;
        private final String humanReadable;

        static {
            TestAdType r0 = new TestAdType("DEFAULT", 0, "DEFAULT", "Default");
            DEFAULT = r0;
            TestAdType r1 = new TestAdType("IMG_16_9_APP_INSTALL", 1, "IMG_16_9_APP_INSTALL", "Image App install");
            IMG_16_9_APP_INSTALL = r1;
            TestAdType r3 = new TestAdType("IMG_16_9_LINK", 2, "IMG_16_9_LINK", "Image link");
            IMG_16_9_LINK = r3;
            TestAdType r5 = new TestAdType("VIDEO_HD_16_9_46S_APP_INSTALL", 3, "VID_HD_16_9_46S_APP_INSTALL", "Video 46 sec App install");
            VIDEO_HD_16_9_46S_APP_INSTALL = r5;
            TestAdType r7 = new TestAdType("VIDEO_HD_16_9_46S_LINK", 4, "VID_HD_16_9_46S_LINK", "Video 46 sec link");
            VIDEO_HD_16_9_46S_LINK = r7;
            TestAdType r9 = new TestAdType("VIDEO_HD_16_9_15S_APP_INSTALL", 5, "VID_HD_16_9_15S_APP_INSTALL", "Video 15 sec App install");
            VIDEO_HD_16_9_15S_APP_INSTALL = r9;
            TestAdType r11 = new TestAdType("VIDEO_HD_16_9_15S_LINK", 6, "VID_HD_16_9_15S_LINK", "Video 15 sec link");
            VIDEO_HD_16_9_15S_LINK = r11;
            TestAdType r12 = new TestAdType("VIDEO_HD_9_16_39S_APP_INSTALL", 7, "VID_HD_9_16_39S_APP_INSTALL", "Video 39 sec App install");
            VIDEO_HD_9_16_39S_APP_INSTALL = r12;
            TestAdType r10 = new TestAdType("VIDEO_HD_9_16_39S_LINK", 8, "VID_HD_9_16_39S_LINK", "Video 39 sec link");
            VIDEO_HD_9_16_39S_LINK = r10;
            TestAdType r8 = new TestAdType("CAROUSEL_IMG_SQUARE_APP_INSTALL", 9, "CAROUSEL_IMG_SQUARE_APP_INSTALL", "Carousel App install");
            CAROUSEL_IMG_SQUARE_APP_INSTALL = r8;
            TestAdType r13 = new TestAdType("CAROUSEL_IMG_SQUARE_LINK", 10, "CAROUSEL_IMG_SQUARE_LINK", "Carousel link");
            CAROUSEL_IMG_SQUARE_LINK = r13;
            TestAdType r6 = new TestAdType("PLAYABLE", 11, "PLAYABLE", "Playable ad");
            PLAYABLE = r6;
            $VALUES = new TestAdType[]{r0, r1, r3, r5, r7, r9, r11, r12, r10, r8, r13, r6};
        }

        private TestAdType(String r1, int r2, String r3, String r4) {
            super(r1, r2);
            this.adTypeString = r3;
            this.humanReadable = r4;
        }

        public static TestAdType valueOf(String r1) {
            return (TestAdType) Enum.valueOf(TestAdType.class, r1);
        }

        public static TestAdType[] values() {
            return (TestAdType[]) $VALUES.clone();
        }

        public String getAdTypeString() {
            return this.adTypeString;
        }

        public String getHumanReadable() {
            return this.humanReadable;
        }
    }

    public AdSettings() {
    }

    public static void addTestDevice(String r0) {
        AdInternalSettings.addTestDevice(r0);
    }

    public static void addTestDevices(Collection<String> r0) {
        AdInternalSettings.addTestDevices(r0);
    }

    public static void clearTestDevices() {
        AdInternalSettings.clearTestDevices();
    }

    @Nullable
    public static String getMediationService() {
        return AdInternalSettings.getMediationService();
    }

    public static TestAdType getTestAdType() {
        MultithreadedBundleWrapper r0 = AdInternalSettings.sSettingsBundle;
        Serializable r2 = r0.getSerializable(AdInternalSettings.TEST_AD_TYPE_KEY);
        if ((r2 instanceof TestAdType) == true) goto L7;
        TestAdType r3 = TestAdType.DEFAULT;
        r0.putSerializable(AdInternalSettings.TEST_AD_TYPE_KEY, r3);
        return r3;
    L7:
        return (TestAdType) r2;
    }

    @Nullable
    public static String getUrlPrefix() {
        return AdInternalSettings.getUrlPrefix();
    }

    public static boolean isMixedAudience() {
        return AdInternalSettings.sSettingsBundle.getBoolean(AdInternalSettings.BOOL_MIXED_AUDIENCE_KEY, false);
    }

    public static boolean isTestMode(Context r0) {
        return AdInternalSettings.isTestMode(r0);
    }

    public static boolean isVideoAutoplay() {
        return AdInternalSettings.isVideoAutoplay();
    }

    public static boolean isVideoAutoplayOnMobile() {
        return AdInternalSettings.isVideoAutoplayOnMobile();
    }

    public static void setDataProcessingOptions(String[] r1) {
        AdInternalSettings.setDataProcessingOptions(r1, null, null);
    }

    public static void setDataProcessingOptions(String[] r0, int r1, int r2) {
        AdInternalSettings.setDataProcessingOptions(r0, Integer.valueOf(r1), Integer.valueOf(r2));
    }

    public static void setDebugBuild(boolean r0) {
        AdInternalSettings.setDebugBuild(r0);
    }

    public static void setIntegrationErrorMode(IntegrationErrorMode r2) {
        AdInternalSettings.sSettingsBundle.putSerializable(AdInternalSettings.SRL_INTEGRATION_ERROR_MODE_KEY, r2);
    }

    public static void setMediationService(String r0) {
        AdInternalSettings.setMediationService(r0);
    }

    public static void setMixedAudience(boolean r2) {
        AdInternalSettings.sSettingsBundle.putBoolean(AdInternalSettings.BOOL_MIXED_AUDIENCE_KEY, r2);
    }

    public static void setTestAdType(TestAdType r2) {
        AdInternalSettings.sSettingsBundle.putSerializable(AdInternalSettings.TEST_AD_TYPE_KEY, r2);
    }

    public static void setTestMode(boolean r0) {
        AdInternalSettings.setTestMode(r0);
    }

    public static void setUrlPrefix(@Nullable String r0) {
        AdInternalSettings.setUrlPrefix(r0);
    }

    public static void setVideoAutoplay(boolean r0) {
        AdInternalSettings.setVideoAutoplay(r0);
    }

    public static void setVideoAutoplayOnMobile(boolean r0) {
        AdInternalSettings.setVideoAutoplayOnMobile(r0);
    }

    public static void setVisibleAnimation(boolean r0) {
        AdInternalSettings.setVisibleAnimation(r0);
    }

    public static void turnOnSDKDebugger(Context r0) {
        AdInternalSettings.turnOnSDKDebugger(r0);
    }
}
