package com.tradplus.ads.common;

import android.os.Looper;
import com.tradplus.ads.common.util.LogUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {

    public static final class NoThrow {
        private static volatile boolean sStrictMode;

        static {
        }

        public NoThrow() {
        }

        public static boolean checkArgument(boolean r4) {
            return Preconditions.access$000(r4, sStrictMode, "Illegal argument", new Object[]{""});
        }

        public static boolean checkArgument(boolean r4, String r5) {
            return Preconditions.access$000(r4, sStrictMode, r5, new Object[]{""});
        }

        public static boolean checkArgument(boolean r1, String r2, Object... r3) {
            return Preconditions.access$000(r1, sStrictMode, r2, r3);
        }

        public static boolean checkNotNull(Object r4) {
            return Preconditions.access$200(r4, sStrictMode, "Object can not be null.", new Object[]{""});
        }

        public static boolean checkNotNull(Object r4, String r5) {
            return Preconditions.access$200(r4, sStrictMode, r5, new Object[]{""});
        }

        public static boolean checkNotNull(Object r1, String r2, Object... r3) {
            return Preconditions.access$200(r1, sStrictMode, r2, r3);
        }

        public static boolean checkState(boolean r4) {
            return Preconditions.access$100(r4, sStrictMode, "Illegal state.", new Object[]{""});
        }

        public static boolean checkState(boolean r4, String r5) {
            return Preconditions.access$100(r4, sStrictMode, r5, new Object[]{""});
        }

        public static boolean checkState(boolean r1, String r2, Object... r3) {
            return Preconditions.access$100(r1, sStrictMode, r2, r3);
        }

        public static boolean checkUiThread() {
            return Preconditions.access$300(sStrictMode, "This method must be called from the UI thread.", new Object[]{""});
        }

        public static boolean checkUiThread(String r4) {
            return Preconditions.access$300(sStrictMode, r4, new Object[]{""});
        }

        public static boolean checkUiThread(String r1, Object... r2) {
            return Preconditions.access$300(false, r1, r2);
        }

        public static void setStrictMode(boolean r0) {
            sStrictMode = r0;
        }
    }

    private Preconditions() {
    }

    static /* synthetic */ boolean access$000(boolean r0, boolean r1, String r2, Object[] r3) {
        return checkArgumentInternal(r0, r1, r2, r3);
    }

    static /* synthetic */ boolean access$100(boolean r0, boolean r1, String r2, Object[] r3) {
        return checkStateInternal(r0, r1, r2, r3);
    }

    static /* synthetic */ boolean access$200(Object r0, boolean r1, String r2, Object[] r3) {
        return checkNotNullInternal(r0, r1, r2, r3);
    }

    static /* synthetic */ boolean access$300(boolean r0, String r1, Object[] r2) {
        return checkUiThreadInternal(r0, r1, r2);
    }

    public static void checkArgument(boolean r4) {
        checkArgumentInternal(r4, true, "Illegal argument.", new Object[]{""});
    }

    public static void checkArgument(boolean r4, String r5) {
        checkArgumentInternal(r4, true, r5, new Object[]{""});
    }

    public static void checkArgument(boolean r1, String r2, Object... r3) {
        checkArgumentInternal(r1, true, r2, r3);
    }

    private static boolean checkArgumentInternal(boolean r0, boolean r1, String r2, Object... r3) {
        if (r0 == false) goto L5;
        return true;
    L5:
        String r4 = format(r2, r3);
        if (r1 == true) goto L10;
        LogUtil.show(r4);
        return false;
    L10:
        throw new IllegalArgumentException(r4);
    }

    public static void checkNotNull(Object r4) {
        checkNotNullInternal(r4, true, "Object can not be null.", new Object[]{""});
    }

    public static void checkNotNull(Object r4, String r5) {
        checkNotNullInternal(r4, true, r5, new Object[]{""});
    }

    public static void checkNotNull(Object r1, String r2, Object... r3) {
        checkNotNullInternal(r1, true, r2, r3);
    }

    private static boolean checkNotNullInternal(Object r0, boolean r1, String r2, Object... r3) {
        if (r0 == null) goto L5;
        return true;
    L5:
        String r4 = format(r2, r3);
        if (r1 == true) goto L10;
        LogUtil.show(r4);
        return false;
    L10:
        throw new NullPointerException(r4);
    }

    public static void checkState(boolean r4) {
        checkStateInternal(r4, true, "Illegal state.", new Object[]{""});
    }

    public static void checkState(boolean r4, String r5) {
        checkStateInternal(r4, true, r5, new Object[]{""});
    }

    public static void checkState(boolean r1, String r2, Object... r3) {
        checkStateInternal(r1, true, r2, r3);
    }

    private static boolean checkStateInternal(boolean r0, boolean r1, String r2, Object... r3) {
        if (r0 == false) goto L5;
        return true;
    L5:
        String r4 = format(r2, r3);
        if (r1 == true) goto L10;
        LogUtil.show(r4);
        return false;
    L10:
        throw new IllegalStateException(r4);
    }

    public static void checkUiThread() {
        checkUiThreadInternal(true, "This method must be called from the UI thread.", new Object[]{""});
    }

    public static void checkUiThread(String r4) {
        checkUiThreadInternal(true, r4, new Object[]{""});
    }

    public static void checkUiThread(String r1, Object... r2) {
        checkUiThreadInternal(true, r1, r2);
    }

    private static boolean checkUiThreadInternal(boolean r2, String r3, Object... r4) {
        if (Looper.getMainLooper().equals(Looper.myLooper()) == false) goto L6;
        return true;
    L6:
        String r5 = format(r3, r4);
        if (r2 == true) goto L11;
        LogUtil.show(r5);
        return false;
    L11:
        throw new IllegalStateException(r5);
    }

    private static String format(String r2, Object... r3) {
        String r4 = String.valueOf(r2);
        return String.format(r4, r3);
    L5:
        e = move-exception;
        LogUtil.show("TradPlus preconditions had a format exception: " + e.getMessage());
        return r4;
    }
}
