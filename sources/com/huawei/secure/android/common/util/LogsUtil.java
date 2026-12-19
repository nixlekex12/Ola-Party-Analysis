package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class LogsUtil {
    private static final Pattern a = null;

    private static class a extends Throwable {
        private String a;
        private Throwable b;
        private Throwable c;

        public a(Throwable r1) {
            this.c = r1;
        }

        public void a(String r1) {
            this.a = r1;
        }

        public void a(Throwable r1) {
            this.b = r1;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            Throwable r0 = this.b;
            if (r0 != this) goto L6;
            return null;
        L6:
            return r0;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable r0 = this.c;
            if (r0 != null) goto L6;
            return "";
        L6:
            String r1 = r0.getClass().getName();
            if (this.a == null) goto L14;
            String r2 = r1 + ": ";
            if (this.a.startsWith(r2) == false) goto L13;
            return this.a;
        L13:
            return r2 + this.a;
        L14:
            return r1;
        }
    }

    static {
        a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
    }

    public LogsUtil() {
    }

    private static String a(String r8) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return r8;
    L5:
        int r0 = r8.length();
        int r2 = 1;
        if (1 == r0) goto L8;
        StringBuilder r3 = new StringBuilder(r0);
        int r4 = 0;
    L10:
        if (r4 >= r0) goto L19;
        char r5 = r8.charAt(r4);
        if (a.matcher(String.valueOf(r5)).matches() == false) goto L17;
        if ((r2 % 2) != 0) goto L16;
        r5 = '*';
    L16:
        r2 = r2 + 1;
    L17:
        r3.append(r5);
        r4 = r4 + 1;
        goto L10
    L19:
        return r3.toString();
    L8:
        return String.valueOf('*');
    }

    private static String a(String r2, String r3) {
        StringBuilder r0 = new StringBuilder(512);
        if (TextUtils.isEmpty(r2) == true) goto L6;
        r0.append(r2);
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        r0.append(a(r3));
    L9:
        return r0.toString();
    }

    private static String a(String r2, boolean r3) {
        StringBuilder r0 = new StringBuilder(512);
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r3 == false) goto L6;
        r2 = a(r2);
    L6:
        r0.append(r2);
    L8:
        return r0.toString();
    }

    private static Throwable a(Throwable r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        a r0 = new a(r4);
        r0.setStackTrace(r4.getStackTrace());
        r0.a(b(r4.getMessage()));
        Throwable r5 = r4.getCause();
        a r1 = r0;
    L6:
        if (r5 == null) goto L8;
        a r2 = new a(r5);
        r2.setStackTrace(r5.getStackTrace());
        r2.a(b(r5.getMessage()));
        r1.a(r2);
        r5 = r5.getCause();
        r1 = r2;
        goto L6
    L8:
        return r0;
    }

    private static String b(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r2;
    L5:
        char[] r3 = r2.toCharArray();
        int r0 = 0;
    L7:
        if (r0 >= r3.length) goto L13;
        if ((r0 % 2) != 0) goto L11;
        r3[r0] = '*';
    L11:
        r0 = r0 + 1;
        goto L7
    L13:
        return new String(r3);
    }

    public static void d(String r0, String r1) {
        TextUtils.isEmpty(r1);
    }

    public static void d(String r0, String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        TextUtils.isEmpty(r2);
        return;
    }

    public static void d(String r0, String r1, String r2, Throwable r3) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        TextUtils.isEmpty(r2);
        return;
    }

    public static void d(String r0, String r1, Throwable r2) {
        TextUtils.isEmpty(r1);
    }

    public static void d(String r0, String r1, Throwable r2, boolean r3) {
        TextUtils.isEmpty(r1);
    }

    public static void d(String r0, String r1, boolean r2) {
        TextUtils.isEmpty(r1);
    }

    public static void e(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.e(r1, a(r2, false));
    }

    public static void e(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.e(r1, a(r2, r3));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void e(String r1, String r2, String r3, Throwable r4) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.e(r1, a(r2, r3), a(r4));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void e(String r1, String r2, Throwable r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.e(r1, a(r2, false), a(r3));
    }

    public static void e(String r1, String r2, Throwable r3, boolean r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.e(r1, a(r2, r4), a(r3));
    }

    public static void e(String r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.e(r1, a(r2, r3));
    }

    public static void i(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.i(r1, a(r2, false));
    }

    public static void i(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.i(r1, a(r2, r3));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void i(String r1, String r2, String r3, Throwable r4) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.i(r1, a(r2, r3), a(r4));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void i(String r1, String r2, Throwable r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.i(r1, a(r2, false), a(r3));
    }

    public static void i(String r1, String r2, Throwable r3, boolean r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.i(r1, a(r2, r4), a(r3));
    }

    public static void i(String r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.i(r1, a(r2, r3));
    }

    public static void w(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.w(r1, a(r2, false));
    }

    public static void w(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.w(r1, a(r2, r3));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void w(String r1, String r2, String r3, Throwable r4) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
    L7:
        Log.w(r1, a(r2, r3), a(r4));
        return;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L7;
    }

    public static void w(String r1, String r2, Throwable r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.w(r1, a(r2, false), a(r3));
    }

    public static void w(String r1, String r2, Throwable r3, boolean r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        if (r3 != null) goto L6;
        return;
    L6:
        Log.w(r1, a(r2, r4), a(r3));
    }

    public static void w(String r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.w(r1, a(r2, r3));
    }
}
