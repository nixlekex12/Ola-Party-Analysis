package com.huawei.hms.base.ui;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final Pattern a = null;

    static {
        a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");
    }

    public static String a(String r8) {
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

    public static String a(String r2, boolean r3) {
        StringBuilder r0 = new StringBuilder(512);
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r3 == false) goto L6;
        r2 = a(r2);
    L6:
        r0.append(r2);
    L8:
        return r0.toString();
    }

    public static void a(String r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.e(r1, a(r2, false));
    }

    public static void a(String r1, String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        Log.e(r1, a(r2, r3));
    }
}
