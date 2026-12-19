package com.huawei.hms.push;

import android.app.Notification;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static n a(k r3) {
        n r0 = n.a;
        if (r3.w() >= 0) goto L5;
        return r0;
    L5:
        if (r3.w() < n.values().length) goto L7;
        return r0;
    L7:
        return n.values()[r3.w()];
    }

    public static void a(Notification.Builder r2, String r3, k r4) {
        Notification.BigTextStyle r0 = new Notification.BigTextStyle();
        if (TextUtils.isEmpty(r4.h()) == true) goto L6;
        r0.setBigContentTitle(r4.h());
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r3 = null;
    L10:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        r0.bigText(r3);
    L12:
        r2.setStyle(r0);
    }
}
