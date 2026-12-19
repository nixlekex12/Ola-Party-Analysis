package com.chad.library.adapter.base.util;

/* JADX INFO: loaded from: classes2.dex */
public class TouchEventUtil {
    public TouchEventUtil() {
    }

    public static String getTouchAction(int r2) {
        String r0 = "Unknow:id=" + r2;
        if (r2 != 0) goto L5;
        return "ACTION_DOWN";
    L5:
        if (r2 != 1) goto L7;
        return "ACTION_UP";
    L7:
        if (r2 != 2) goto L9;
        return "ACTION_MOVE";
    L9:
        if (r2 != 3) goto L11;
        return "ACTION_CANCEL";
    L11:
        if (r2 != 4) goto L23;
        return "ACTION_OUTSIDE";
    L23:
        return r0;
    }
}
