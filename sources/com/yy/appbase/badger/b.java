package com.yy.appbase.badger;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static List<ResolveInfo> a(Context r1, Intent r2) {
        List<ResolveInfo> r3 = r1.getPackageManager().queryBroadcastReceivers(r2, 0);
        if (r3 == null) goto L6;
        return r3;
    L6:
        return Collections.emptyList();
    }

    public static void b(Context r3, Intent r4) throws ShortcutBadgeException {
        boolean r1 = false;
        if (Build.VERSION.SDK_INT < 26) goto L8;
        Intent r0 = new Intent(r4);
        r0.setAction("com.yy.hiyo.BADGE_COUNT_UPDATE");
        c(r3, r0);     // Catch: ShortcutBadgeException -> L7
        r1 = true;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        c(r3, r4);
    }

    public static void c(Context r3, Intent r4) throws ShortcutBadgeException {
        List<ResolveInfo> r0 = a(r3, r4);
        if (r0.size() != 0) goto L5;
        return;
    L5:
        Iterator<ResolveInfo> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        ResolveInfo r2 = r1.next();
        Intent r5 = new Intent(r4);
        if (r2 == null) goto L7;
        r5.setPackage(r2.resolvePackageName);
        r3.sendBroadcast(r5);
        goto L7
    }
}
