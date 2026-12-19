package com.yy.hiyo.im;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class v {
    public static String a(String r1, String r2) {
        return r1 + "_" + r2;
    }

    public static String b(String r5, Map<String, String> r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r6 != null) goto L7;
        return r5;
    L7:
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
        Iterator<String> r2 = r6.keySet().iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        String r3 = r2.next();
        if (r1 == 0) goto L13;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L13:
        r0.append(r3);
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r6.get(r3));
        r1 = r1 + 1;
        goto L9
    L15:
        if (r5.contains("?") == false) goto L18;
        return r5 + ContainerUtils.FIELD_DELIMITER + r0.toString();
    L18:
        return r5 + "?" + r0.toString();
    }

    @Deprecated
    public static String c(String r4) {
        return "s_11_" + com.yy.appbase.account.b.n() + "_" + r4;
    }

    public static String d(String r4) {
        return "s_11_" + com.yy.appbase.account.b.n() + "_" + r4;
    }

    public static String e(long r4, long r6) {
        StringBuilder r0 = new StringBuilder("s_");
        if (r4 < r6) goto L5;
        long r2 = r6;
    L6:
        if (r4 > r6) goto L8;
        r4 = r6;
    L8:
        r0.append(r2);
        r0.append("_");
        r0.append(r4);
        return r0.toString();
    L5:
        r2 = r4;
        goto L6
    }
}
