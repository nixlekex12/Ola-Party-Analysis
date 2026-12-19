package com.zing.zalo.zalosdk.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;

/* JADX INFO: loaded from: classes10.dex */
final class g {
    static Intent a(Context r2) {
        return a(r2, new Intent("com.zing.zalo.action.PlatformService").setPackage("com.zing.zalo").addCategory("android.intent.category.DEFAULT"));
    }

    private static Intent a(Context r3, Intent r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        ResolveInfo r1 = r3.getPackageManager().resolveService(r4, 0);
        if (r1 != null) goto L9;
        return null;
    L9:
        if (k.a(r3, r1.serviceInfo.packageName) == false) goto L11;
        return r4;
    L11:
        return null;
    }
}
