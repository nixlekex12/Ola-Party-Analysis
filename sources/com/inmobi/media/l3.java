package com.inmobi.media;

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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class l3 {

    @NotNull
    public static final l3 a = null;

    @Nullable
    public static String b;

    static {
        a = new l3();
    }

    public l3() {
    }

    @JvmStatic
    @Nullable
    public static final String a(@Nullable Context r14) {
        if (r14 == null) goto L45;
        if (b != null) goto L45;
        PackageManager r4 = r14.getPackageManager();     // Catch: Exception -> L46
        Intent r5 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com"));     // Catch: Exception -> L46
        ResolveInfo r7 = r4.resolveActivity(r5, 0);     // Catch: Exception -> L46
        if (r7 == null) goto L10;
        String r8 = r7.activityInfo.packageName;     // Catch: Exception -> L46
    L11:
        List<ResolveInfo> r9 = r4.queryIntentActivities(r5, 0);     // Catch: Exception -> L46
        Intrinsics.checkNotNullExpressionValue(r9, "pm.queryIntentActivities(activityIntent, 0)");     // Catch: Exception -> L46
        ArrayList r10 = new ArrayList();     // Catch: Exception -> L46
        Iterator<T> r11 = r9.iterator();     // Catch: Exception -> L46
    L13:
        if (r11.hasNext() == false) goto L18;
        ResolveInfo r12 = (ResolveInfo) r11.next();     // Catch: Exception -> L46
        Intent r13 = new Intent();     // Catch: Exception -> L46
        r13.setAction("android.support.customtabs.action.CustomTabsService");     // Catch: Exception -> L46
        r13.setPackage(r12.activityInfo.packageName);     // Catch: Exception -> L46
        if (r4.resolveService(r13, 0) == null) goto L13;
        String r15 = r12.activityInfo.packageName;     // Catch: Exception -> L46
        Intrinsics.checkNotNullExpressionValue(r15, "info.activityInfo.packageName");     // Catch: Exception -> L46
        r10.add(r15);     // Catch: Exception -> L46
        goto L13
    L18:
        if (r10.isEmpty() == false) goto L21;
        b = null;     // Catch: Exception -> L46
        goto L43
    L21:
        if (r10.size() != 1) goto L24;
        b = (String) r10.get(0);     // Catch: Exception -> L46
        goto L43
    L24:
        if (TextUtils.isEmpty(r8) == true) goto L31;
        if (a.a(r14, r5) == true) goto L31;
        if (kotlin.collections.r.Y(r10, r8) == false) goto L31;
        b = r8;     // Catch: Exception -> L46
    L31:
        if (r10.contains("com.android.chrome") == false) goto L34;
        b = "com.android.chrome";     // Catch: Exception -> L46
        goto L43
    L34:
        if (r10.contains("com.chrome.beta") == false) goto L37;
        b = "com.chrome.beta";     // Catch: Exception -> L46
        goto L43
    L37:
        if (r10.contains("com.chrome.dev") == false) goto L40;
        b = "com.chrome.dev";     // Catch: Exception -> L46
        goto L43
    L40:
        if (r10.contains("com.google.android.apps.chrome") == false) goto L43;
        b = "com.google.android.apps.chrome";     // Catch: Exception -> L46
        goto L43
    L10:
        r8 = null;
    L43:
        return b;
    L45:
        return b;
    }

    public final boolean a(Context r3, Intent r4) {
        List<ResolveInfo> r5 = r3.getPackageManager().queryIntentActivities(r4, 64);     // Catch: RuntimeException -> L18
        Intrinsics.checkNotNullExpressionValue(r5, "pm.queryIntentActivities…LVED_FILTER\n            )");     // Catch: RuntimeException -> L18
        Iterator<T> r6 = r5.iterator();     // Catch: RuntimeException -> L18
    L4:
        if (r6.hasNext() == false) goto L35;
        ResolveInfo r7 = (ResolveInfo) r6.next();     // Catch: RuntimeException -> L18
        IntentFilter r0 = r7.filter;     // Catch: RuntimeException -> L18
        if (r0 == null) goto L4;
        if (r0.countDataAuthorities() == 0) goto L4;
        if (r0.countDataPaths() == 0) goto L4;
        if (r7.activityInfo == null) goto L4;
        return true;
    L35:
        return false;
    L18:
        Log.e("l3", "Runtime exception while getting specialized handlers");
        return false;
    }
}
