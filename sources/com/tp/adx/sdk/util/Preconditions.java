package com.tp.adx.sdk.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {

    public static final class NoThrow {
        public static volatile boolean a;

        public NoThrow() {
        }

        public static boolean checkArgument(boolean r4) {
            return Preconditions.a(r4, a, "Illegal argument", new Object[]{""});
        }

        public static boolean checkArgument(boolean r4, String r5) {
            return Preconditions.a(r4, a, r5, new Object[]{""});
        }

        public static boolean checkArgument(boolean r1, String r2, Object... r3) {
            return Preconditions.a(r1, a, r2, r3);
        }

        public static boolean checkNotNull(Object r4) {
            return Preconditions.a(r4, a, "Object can not be null.", new Object[]{""});
        }

        public static boolean checkNotNull(Object r4, String r5) {
            return Preconditions.a(r4, a, r5, new Object[]{""});
        }

        public static boolean checkNotNull(Object r1, String r2, Object... r3) {
            return Preconditions.a(r1, a, r2, r3);
        }

        public static boolean checkState(boolean r4) {
            return Preconditions.b(r4, a, "Illegal state.", new Object[]{""});
        }

        public static boolean checkState(boolean r4, String r5) {
            return Preconditions.b(r4, a, r5, new Object[]{""});
        }

        public static boolean checkState(boolean r1, String r2, Object... r3) {
            return Preconditions.b(r1, a, r2, r3);
        }

        public static boolean checkUiThread() {
            return Preconditions.a(a, "This method must be called from the UI thread.", new Object[]{""});
        }

        public static boolean checkUiThread(String r4) {
            return Preconditions.a(a, r4, new Object[]{""});
        }

        public static boolean checkUiThread(String r1, Object... r2) {
            return Preconditions.a(false, r1, r2);
        }

        public static void setStrictMode(boolean r0) {
            a = r0;
        }
    }

    public Preconditions() {
    }

    public static String a(String r2, Object... r3) {
        String r4 = String.valueOf(r2);
        return String.format(r4, r3);
    L5:
        e = move-exception;
        InnerLog.d("TradPlus preconditions had a format exception: " + e.getMessage());
        return r4;
    }

    public static boolean a(Object r0, boolean r1, String r2, Object... r3) {
        if (r0 == null) goto L5;
        return true;
    L5:
        String r4 = a(r2, r3);
        if (r1 == true) goto L10;
        InnerLog.d(r4);
        return false;
    L10:
        throw new NullPointerException(r4);
    }

    public static boolean a(boolean r2, String r3, Object... r4) {
        if (Looper.getMainLooper().equals(Looper.myLooper()) == false) goto L6;
        return true;
    L6:
        String r5 = a(r3, r4);
        if (r2 == true) goto L11;
        InnerLog.d(r5);
        return false;
    L11:
        throw new IllegalStateException(r5);
    }

    public static boolean a(boolean r0, boolean r1, String r2, Object... r3) {
        if (r0 == false) goto L5;
        return true;
    L5:
        String r4 = a(r2, r3);
        if (r1 == true) goto L10;
        InnerLog.d(r4);
        return false;
    L10:
        throw new IllegalArgumentException(r4);
    }

    public static boolean b(boolean r0, boolean r1, String r2, Object... r3) {
        if (r0 == false) goto L5;
        return true;
    L5:
        String r4 = a(r2, r3);
        if (r1 == true) goto L10;
        InnerLog.d(r4);
        return false;
    L10:
        throw new IllegalStateException(r4);
    }

    public static void checkArgument(boolean r4) {
        a(r4, true, "Illegal argument.", new Object[]{""});
    }

    public static void checkArgument(boolean r4, String r5) {
        a(r4, true, r5, new Object[]{""});
    }

    public static void checkArgument(boolean r1, String r2, Object... r3) {
        a(r1, true, r2, r3);
    }

    public static void checkNotNull(Object r4) {
        a(r4, true, "Object can not be null.", new Object[]{""});
    }

    public static void checkNotNull(Object r4, String r5) {
        a(r4, true, r5, new Object[]{""});
    }

    public static void checkNotNull(Object r1, String r2, Object... r3) {
        a(r1, true, r2, r3);
    }

    public static void checkState(boolean r4) {
        b(r4, true, "Illegal state.", new Object[]{""});
    }

    public static void checkState(boolean r4, String r5) {
        b(r4, true, r5, new Object[]{""});
    }

    public static void checkState(boolean r1, String r2, Object... r3) {
        b(r1, true, r2, r3);
    }

    public static void checkUiThread() {
        a(true, "This method must be called from the UI thread.", new Object[]{""});
    }

    public static void checkUiThread(String r4) {
        a(true, r4, new Object[]{""});
    }

    public static void checkUiThread(String r1, Object... r2) {
        a(true, r1, r2);
    }
}
