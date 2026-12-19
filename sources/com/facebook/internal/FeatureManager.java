package com.facebook.internal;

import android.R;
import androidx.annotation.RestrictTo;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class FeatureManager {

    @NotNull
    public static final FeatureManager a = null;

    @NotNull
    private static final Map<Feature, String[]> b = null;

    @Metadata
    public static final enum Feature extends Enum<Feature> {
        private static final /* synthetic */ Feature[] $VALUES = null;
        public static final Feature AAM = null;
        public static final Feature AnrReport = null;
        public static final Feature AppEvents = null;
        public static final Feature BlocklistEvents = null;
        public static final Feature BypassAppSwitch = null;
        public static final Feature ChromeCustomTabsPrefetching = null;
        public static final Feature CloudBridge = null;
        public static final Feature CodelessEvents = null;

        @NotNull
        public static final a Companion = null;
        public static final Feature Core = null;
        public static final Feature CrashReport = null;
        public static final Feature CrashShield = null;
        public static final Feature Elora = null;
        public static final Feature ErrorReport = null;
        public static final Feature EventDeactivation = null;
        public static final Feature FilterRedactedEvents = null;
        public static final Feature FilterSensitiveParams = null;
        public static final Feature IapLogging = null;
        public static final Feature IapLoggingLib2 = null;
        public static final Feature IgnoreAppSwitchToLoggedOut = null;
        public static final Feature Instrument = null;
        public static final Feature IntelligentIntegrity = null;
        public static final Feature Login = null;
        public static final Feature MACARuleMatching = null;
        public static final Feature Megatron = null;
        public static final Feature ModelRequest = null;
        public static final Feature Monitoring = null;
        public static final Feature OnDeviceEventProcessing = null;
        public static final Feature OnDevicePostInstallEventProcessing = null;
        public static final Feature PrivacyProtection = null;
        public static final Feature ProtectedMode = null;
        public static final Feature RestrictiveDataFiltering = null;
        public static final Feature ServiceUpdateCompliance = null;
        public static final Feature Share = null;
        public static final Feature SuggestedEvents = null;
        public static final Feature ThreadCheck = null;
        public static final Feature Unknown = null;
        private final int code;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final Feature a(int r6) {
                Feature[] r0 = Feature.values();
                int r1 = r0.length;
                int r2 = 0;
            L3:
                if (r2 >= r1) goto L8;
                Feature r3 = r0[r2];
                r2 = r2 + 1;
                if (Feature.access$getCode$p(r3) != r6) goto L3;
                return r3;
            L8:
                return Feature.Unknown;
            }
        }

        @Metadata
        public /* synthetic */ class b {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[Feature.values().length];
                r0[Feature.Core.ordinal()] = 1;
                r0[Feature.AppEvents.ordinal()] = 2;
                r0[Feature.CodelessEvents.ordinal()] = 3;
                r0[Feature.RestrictiveDataFiltering.ordinal()] = 4;
                r0[Feature.Instrument.ordinal()] = 5;
                r0[Feature.CrashReport.ordinal()] = 6;
                r0[Feature.CrashShield.ordinal()] = 7;
                r0[Feature.ThreadCheck.ordinal()] = 8;
                r0[Feature.ErrorReport.ordinal()] = 9;
                r0[Feature.AnrReport.ordinal()] = 10;
                r0[Feature.AAM.ordinal()] = 11;
                r0[Feature.CloudBridge.ordinal()] = 12;
                r0[Feature.PrivacyProtection.ordinal()] = 13;
                r0[Feature.SuggestedEvents.ordinal()] = 14;
                r0[Feature.IntelligentIntegrity.ordinal()] = 15;
                r0[Feature.ProtectedMode.ordinal()] = 16;
                r0[Feature.MACARuleMatching.ordinal()] = 17;
                r0[Feature.BlocklistEvents.ordinal()] = 18;
                r0[Feature.FilterRedactedEvents.ordinal()] = 19;
                r0[Feature.FilterSensitiveParams.ordinal()] = 20;
                r0[Feature.ModelRequest.ordinal()] = 21;
                r0[Feature.EventDeactivation.ordinal()] = 22;
                r0[Feature.OnDeviceEventProcessing.ordinal()] = 23;
                r0[Feature.OnDevicePostInstallEventProcessing.ordinal()] = 24;
                r0[Feature.IapLogging.ordinal()] = 25;
                r0[Feature.IapLoggingLib2.ordinal()] = 26;
                r0[Feature.Monitoring.ordinal()] = 27;
                r0[Feature.Megatron.ordinal()] = 28;
                r0[Feature.Elora.ordinal()] = 29;
                r0[Feature.ServiceUpdateCompliance.ordinal()] = 30;
                r0[Feature.Login.ordinal()] = 31;
                r0[Feature.ChromeCustomTabsPrefetching.ordinal()] = 32;
                r0[Feature.IgnoreAppSwitchToLoggedOut.ordinal()] = 33;
                r0[Feature.BypassAppSwitch.ordinal()] = 34;
                r0[Feature.Share.ordinal()] = 35;
                a = r0;
            }
        }

        private static final /* synthetic */ Feature[] $values() {
            return new Feature[]{Unknown, Core, AppEvents, CodelessEvents, CloudBridge, RestrictiveDataFiltering, AAM, PrivacyProtection, SuggestedEvents, IntelligentIntegrity, ModelRequest, ProtectedMode, MACARuleMatching, BlocklistEvents, FilterRedactedEvents, FilterSensitiveParams, EventDeactivation, OnDeviceEventProcessing, OnDevicePostInstallEventProcessing, IapLogging, IapLoggingLib2, Instrument, CrashReport, CrashShield, ThreadCheck, ErrorReport, AnrReport, Monitoring, ServiceUpdateCompliance, Megatron, Elora, Login, ChromeCustomTabsPrefetching, IgnoreAppSwitchToLoggedOut, BypassAppSwitch, Share};
        }

        static {
            Unknown = new Feature(ChangedBindAccount.PayPlatform.UNKNOWN, 0, -1);
            Core = new Feature("Core", 1, 0);
            AppEvents = new Feature("AppEvents", 2, 65536);
            CodelessEvents = new Feature("CodelessEvents", 3, 65792);
            CloudBridge = new Feature("CloudBridge", 4, 67584);
            RestrictiveDataFiltering = new Feature("RestrictiveDataFiltering", 5, 66048);
            AAM = new Feature("AAM", 6, 66304);
            PrivacyProtection = new Feature("PrivacyProtection", 7, 66560);
            SuggestedEvents = new Feature("SuggestedEvents", 8, 66561);
            IntelligentIntegrity = new Feature("IntelligentIntegrity", 9, 66562);
            ModelRequest = new Feature("ModelRequest", 10, 66563);
            ProtectedMode = new Feature("ProtectedMode", 11, 66564);
            MACARuleMatching = new Feature("MACARuleMatching", 12, 66565);
            BlocklistEvents = new Feature("BlocklistEvents", 13, 66566);
            FilterRedactedEvents = new Feature("FilterRedactedEvents", 14, 66567);
            FilterSensitiveParams = new Feature("FilterSensitiveParams", 15, 66568);
            EventDeactivation = new Feature("EventDeactivation", 16, 66816);
            OnDeviceEventProcessing = new Feature("OnDeviceEventProcessing", 17, 67072);
            OnDevicePostInstallEventProcessing = new Feature("OnDevicePostInstallEventProcessing", 18, 67073);
            IapLogging = new Feature("IapLogging", 19, 67328);
            IapLoggingLib2 = new Feature("IapLoggingLib2", 20, 67329);
            Instrument = new Feature("Instrument", 21, 131072);
            CrashReport = new Feature("CrashReport", 22, 131328);
            CrashShield = new Feature("CrashShield", 23, 131329);
            ThreadCheck = new Feature("ThreadCheck", 24, 131330);
            ErrorReport = new Feature("ErrorReport", 25, 131584);
            AnrReport = new Feature("AnrReport", 26, 131840);
            Monitoring = new Feature("Monitoring", 27, 196608);
            ServiceUpdateCompliance = new Feature("ServiceUpdateCompliance", 28, 196864);
            Megatron = new Feature("Megatron", 29, 262144);
            Elora = new Feature("Elora", 30, 327680);
            Login = new Feature("Login", 31, 16777216);
            ChromeCustomTabsPrefetching = new Feature("ChromeCustomTabsPrefetching", 32, R.attr.theme);
            IgnoreAppSwitchToLoggedOut = new Feature("IgnoreAppSwitchToLoggedOut", 33, R.id.background);
            BypassAppSwitch = new Feature("BypassAppSwitch", 34, R.style.Animation);
            Share = new Feature("Share", 35, 33554432);
            $VALUES = $values();
            Companion = new a(null);
        }

        private Feature(String r1, int r2, int r3) {
            super(r1, r2);
            this.code = r3;
        }

        public static final /* synthetic */ int access$getCode$p(Feature r0) {
            return r0.code;
        }

        public static Feature valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Feature) Enum.valueOf(Feature.class, r1);
        }

        public static Feature[] values() {
            Feature[] r0 = $VALUES;
            return (Feature[]) Arrays.copyOf(r0, r0.length);
        }

        @NotNull
        public final Feature getParent() {
            int r0 = this.code;
            if ((r0 & 255) <= 0) goto L7;
            a r1 = Companion;
            int r2 = r0 & (-256);
        L15:
            return r1.a(r2);
        L7:
            if ((65280 & r0) <= 0) goto L11;
            r1 = Companion;
            int r3 = -65536;
        L9:
            r2 = r0 & r3;
            goto L15
        L11:
            if ((16711680 & r0) <= 0) goto L14;
            r1 = Companion;
            r3 = -16777216;
            goto L9
        L14:
            return Companion.a(0);
        }

        @NotNull
        public final String toKey() {
            return Intrinsics.o("FBSDKFeature", this);
        }

        @Override // java.lang.Enum
        @NotNull
        public String toString() {
            switch(b.a[ordinal()]) {
                case 1: goto L39;
                case 2: goto L38;
                case 3: goto L37;
                case 4: goto L36;
                case 5: goto L35;
                case 6: goto L34;
                case 7: goto L33;
                case 8: goto L32;
                case 9: goto L31;
                case 10: goto L30;
                case 11: goto L29;
                case 12: goto L28;
                case 13: goto L27;
                case 14: goto L26;
                case 15: goto L25;
                case 16: goto L24;
                case 17: goto L23;
                case 18: goto L22;
                case 19: goto L21;
                case 20: goto L20;
                case 21: goto L19;
                case 22: goto L18;
                case 23: goto L17;
                case 24: goto L16;
                case 25: goto L15;
                case 26: goto L14;
                case 27: goto L13;
                case 28: goto L12;
                case 29: goto L11;
                case 30: goto L10;
                case 31: goto L9;
                case 32: goto L8;
                case 33: goto L7;
                case 34: goto L6;
                case 35: goto L5;
                default: goto L4;
            };
        L4:
            return "unknown";
        L5:
            return "ShareKit";
        L6:
            return "BypassAppSwitch";
        L7:
            return "IgnoreAppSwitchToLoggedOut";
        L8:
            return "ChromeCustomTabsPrefetching";
        L9:
            return "LoginKit";
        L10:
            return "ServiceUpdateCompliance";
        L11:
            return "Elora";
        L12:
            return "Megatron";
        L13:
            return "Monitoring";
        L14:
            return "IAPLoggingLib2";
        L15:
            return "IAPLogging";
        L16:
            return "OnDevicePostInstallEventProcessing";
        L17:
            return "OnDeviceEventProcessing";
        L18:
            return "EventDeactivation";
        L19:
            return "ModelRequest";
        L20:
            return "FilterSensitiveParams";
        L21:
            return "FilterRedactedEvents";
        L22:
            return "BlocklistEvents";
        L23:
            return "MACARuleMatching";
        L24:
            return "ProtectedMode";
        L25:
            return "IntelligentIntegrity";
        L26:
            return "SuggestedEvents";
        L27:
            return "PrivacyProtection";
        L28:
            return "AppEventsCloudbridge";
        L29:
            return "AAM";
        L30:
            return "AnrReport";
        L31:
            return "ErrorReport";
        L32:
            return "ThreadCheck";
        L33:
            return "CrashShield";
        L34:
            return "CrashReport";
        L35:
            return "Instrument";
        L36:
            return "RestrictiveDataFiltering";
        L37:
            return "CodelessEvents";
        L38:
            return "AppEvents";
        L39:
            return "CoreKit";
        }
    }

    @Metadata
    public interface a {
        void a(boolean r1);
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Feature.values().length];
            r0[Feature.RestrictiveDataFiltering.ordinal()] = 1;
            r0[Feature.Instrument.ordinal()] = 2;
            r0[Feature.CrashReport.ordinal()] = 3;
            r0[Feature.CrashShield.ordinal()] = 4;
            r0[Feature.ThreadCheck.ordinal()] = 5;
            r0[Feature.ErrorReport.ordinal()] = 6;
            r0[Feature.AnrReport.ordinal()] = 7;
            r0[Feature.AAM.ordinal()] = 8;
            r0[Feature.CloudBridge.ordinal()] = 9;
            r0[Feature.PrivacyProtection.ordinal()] = 10;
            r0[Feature.SuggestedEvents.ordinal()] = 11;
            r0[Feature.IntelligentIntegrity.ordinal()] = 12;
            r0[Feature.ModelRequest.ordinal()] = 13;
            r0[Feature.EventDeactivation.ordinal()] = 14;
            r0[Feature.OnDeviceEventProcessing.ordinal()] = 15;
            r0[Feature.OnDevicePostInstallEventProcessing.ordinal()] = 16;
            r0[Feature.IapLogging.ordinal()] = 17;
            r0[Feature.IapLoggingLib2.ordinal()] = 18;
            r0[Feature.ProtectedMode.ordinal()] = 19;
            r0[Feature.MACARuleMatching.ordinal()] = 20;
            r0[Feature.BlocklistEvents.ordinal()] = 21;
            r0[Feature.FilterRedactedEvents.ordinal()] = 22;
            r0[Feature.FilterSensitiveParams.ordinal()] = 23;
            r0[Feature.ChromeCustomTabsPrefetching.ordinal()] = 24;
            r0[Feature.Monitoring.ordinal()] = 25;
            r0[Feature.IgnoreAppSwitchToLoggedOut.ordinal()] = 26;
            r0[Feature.BypassAppSwitch.ordinal()] = 27;
            a = r0;
        }
    }

    @Metadata
    public static final class c implements s.a {
        final /* synthetic */ a a;
        final /* synthetic */ Feature b;

        c(a r1, Feature r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.facebook.internal.s.a
        public void a() {
            a r0 = this.a;
            FeatureManager r1 = FeatureManager.a;
            r0.a(FeatureManager.g(this.b));
        }
    }

    static {
        a = new FeatureManager();
        b = new HashMap();
    }

    private FeatureManager() {
    }

    @JvmStatic
    public static final void a(@NotNull Feature r1, @NotNull a r2) {
        Intrinsics.checkNotNullParameter(r1, "feature");
        Intrinsics.checkNotNullParameter(r2, "callback");
        s r0 = s.a;
        s.h(new c(r2, r1));
    }

    private final boolean b(Feature r2) {
        switch(b.a[r2.ordinal()]) {
            case 1: goto L5;
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            case 9: goto L5;
            case 10: goto L5;
            case 11: goto L5;
            case 12: goto L5;
            case 13: goto L5;
            case 14: goto L5;
            case 15: goto L5;
            case 16: goto L5;
            case 17: goto L5;
            case 18: goto L5;
            case 19: goto L5;
            case 20: goto L5;
            case 21: goto L5;
            case 22: goto L5;
            case 23: goto L5;
            case 24: goto L5;
            case 25: goto L5;
            case 26: goto L5;
            case 27: goto L5;
            default: goto L4;
        };
    L4:
        return true;
    L5:
        return false;
    }

    @JvmStatic
    public static final void c(@NotNull Feature r3) {
        Intrinsics.checkNotNullParameter(r3, "feature");
        com.facebook.w.l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(r3.toKey(), com.facebook.w.C()).apply();
    }

    @JvmStatic
    @NotNull
    public static final Feature d(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "className");
        a.f();
        Iterator<Map.Entry<Feature, String[]>> r0 = b.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<Feature, String[]> r1 = r0.next();
        Feature r2 = r1.getKey();
        String[] r3 = r1.getValue();
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L4;
        String r6 = r3[r5];
        r5 = r5 + 1;
        if (kotlin.text.h.P(r9, r6, false, 2, null) == false) goto L6;
        return r2;
    L11:
        return Feature.Unknown;
    }

    private final boolean e(Feature r3) {
        boolean r0 = b(r3);
        s r1 = s.a;
        return s.d(r3.toKey(), com.facebook.w.m(), r0);
    }

    private final synchronized void f() {
        monitor-enter(this);
        Map<Feature, String[]> r0 = b;     // Catch: Throwable -> L10
        if (r0.isEmpty() == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        r0.put(Feature.AAM, new String[]{"com.facebook.appevents.aam."});     // Catch: Throwable -> L10
        r0.put(Feature.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});     // Catch: Throwable -> L10
        r0.put(Feature.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});     // Catch: Throwable -> L10
        r0.put(Feature.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});     // Catch: Throwable -> L10
        r0.put(Feature.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});     // Catch: Throwable -> L10
        r0.put(Feature.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});     // Catch: Throwable -> L10
        r0.put(Feature.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});     // Catch: Throwable -> L10
        r0.put(Feature.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});     // Catch: Throwable -> L10
        r0.put(Feature.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});     // Catch: Throwable -> L10
        r0.put(Feature.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});     // Catch: Throwable -> L10
        r0.put(Feature.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});     // Catch: Throwable -> L10
        r0.put(Feature.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});     // Catch: Throwable -> L10
        r0.put(Feature.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});     // Catch: Throwable -> L10
        r0.put(Feature.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});     // Catch: Throwable -> L10
        r0.put(Feature.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});     // Catch: Throwable -> L10
        r0.put(Feature.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});     // Catch: Throwable -> L10
        r0.put(Feature.IapLogging, new String[]{"com.facebook.appevents.iap."});     // Catch: Throwable -> L10
        r0.put(Feature.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @JvmStatic
    public static final boolean g(@NotNull Feature r5) {
        Intrinsics.checkNotNullParameter(r5, "feature");
        if (Feature.Unknown != r5) goto L6;
        return false;
    L6:
        if (Feature.Core != r5) goto L8;
        return true;
    L8:
        String r0 = com.facebook.w.l().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(r5.toKey(), null);
        if (r0 != null) goto L11;
    L13:
        Feature r1 = r5.getParent();
        if (r1 != r5) goto L17;
        return a.e(r5);
    L17:
        if (g(r1) == true) goto L19;
        return false;
    L19:
        if (a.e(r5) == false) goto L24;
        return true;
    L24:
        return false;
    L11:
        if (Intrinsics.c(r0, com.facebook.w.C()) == false) goto L13;
        return false;
    }
}
