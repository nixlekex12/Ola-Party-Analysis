package com.xiaomi.push;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    static final char[] a = null;

    static {
        a = "0123456789ABCDEF".toCharArray();
    }

    public static String a(byte[] r5, int r6, int r7) {
        StringBuilder r0 = new StringBuilder(r7 * 2);
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L6;
        int r2 = r5[r6 + r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        char[] r3 = a;
        r0.append(r3[r2 >> 4]);
        r0.append(r3[r2 & 15]);
        r1 = r1 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static boolean a(Context r0) {
        return l.f603a;
    }
}
