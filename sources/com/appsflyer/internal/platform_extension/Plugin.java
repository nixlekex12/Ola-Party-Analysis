package com.appsflyer.internal.platform_extension;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final enum Plugin extends Enum<Plugin> {
    public static final Plugin ADOBE_AIR = null;
    public static final Plugin ADOBE_MOBILE = null;
    public static final Plugin CAPACITOR = null;
    public static final Plugin COCOS_2DX = null;
    public static final Plugin CORDOVA = null;
    public static final Plugin EXPO = null;
    public static final Plugin FLUTTER = null;
    public static final Plugin MPARTICLE = null;
    public static final Plugin NATIVE = null;
    public static final Plugin NATIVE_SCRIPT = null;
    public static final Plugin REACT_NATIVE = null;
    public static final Plugin SEGMENT = null;
    public static final Plugin UNITY = null;
    public static final Plugin UNREAL = null;
    public static final Plugin XAMARIN = null;
    private static final /* synthetic */ Plugin[] values = null;

    @NotNull
    private final String valueOf;

    static {
        Plugin r0 = new Plugin("NATIVE", 0, "android_native");
        NATIVE = r0;
        Plugin r1 = new Plugin("UNITY", 1, "android_unity");
        UNITY = r1;
        Plugin r3 = new Plugin("FLUTTER", 2, "android_flutter");
        FLUTTER = r3;
        Plugin r5 = new Plugin("REACT_NATIVE", 3, "android_react_native");
        REACT_NATIVE = r5;
        Plugin r7 = new Plugin("ADOBE_AIR", 4, "android_adobe_air");
        ADOBE_AIR = r7;
        Plugin r9 = new Plugin("ADOBE_MOBILE", 5, "android_adobe_mobile");
        ADOBE_MOBILE = r9;
        Plugin r11 = new Plugin("COCOS_2DX", 6, "android_cocos2dx");
        COCOS_2DX = r11;
        Plugin r13 = new Plugin("CORDOVA", 7, "android_cordova");
        CORDOVA = r13;
        Plugin r12 = new Plugin("MPARTICLE", 8, "android_mparticle");
        MPARTICLE = r12;
        Plugin r10 = new Plugin("NATIVE_SCRIPT", 9, "android_native_script");
        NATIVE_SCRIPT = r10;
        Plugin r8 = new Plugin("EXPO", 10, "android_expo");
        EXPO = r8;
        Plugin r6 = new Plugin("UNREAL", 11, "android_unreal");
        UNREAL = r6;
        Plugin r4 = new Plugin("XAMARIN", 12, "android_xamarin");
        XAMARIN = r4;
        Plugin r2 = new Plugin("CAPACITOR", 13, "android_capacitor");
        CAPACITOR = r2;
        Plugin r14 = new Plugin("SEGMENT", 14, "android_segment");
        SEGMENT = r14;
        values = new Plugin[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
    }

    private Plugin(String r1, int r2, String r3) {
        super(r1, r2);
        this.valueOf = r3;
    }

    public static Plugin valueOf(String r1) {
        return (Plugin) Enum.valueOf(Plugin.class, r1);
    }

    public static Plugin[] values() {
        return (Plugin[]) values.clone();
    }

    @JvmName
    @NotNull
    public final String getPluginName() {
        return this.valueOf;
    }
}
