package com.yy.hiyo.module.handlefileIntent.common;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static int a = 45217;
    private static int b = 63486;
    private static final char[] c = null;
    private static char[] d;
    private static final int[] e = null;

    static {
        char[] r1 = {21834, 33453, 25830, 25645, 34558, 21457, 22134, 21704, 20987, 21888, 22403, 22920, 25343, 21734, 21866, 26399, 28982, 25746, 22604, 25366, 26132, 21387, 21277};
        c = r1;
        d = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'W', 'X', 'Y', 'Z'};
        e = new int[r1.length + 1];
        int r0 = 0;
    L3:
        char[] r2 = c;
        if (r0 >= r2.length) goto L6;
        e[r0] = d(r2[r0]);
        r0 = r0 + 1;
        goto L3
    L6:
        e[r2.length] = b;
    }

    private static char a(char r3, char r4) {
        if (r3 >= 'a') goto L5;
    L8:
        if (r3 >= 'A') goto L10;
    L12:
        int r5 = d(r3);
        if (r5 >= a) goto L15;
    L19:
        return r4;
    L15:
        if (r5 > b) goto L19;
        return d[b(r5, e)];
    L10:
        if (r3 > 'Z') goto L12;
        return r3;
    L5:
        if (r3 > 'z') goto L8;
        return (char) ((r3 - 'a') + 65);
    }

    private static int b(int r2, int[] r3) {
        return c(r2, r3, 0, r3.length - 1);
    }

    private static int c(int r2, int[] r3, int r4, int r5) {
        int r0 = (r4 + r5) / 2;
        if (r0 == r4) goto L12;
        int r1 = r3[r0];
        if (r1 == r2) goto L12;
        if (r1 <= r2) goto L9;
        r5 = r0;
    L11:
        return c(r2, r3, r4, r5);
    L9:
        r4 = r0;
    L12:
        return r0;
    }

    private static int d(char r3) {
        byte[] r4 = ("" + r3).getBytes("GB2312");     // Catch: Exception -> L9
        if (r4.length >= 2) goto L6;
        return 0;
    L6:
        return ((r4[0] << 8) & 65280) + (r4[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L9:
        return 0;
    }

    @NonNull
    public static String e(String r1) {
        return f(r1, '#');
    }

    @NonNull
    public static String f(String r3, char r4) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L8:
        if (r1 >= r3.length()) goto L11;
        r0.append(a(r3.charAt(r1), r4));
        r1 = r1 + 1;
        goto L8
    L11:
        return r0.toString();
    L5:
        return "" + r4;
    }
}
