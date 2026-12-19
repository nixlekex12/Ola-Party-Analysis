package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ac {
    public static AbstractPushManager a(Context r0, c r1) {
        return b(r0, r1);
    }

    private static AbstractPushManager b(Context r3, c r4) {
        j.a r5 = j.m241a(r4);
        if (r5 != null) goto L5;
        return null;
    L5:
        if (TextUtils.isEmpty(r5.a) == false) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r5.b) == false) goto L9;
        return null;
    L9:
        return (AbstractPushManager) com.xiaomi.push.z.a(r5.a, r5.b, new Object[]{r3});
    }
}
