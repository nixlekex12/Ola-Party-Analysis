package com.bytedance.sdk.component.pvs;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class ZhG {
    private static boolean pvs;

    static String pvs() {
        return "";
    }

    static String pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return "{\"code\":1}";
    L7:
        if (pvs == false) goto L9;
        String r0 = r3.substring(1, r3.length() - 1);
    L10:
        String r4 = "{\"code\":1,\"__data\":".concat(String.valueOf(r3));
        if (r0.isEmpty() == true) goto L14;
        return r4 + "," + r0 + "}";
    L14:
        return r4 + "}";
    L9:
        r0 = "";
        goto L10
    }

    static String pvs(Throwable r2) {
        StringBuilder r0 = new StringBuilder("{\"code\":");
        if ((r2 instanceof cR) == false) goto L5;
        int r3 = ((cR) r2).pvs;
    L6:
        r0.append(r3);
        r0.append("}");
        return r0.toString();
    L5:
        r3 = 0;
        goto L6
    }

    static void pvs(boolean r0) {
        pvs = r0;
    }
}
