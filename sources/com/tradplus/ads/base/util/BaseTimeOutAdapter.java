package com.tradplus.ads.base.util;

import android.util.Log;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.common.TPDataManager;

/* JADX INFO: loaded from: classes4.dex */
public class BaseTimeOutAdapter {
    public static final long ADAPTER_TIME_OUT_MILL = 0;
    public static final long ADMOB_TIME = 0;
    public static final long FACEBOOK_TIME = 0;
    public static final long HALF_HOUR_MILLIS = 0;
    public static final long KWAD_TIME = 0;
    public static final long MINTEGRAL_TIME = 0;
    public static final long ONE_HOUR_MILLIS = 0;
    public static final long PANGOLIN_TIME = 0;
    public static final long SIGMOB_TIME = 0;
    public static final long TENGXUN_TIME = 0;
    public static final long UNITY_TIME = 0;
    public static final long VUNGLE_TIME = 0;
    private long firstLoadedTime;
    private long timeoutValue;

    /* JADX INFO: renamed from: com.tradplus.ads.base.util.BaseTimeOutAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform = null;

        static {
            int[] r0 = new int[ThirdADPlatform.values().length];
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform = r0;
            r0[ThirdADPlatform.ADMOB.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.FACEBOOK.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.MINTEGRAL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.UNITY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.SIGMOB.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.VUNGLE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.TXADNET.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.KWADAD.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            $SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[ThirdADPlatform.PANGOLIN.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    public static final enum ThirdADPlatform extends Enum<ThirdADPlatform> {
        private static final /* synthetic */ ThirdADPlatform[] $VALUES = null;
        public static final ThirdADPlatform ADCOLONY = null;
        public static final ThirdADPlatform ADMOB = null;
        public static final ThirdADPlatform APPLOVIN = null;
        public static final ThirdADPlatform CHARTBOOST = null;
        public static final ThirdADPlatform CRITEO = null;
        public static final ThirdADPlatform CROSSPROMOTION = null;
        public static final ThirdADPlatform FACEBOOK = null;
        public static final ThirdADPlatform HELUM = null;
        public static final ThirdADPlatform INMOBIX = null;
        public static final ThirdADPlatform KWADAD = null;
        public static final ThirdADPlatform MINTEGRAL = null;
        public static final ThirdADPlatform MOPUB = null;
        public static final ThirdADPlatform MYTARGET = null;
        public static final ThirdADPlatform PANGOLIN = null;
        public static final ThirdADPlatform PUBNATIVE = null;
        public static final ThirdADPlatform SIGMOB = null;
        public static final ThirdADPlatform STARTAPPX = null;
        public static final ThirdADPlatform TAPJOY = null;
        public static final ThirdADPlatform TXADNET = null;
        public static final ThirdADPlatform UNITY = null;
        public static final ThirdADPlatform VUNGLE = null;
        public static final ThirdADPlatform YOUDAO = null;

        private static /* synthetic */ ThirdADPlatform[] $values() {
            return new ThirdADPlatform[]{ADMOB, FACEBOOK, ADCOLONY, APPLOVIN, CHARTBOOST, CRITEO, CROSSPROMOTION, UNITY, HELUM, INMOBIX, MINTEGRAL, MOPUB, MYTARGET, PUBNATIVE, SIGMOB, STARTAPPX, TAPJOY, PANGOLIN, TXADNET, VUNGLE, YOUDAO, KWADAD};
        }

        static {
            ADMOB = new ThirdADPlatform("ADMOB", 0);
            FACEBOOK = new ThirdADPlatform("FACEBOOK", 1);
            ADCOLONY = new ThirdADPlatform("ADCOLONY", 2);
            APPLOVIN = new ThirdADPlatform("APPLOVIN", 3);
            CHARTBOOST = new ThirdADPlatform("CHARTBOOST", 4);
            CRITEO = new ThirdADPlatform("CRITEO", 5);
            CROSSPROMOTION = new ThirdADPlatform("CROSSPROMOTION", 6);
            UNITY = new ThirdADPlatform("UNITY", 7);
            HELUM = new ThirdADPlatform("HELUM", 8);
            INMOBIX = new ThirdADPlatform("INMOBIX", 9);
            MINTEGRAL = new ThirdADPlatform("MINTEGRAL", 10);
            MOPUB = new ThirdADPlatform("MOPUB", 11);
            MYTARGET = new ThirdADPlatform("MYTARGET", 12);
            PUBNATIVE = new ThirdADPlatform("PUBNATIVE", 13);
            SIGMOB = new ThirdADPlatform("SIGMOB", 14);
            STARTAPPX = new ThirdADPlatform("STARTAPPX", 15);
            TAPJOY = new ThirdADPlatform("TAPJOY", 16);
            PANGOLIN = new ThirdADPlatform("PANGOLIN", 17);
            TXADNET = new ThirdADPlatform("TXADNET", 18);
            VUNGLE = new ThirdADPlatform("VUNGLE", 19);
            YOUDAO = new ThirdADPlatform("YOUDAO", 20);
            KWADAD = new ThirdADPlatform("KWADAD", 21);
            $VALUES = $values();
        }

        private ThirdADPlatform(String r1, int r2) {
            super(r1, r2);
        }

        public static ThirdADPlatform valueOf(String r1) {
            return (ThirdADPlatform) Enum.valueOf(ThirdADPlatform.class, r1);
        }

        public static ThirdADPlatform[] values() {
            return (ThirdADPlatform[]) $VALUES.clone();
        }
    }

    static {
        long r1 = 600000;
        if (TPDataManager.getInstance().isDebugMode() == true) goto L5;
        long r3 = 10800000;
    L6:
        ADAPTER_TIME_OUT_MILL = r3;
        if (TPDataManager.getInstance().isDebugMode() == true) goto L9;
        long r4 = 3600000;
    L10:
        ONE_HOUR_MILLIS = r4;
        if (TPDataManager.getInstance().isDebugMode() == true) goto L13;
        long r5 = 1800000;
    L14:
        HALF_HOUR_MILLIS = r5;
        SIGMOB_TIME = r4;
        KWAD_TIME = r5;
        MINTEGRAL_TIME = r4;
        FACEBOOK_TIME = r4;
        ADMOB_TIME = r4;
        UNITY_TIME = r4;
        PANGOLIN_TIME = 3 * r4;
        if (TPDataManager.getInstance().isDebugMode() == true) goto L17;
        r1 = r4 * 168;
    L17:
        VUNGLE_TIME = r1;
        TENGXUN_TIME = r5;
        return;
    L13:
        r5 = 600000;
        goto L14
    L9:
        r4 = 600000;
        goto L10
    L5:
        r3 = 600000;
        goto L6
    }

    public BaseTimeOutAdapter() {
        this.timeoutValue = ADAPTER_TIME_OUT_MILL;
    }

    public long getFirstLoadedTime() {
        return this.firstLoadedTime;
    }

    public long getTimeoutValue() {
        return this.timeoutValue;
    }

    protected boolean isAdsTimeOut() {
        if (((System.currentTimeMillis() - this.firstLoadedTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) <= this.timeoutValue) goto L5;
        return true;
    L5:
        return false;
    }

    protected boolean isAdsTimeOut(ThirdADPlatform r12) {
        switch(AnonymousClass1.$SwitchMap$com$tradplus$ads$base$util$BaseTimeOutAdapter$ThirdADPlatform[r12.ordinal()]) {
            case 1: goto L20;
            case 2: goto L20;
            case 3: goto L20;
            case 4: goto L20;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L11;
            case 9: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L20:
        StringBuilder r0 = new StringBuilder();
        r0.append("isAdsTimeOut: ");
        r0.append(r12.name());
        r0.append(":timeout:");
        long r5 = System.currentTimeMillis() - (this.firstLoadedTime + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        long r7 = ONE_HOUR_MILLIS;
        if (r5 <= r7) goto L23;
        boolean r13 = true;
    L24:
        r0.append(r13);
        Log.i("timeout", r0.toString());
        if (((System.currentTimeMillis() - this.firstLoadedTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) > r7) goto L32;
        return false;
    L32:
        return true;
    L23:
        r13 = false;
        goto L24
    L6:
        if (((System.currentTimeMillis() - this.firstLoadedTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) > ADAPTER_TIME_OUT_MILL) goto L29;
        return false;
    L29:
        return true;
    L11:
        if (((System.currentTimeMillis() - this.firstLoadedTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) > HALF_HOUR_MILLIS) goto L30;
        return false;
    L30:
        return true;
    L16:
        if (((System.currentTimeMillis() - this.firstLoadedTime) + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) > VUNGLE_TIME) goto L31;
        return false;
    L31:
        return true;
    }

    public void setFirstLoadedTime() {
        this.firstLoadedTime = System.currentTimeMillis();
    }

    public void setTimeoutValue(long r1) {
        this.timeoutValue = r1;
    }
}
