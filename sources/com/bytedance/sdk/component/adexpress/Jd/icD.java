package com.bytedance.sdk.component.adexpress.Jd;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static boolean pvs(Context r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (TextUtils.getLayoutDirectionFromLocale(r3.getResources().getConfiguration().locale) != 1) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == true) goto L12;
        return false;
    L12:
        if ((r3.getApplicationInfo().flags & 4194304) != 4194304) goto L14;
        return true;
    L14:
        return false;
    L8:
        r1 = false;
        goto L9
    }
}
