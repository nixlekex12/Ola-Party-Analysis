package com.bytedance.sdk.component.utils;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qh {
    public static boolean icD(List<?> r0) {
        if (pvs(r0) == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean pvs(List<?> r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.size() == 0) goto L10;
        return false;
    L10:
        return true;
    }
}
