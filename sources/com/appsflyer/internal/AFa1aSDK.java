package com.appsflyer.internal;

import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AFa1aSDK implements AFa1wSDK {
    private final AFa1wSDK valueOf;

    interface AFa1wSDK {
        Class<?> valueOf(String r1) throws ClassNotFoundException;
    }

    static final enum AFa1zSDK extends Enum<AFa1zSDK> {
        private static AFa1zSDK AFInAppEventParameterName;
        private static AFa1zSDK AFInAppEventType;
        private static AFa1zSDK AFKeystoreWrapper;
        private static AFa1zSDK AFLogger;
        private static AFa1zSDK AFVersionDeclaration;
        private static AFa1zSDK afDebugLog;
        private static AFa1zSDK afErrorLog;
        private static AFa1zSDK afErrorLogForExcManagerOnly;
        private static AFa1zSDK afInfoLog;
        private static AFa1zSDK afRDLog;
        private static AFa1zSDK afWarnLog;
        private static AFa1zSDK getLevel;
        private static final /* synthetic */ AFa1zSDK[] onAppOpenAttributionNative = null;
        public static final AFa1zSDK valueOf = null;
        private static AFa1zSDK values;
        private final String AFLogger$LogLevel;
        private final String onInstallConversionDataLoadedNative;

        static {
            AFKeystoreWrapper = new AFa1zSDK("ADOBE_AIR", 0, "android_adobe_air", "com.appsflyer.adobeair.AppsFlyerExtension");
            AFInAppEventParameterName = new AFa1zSDK("ADOBE_MOBILE_SDK", 1, "android_adobe_mobile", "com.appsflyer.adobeextension.AppsFlyerAdobeExtension");
            AFInAppEventType = new AFa1zSDK("COCOS2DX", 2, "android_cocos2dx", "org.cocos2dx.lib.Cocos2dxActivity");
            values = new AFa1zSDK("CORDOVA", 3, "android_cordova", "com.appsflyer.cordova.plugin.AppsFlyerPlugin");
            AFa1zSDK r0 = new AFa1zSDK("DEFAULT", 4, "android_native", "android_native");
            valueOf = r0;
            afDebugLog = new AFa1zSDK("FLUTTER", 5, "android_flutter", "com.appsflyer.appsflyersdk.AppsflyerSdkPlugin");
            afRDLog = new AFa1zSDK("M_PARTICLE", 6, "android_mparticle", "com.mparticle.kits.AppsFlyerKit");
            afErrorLog = new AFa1zSDK("NATIVE_SCRIPT", 7, "android_native_script", "com.tns.NativeScriptActivity");
            AFLogger = new AFa1zSDK("EXPO", 8, "android_expo", "expo.modules.devmenu.react.DevMenuAwareReactActivity");
            afInfoLog = new AFa1zSDK("REACT_NATIVE", 9, "android_reactNative", "com.appsflyer.reactnative.RNAppsFlyerModule");
            afErrorLogForExcManagerOnly = new AFa1zSDK("UNITY", 10, "android_unity", "com.appsflyer.unity.AppsFlyerAndroidWrapper");
            AFVersionDeclaration = new AFa1zSDK("UNREAL_ENGINE", 11, "android_unreal", "com.epicgames.ue4.GameActivity");
            afWarnLog = new AFa1zSDK("XAMARIN", 12, "android_xamarin", "mono.android.Runtime");
            AFa1zSDK r1 = new AFa1zSDK("CAPACITOR", 13, "android_capacitor", "capacitor.plugin.appsflyer.sdk.AppsFlyerPlugin");
            getLevel = r1;
            onAppOpenAttributionNative = new AFa1zSDK[]{AFKeystoreWrapper, AFInAppEventParameterName, AFInAppEventType, values, r0, afDebugLog, afRDLog, afErrorLog, AFLogger, afInfoLog, afErrorLogForExcManagerOnly, AFVersionDeclaration, afWarnLog, r1};
        }

        private AFa1zSDK(String r1, int r2, String r3, String r4) {
            super(r1, r2);
            this.AFLogger$LogLevel = r3;
            this.onInstallConversionDataLoadedNative = r4;
        }

        static /* synthetic */ String AFInAppEventType(AFa1zSDK r0) {
            return r0.AFLogger$LogLevel;
        }

        public static AFa1zSDK valueOf(String r1) {
            return (AFa1zSDK) Enum.valueOf(AFa1zSDK.class, r1);
        }

        static /* synthetic */ String valueOf(AFa1zSDK r0) {
            return r0.onInstallConversionDataLoadedNative;
        }

        public static AFa1zSDK[] values() {
            return (AFa1zSDK[]) onAppOpenAttributionNative.clone();
        }
    }

    public AFa1aSDK() {
        this.valueOf = this;
    }

    private boolean values(String r6) {
        this.valueOf.valueOf(r6);     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        StringBuilder r3 = new StringBuilder("Class: ");     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        r3.append(r6);     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        r3.append(" is found.");     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        AFLogger.afRDLog(r3.toString());     // Catch: Throwable -> L5 ClassNotFoundException -> L8
        return true;
    L8:
        e = move-exception;
        StringBuilder r4 = new StringBuilder("Class: ");
        r4.append(r6);
        r4.append(" is  not found. (Platform extension)");
        AFLogger.afErrorLogForExcManagerOnly(r4.toString(), e, true);
        return false;
    L5:
        th = move-exception;
        AFLogger.afErrorLog(th.getMessage(), th);
        return false;
    }

    public final String AFInAppEventType() {
        AFa1zSDK[] r0 = AFa1zSDK.values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        AFa1zSDK r3 = r0[r2];
        if (values(AFa1zSDK.valueOf(r3)) == true) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        return AFa1zSDK.AFInAppEventType(r3);
    L10:
        return AFa1zSDK.AFInAppEventType(AFa1zSDK.valueOf);
    }

    @Override // com.appsflyer.internal.AFa1aSDK.AFa1wSDK
    public final Class<?> valueOf(String r1) throws ClassNotFoundException {
        return Class.forName(r1);
    }
}
