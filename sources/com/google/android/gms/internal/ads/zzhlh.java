package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhlh {
    private static String zza;

    public static String zza(Context r10) {
        String r0 = zza;
        if (r0 == null) goto L5;
        return r0;
    L5:
        PackageManager r1 = r10.getPackageManager();
        Intent r2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo r3 = r1.resolveActivity(r2, 0);
        if (r3 == null) goto L8;
        String r4 = r3.activityInfo.packageName;
    L9:
        List<ResolveInfo> r5 = r1.queryIntentActivities(r2, 0);
        ArrayList r6 = new ArrayList();
        Iterator<ResolveInfo> r7 = r5.iterator();
    L11:
        if (r7.hasNext() == false) goto L16;
        ResolveInfo r8 = r7.next();
        Intent r9 = new Intent();
        r9.setAction("android.support.customtabs.action.CustomTabsService");
        r9.setPackage(r8.activityInfo.packageName);
        if (r1.resolveService(r9, 0) == null) goto L11;
        r6.add(r8.activityInfo.packageName);
        goto L11
    L16:
        if (r6.isEmpty() == false) goto L19;
        zza = null;
    L55:
        return zza;
    L19:
        if (r6.size() != 1) goto L23;
        String r11 = (String) r6.get(0);
    L21:
        zza = r11;
        goto L55
    L23:
        if (TextUtils.isEmpty(r4) == false) goto L56;
    L45:
        r11 = "com.android.chrome";
        if (r6.contains("com.android.chrome") == true) goto L21;
        r11 = "com.chrome.beta";
        if (r6.contains("com.chrome.beta") == true) goto L21;
        r11 = "com.chrome.dev";
        if (r6.contains("com.chrome.dev") == false) goto L55;
    L56:
        List<ResolveInfo> r12 = r10.getPackageManager().queryIntentActivities(r2, 64);     // Catch: RuntimeException -> L41
        if (r12 == null) goto L43;
        if (r12.size() == 0) goto L43;
        Iterator<ResolveInfo> r13 = r12.iterator();     // Catch: RuntimeException -> L41
    L31:
        if (r13.hasNext() == false) goto L43;
        ResolveInfo r14 = r13.next();     // Catch: RuntimeException -> L41
        IntentFilter r15 = r14.filter;     // Catch: RuntimeException -> L41
        if (r15 == null) goto L31;
        if (r15.countDataAuthorities() == 0) goto L31;
        if (r15.countDataPaths() == 0) goto L31;
        if (r14.activityInfo == null) goto L31;
    L43:
        if (r6.contains(r4) == false) goto L45;
        zza = r4;
    L41:
        Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
        goto L43
    L8:
        r4 = null;
        goto L9
    }
}
