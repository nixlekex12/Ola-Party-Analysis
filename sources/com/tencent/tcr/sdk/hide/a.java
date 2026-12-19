package com.tencent.tcr.sdk.hide;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static int a() {
        String r0 = com.tencent.component.utils.h.a("log.tag.tcr.log-level", null);
        if (TextUtils.equals(r0, "V") == false) goto L6;
        return 2;
    L6:
        if (TextUtils.equals(r0, "D") == false) goto L9;
        return 3;
    L9:
        if (TextUtils.equals(r0, "I") == false) goto L12;
    L17:
        return 4;
    L12:
        if (TextUtils.equals(r0, "W") == false) goto L15;
        return 5;
    L15:
        if (TextUtils.equals(r0, "E") == false) goto L17;
        return 6;
    }
}
