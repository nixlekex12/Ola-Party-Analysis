package com.appsflyer;

import android.app.Application;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.NonNull;
import com.appsflyer.internal.AFa1dSDK;
import com.appsflyer.internal.AFb1lSDK;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;

/* JADX INFO: loaded from: classes.dex */
public class AFLogger {
    private static final long AFInAppEventType = 0;

    public static final enum LogLevel extends Enum<LogLevel> {
        public static final LogLevel DEBUG = null;
        public static final LogLevel ERROR = null;
        public static final LogLevel INFO = null;
        public static final LogLevel NONE = null;
        public static final LogLevel VERBOSE = null;
        public static final LogLevel WARNING = null;
        private static final /* synthetic */ LogLevel[] values = null;
        private int valueOf;

        static {
            LogLevel r0 = new LogLevel("NONE", 0, 0);
            NONE = r0;
            LogLevel r1 = new LogLevel("ERROR", 1, 1);
            ERROR = r1;
            LogLevel r3 = new LogLevel("WARNING", 2, 2);
            WARNING = r3;
            LogLevel r5 = new LogLevel("INFO", 3, 3);
            INFO = r5;
            LogLevel r7 = new LogLevel("DEBUG", 4, 4);
            DEBUG = r7;
            LogLevel r9 = new LogLevel("VERBOSE", 5, 5);
            VERBOSE = r9;
            values = new LogLevel[]{r0, r1, r3, r5, r7, r9};
        }

        private LogLevel(String r1, int r2, int r3) {
            super(r1, r2);
            this.valueOf = r3;
        }

        public static LogLevel valueOf(String r1) {
            return (LogLevel) Enum.valueOf(LogLevel.class, r1);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) values.clone();
        }

        public final int getLevel() {
            return this.valueOf;
        }
    }

    static {
        AFInAppEventType = System.currentTimeMillis();
    }

    public AFLogger() {
    }

    public static void AFKeystoreWrapper(String r2) {
        AFKeystoreWrapper();
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName("F", r2);
    }

    private static boolean AFKeystoreWrapper() {
        return AppsFlyerProperties.getInstance().isLogsDisabledCompletely();
    }

    public static void afDebugLog(String r2) {
        values(LogLevel.DEBUG);
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName("D", valueOf(r2, true));
    }

    public static void afErrorLog(String r2, Throwable r3) {
        afErrorLog(r2, r3, true, false, true);
    }

    public static void afErrorLog(String r1, Throwable r2, boolean r3) {
        afErrorLog(r1, r2, true, r3, true);
    }

    public static void afErrorLog(String r1, Throwable r2, boolean r3, boolean r4) {
        afErrorLog(r1, r2, true, r3, r4);
    }

    public static void afErrorLog(String r5, Throwable r6, boolean r7, boolean r8, boolean r9) {
        if (r5 != null) goto L6;
        StringBuilder r10 = new StringBuilder();
        r10.append(r6.getClass().getSimpleName());
        r10.append(" at ");
        r10.append(r6.getStackTrace()[0].toString());
        r5 = r10.toString();
    L6:
        if (values(LogLevel.ERROR) == false) goto L10;
        String r11 = valueOf(r5, false);
        if (r8 == false) goto L10;
        Log.e("AppsFlyer_6.11.2", r11, r6);
    L10:
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName(r6);
        Application r12 = AFb1lSDK.valueOf;
        if (r12 == null) goto L17;
        SharedPreferences.Editor r13 = AFa1dSDK.AFInAppEventParameterName(r12).edit();
        Application r14 = AFb1lSDK.valueOf;
        if (r14 != null) goto L15;
        long r1 = -1;
    L16:
        r13.putLong("exception_number", r1 + 1).apply();
        goto L17
    L15:
        r1 = AFa1dSDK.AFInAppEventParameterName(r14).getLong("exception_number", 0);
    L17:
        if (r9 == false) goto L20;
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().onDeepLinking().AFKeystoreWrapper(r6, r5);
        return;
    }

    @Deprecated
    public static void afErrorLog(Throwable r1) {
        afErrorLogForExcManagerOnly(ChangedBindAccount.PayPlatform.UNKNOWN, r1);
    }

    public static void afErrorLogForExcManagerOnly(String r1, Throwable r2) {
        afErrorLogForExcManagerOnly(r1, r2, false);
    }

    public static void afErrorLogForExcManagerOnly(String r1, Throwable r2, boolean r3) {
        afErrorLog(r1, r2, false, false, !r3);
    }

    public static void afInfoLog(String r1) {
        afInfoLog(r1, true);
    }

    public static void afInfoLog(String r2, boolean r3) {
        if (values(LogLevel.INFO) == false) goto L5;
        Log.i("AppsFlyer_6.11.2", valueOf(r2, false));
    L5:
        if (r3 == false) goto L8;
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName("I", valueOf(r2, true));
        return;
    }

    public static void afRDLog(String r2) {
        values(LogLevel.VERBOSE);
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName("V", valueOf(r2, true));
    }

    public static void afWarnLog(String r0) {
        valueOf(r0);
    }

    @NonNull
    private static String valueOf(String r4, boolean r5) {
        if (r4 != null) goto L4;
        r4 = "null";
    L4:
        if (r5 == false) goto L6;
    L9:
        StringBuilder r6 = new StringBuilder("(");
        r6.append(System.currentTimeMillis() - AFInAppEventType);
        r6.append(") [");
        r6.append(Thread.currentThread().getName());
        r6.append("] ");
        r6.append(r4);
        return r6.toString();
    L6:
        if (LogLevel.VERBOSE.getLevel() <= AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) goto L9;
        return r4;
    }

    public static void valueOf(String r2) {
        if (values(LogLevel.WARNING) == false) goto L5;
        Log.w("AppsFlyer_6.11.2", valueOf(r2, false));
    L5:
        AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().getLevel().AFInAppEventParameterName("W", valueOf(r2, true));
    }

    private static boolean values(LogLevel r3) {
        if (r3.getLevel() > AppsFlyerProperties.getInstance().getInt("logLevel", LogLevel.NONE.getLevel())) goto L6;
        return true;
    L6:
        return false;
    }
}
