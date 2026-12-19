package com.tradplus.ads.base.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AppKeyManager {
    private Map<String, AdType> appkeys;

    /* JADX INFO: renamed from: com.tradplus.ads.base.util.AppKeyManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final enum AdType extends Enum<AdType> {
        private static final /* synthetic */ AdType[] $VALUES = null;
        public static final AdType BANNER = null;
        public static final AdType INTERSTITIAL = null;
        public static final AdType INTERSTITIALVIDEO = null;
        public static final AdType LISTNATIVE = null;
        public static final AdType NATIVE = null;
        public static final AdType NATIVEADVANCED = null;
        public static final AdType NATIVE_BANNER = null;
        public static final AdType OFFERWALL = null;
        public static final AdType REWARD = null;
        public static final AdType SHARE = null;
        public static final AdType SPLASH = null;

        private static /* synthetic */ AdType[] $values() {
            return new AdType[]{SPLASH, REWARD, INTERSTITIAL, BANNER, INTERSTITIALVIDEO, OFFERWALL, NATIVE, LISTNATIVE, NATIVEADVANCED, SHARE, NATIVE_BANNER};
        }

        static {
            SPLASH = new AdType("SPLASH", 0);
            REWARD = new AdType("REWARD", 1);
            INTERSTITIAL = new AdType("INTERSTITIAL", 2);
            BANNER = new AdType("BANNER", 3);
            INTERSTITIALVIDEO = new AdType("INTERSTITIALVIDEO", 4);
            OFFERWALL = new AdType("OFFERWALL", 5);
            NATIVE = new AdType("NATIVE", 6);
            LISTNATIVE = new AdType("LISTNATIVE", 7);
            NATIVEADVANCED = new AdType("NATIVEADVANCED", 8);
            SHARE = new AdType("SHARE", 9);
            NATIVE_BANNER = new AdType("NATIVE_BANNER", 10);
            $VALUES = $values();
        }

        private AdType(String r1, int r2) {
            super(r1, r2);
        }

        public static AdType valueOf(String r1) {
            return (AdType) Enum.valueOf(AdType.class, r1);
        }

        public static AdType[] values() {
            return (AdType[]) $VALUES.clone();
        }
    }

    private static class Inner {
        static AppKeyManager instance;

        static {
            instance = new AppKeyManager(null);
        }

        private Inner() {
        }
    }

    private AppKeyManager() {
        this.appkeys = new HashMap();
    }

    /* synthetic */ AppKeyManager(AnonymousClass1 r1) {
        this();
    }

    public static AppKeyManager getInstance() {
        return Inner.instance;
    }

    public void addAppKey(String r2, AdType r3) {
        if (this.appkeys.entrySet().contains(r2) == false) goto L5;
        return;
    L5:
        this.appkeys.put(r2, r3);
    }

    public boolean isInited(String r1, AdType r2) {
        monitor-enter(this);
        Map<String, AdType> r3 = this.appkeys;     // Catch: Throwable -> L15
        if (r3 == null) goto L13;
        if (r3.size() <= 0) goto L13;
        if (this.appkeys.containsKey(r1) == false) goto L13;
        monitor-exit(this);     // Catch: Throwable -> L15
        return true;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    public void removeAppKey(String r2) {
        if (this.appkeys.containsKey(r2) == false) goto L6;
        this.appkeys.remove(r2);
        return;
    }
}
