package com.appsflyer.internal;

import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1jSDK {

    static final enum AFa1wSDK extends Enum<AFa1wSDK> {
        public static final AFa1wSDK AFInAppEventParameterName = null;
        public static final AFa1wSDK AFInAppEventType = null;
        private static final /* synthetic */ AFa1wSDK[] valueOf = null;
        public static final AFa1wSDK values = null;

        static {
            AFa1wSDK r0 = new AFa1wSDK("NONE", 0);
            AFInAppEventType = r0;
            AFa1wSDK r1 = new AFa1wSDK("FIRST", 1);
            values = r1;
            AFa1wSDK r3 = new AFa1wSDK("ALL", 2);
            AFInAppEventParameterName = r3;
            valueOf = new AFa1wSDK[]{r0, r1, r3};
        }

        private AFa1wSDK(String r1, int r2) {
            super(r1, r2);
        }

        public static AFa1wSDK valueOf(String r1) {
            return (AFa1wSDK) Enum.valueOf(AFa1wSDK.class, r1);
        }

        public static AFa1wSDK[] values() {
            return (AFa1wSDK[]) valueOf.clone();
        }
    }

    static final enum AFa1xSDK extends Enum<AFa1xSDK> {
        private static AFa1xSDK AFInAppEventParameterName;
        private static AFa1xSDK AFInAppEventType;
        private static AFa1xSDK AFKeystoreWrapper;
        private static AFa1xSDK AFLogger;
        private static final /* synthetic */ AFa1xSDK[] afErrorLog = null;
        private static AFa1xSDK valueOf;
        String values;

        static {
            AFInAppEventParameterName = new AFa1xSDK(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, "uk");
            valueOf = new AFa1xSDK("ACCELEROMETER", 1, "am");
            AFInAppEventType = new AFa1xSDK("MAGNETOMETER", 2, "mm");
            AFKeystoreWrapper = new AFa1xSDK("RESERVED", 3, "rs");
            AFa1xSDK r0 = new AFa1xSDK("GYROSCOPE", 4, "gs");
            AFLogger = r0;
            afErrorLog = new AFa1xSDK[]{AFInAppEventParameterName, valueOf, AFInAppEventType, AFKeystoreWrapper, r0};
        }

        private AFa1xSDK(String r1, int r2, String r3) {
            super(r1, r2);
            this.values = r3;
        }

        public static AFa1xSDK valueOf(String r1) {
            return (AFa1xSDK) Enum.valueOf(AFa1xSDK.class, r1);
        }

        public static AFa1xSDK[] values() {
            return (AFa1xSDK[]) afErrorLog.clone();
        }
    }

    static final enum AFa1ySDK extends Enum<AFa1ySDK> {
        private static AFa1ySDK AFInAppEventParameterName;
        private static AFa1ySDK AFInAppEventType;
        private static AFa1ySDK AFKeystoreWrapper;
        private static final /* synthetic */ AFa1ySDK[] afInfoLog = null;
        private static AFa1ySDK valueOf;
        public static final AFa1ySDK values = null;
        private int afDebugLog;

        static {
            AFInAppEventType = new AFa1ySDK(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            AFInAppEventParameterName = new AFa1ySDK("ACCELEROMETER", 1, 1);
            AFa1ySDK r0 = new AFa1ySDK("MAGNETOMETER", 2, 2);
            values = r0;
            AFKeystoreWrapper = new AFa1ySDK("RESERVED", 3, 3);
            AFa1ySDK r1 = new AFa1ySDK("GYROSCOPE", 4, 4);
            valueOf = r1;
            afInfoLog = new AFa1ySDK[]{AFInAppEventType, AFInAppEventParameterName, r0, AFKeystoreWrapper, r1};
        }

        private AFa1ySDK(String r1, int r2, int r3) {
            super(r1, r2);
            this.afDebugLog = r3;
        }

        public static AFa1ySDK valueOf(String r1) {
            return (AFa1ySDK) Enum.valueOf(AFa1ySDK.class, r1);
        }

        public static AFa1ySDK[] values() {
            return (AFa1ySDK[]) afInfoLog.clone();
        }
    }

    public AFf1jSDK() {
    }

    @VisibleForTesting
    static List<BigDecimal> valueOf(Object r5) {
        ArrayList r6 = (ArrayList) r5;
        Float r0 = (Float) r6.get(0);
        Float r1 = (Float) r6.get(1);
        Float r7 = (Float) r6.get(2);
        ArrayList r2 = new ArrayList();
        r2.add(BigDecimal.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r0.toString())));     // Catch: ParseException -> L5
        r2.add(BigDecimal.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r1.toString())));     // Catch: ParseException -> L5
        r2.add(BigDecimal.valueOf(AFc1uSDK.AFa1ySDK.AFKeystoreWrapper(r7.toString())));     // Catch: ParseException -> L5
    L7:
        return r2;
    L5:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("failed to parse string to number", e);
        goto L7
    }
}
