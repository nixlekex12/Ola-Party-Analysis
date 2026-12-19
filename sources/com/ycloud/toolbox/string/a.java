package com.ycloud.toolbox.string;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static String a(byte[] r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        int r3 = r5[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r3 >= 16) goto L10;
        r0.append("0");
    L10:
        r0.append(Integer.toHexString(r3));
        r2 = r2 + 1;
        goto L6
    L12:
        return r0.toString();
    }
}
