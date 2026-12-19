package com.yy.mediaframework.utils;

import com.yy.mediaframework.model.YYMediaSample;

/* JADX INFO: loaded from: classes9.dex */
public class DumpUtil {
    public DumpUtil() {
    }

    public static String toString(YYMediaSample r0) {
        return new StringBuilder().toString();
    }

    public static String toString(float[] r6) {
        StringBuilder r0 = new StringBuilder();
        if (r6 == null) goto L14;
        if (r6.length <= 0) goto L14;
        r0.append("\n");
        int r2 = (int) Math.sqrt(r6.length);
        int r3 = 0;
    L8:
        if (r3 >= r6.length) goto L14;
        r0.append(r6[r3]);
        r0.append(", ");
        r3 = r3 + 1;
        if ((r3 % r2) == 0) goto L11;
        r0.append(", ");
        goto L8
    L11:
        r0.append("\n");
    L14:
        return r0.toString();
    }
}
