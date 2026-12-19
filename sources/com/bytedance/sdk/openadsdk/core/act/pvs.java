package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.browser.customtabs.d;
import com.bytedance.sdk.component.utils.Ju;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile boolean Jd = false;
    private static Boolean NB = null;
    private static int icD = -1;
    private static String pvs = null;
    private static ActServiceConnection sUS = null;
    private static int vG = -1;

    static {
    }

    private pvs() {
    }

    static /* synthetic */ int Jd(int r0) {
        vG = r0;
        return r0;
    }

    static /* synthetic */ ActServiceConnection Jd() {
        return sUS;
    }

    static /* synthetic */ boolean NB() {
        return Jd;
    }

    public static int icD() {
        return icD;
    }

    public static int icD(Context r1) {
        if (TextUtils.isEmpty(pvs(r1)) == true) goto L7;
        return 1;
    L7:
        return 0;
    }

    public static void icD(int r0) {
        vG = r0;
    }

    public static int pvs() {
        Boolean r0 = NB;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.booleanValue() == false) goto L9;
        return 1;
    L9:
        return 0;
    }

    static /* synthetic */ ActServiceConnection pvs(ActServiceConnection r0) {
        sUS = r0;
        return r0;
    }

    static /* synthetic */ Boolean pvs(Boolean r0) {
        NB = r0;
        return r0;
    }

    public static String pvs(final Context r10) {
        String r0 = pvs;
        if (r0 == null) goto L45;
        return r0;
    L45:
        PackageManager r1 = r10.getPackageManager();     // Catch: Throwable -> L41
        Intent r2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));     // Catch: Throwable -> L41
        ResolveInfo r3 = r1.resolveActivity(r2, 0);     // Catch: Throwable -> L41
        if (r3 == null) goto L8;
        String r4 = r3.activityInfo.packageName;     // Catch: Throwable -> L41
    L9:
        List<ResolveInfo> r5 = r1.queryIntentActivities(r2, 0);     // Catch: Throwable -> L41
        ArrayList r6 = new ArrayList();     // Catch: Throwable -> L41
        Iterator<ResolveInfo> r7 = r5.iterator();     // Catch: Throwable -> L41
    L11:
        if (r7.hasNext() == false) goto L16;
        ResolveInfo r8 = r7.next();     // Catch: Throwable -> L41
        Intent r9 = new Intent();     // Catch: Throwable -> L41
        r9.setAction("android.support.customtabs.action.CustomTabsService");     // Catch: Throwable -> L41
        r9.setPackage(r8.activityInfo.packageName);     // Catch: Throwable -> L41
        if (r1.resolveService(r9, 0) == null) goto L11;
        r6.add(r8.activityInfo.packageName);     // Catch: Throwable -> L41
        goto L11
    L16:
        if (r6.isEmpty() == false) goto L19;
        pvs = null;     // Catch: Throwable -> L41
    L27:
        if (TextUtils.isEmpty(pvs) == true) goto L44;
        monitor-enter(pvs.class);     // Catch: Throwable -> L41
    L38:
        th = move-exception;
        throw th;     // Catch: Throwable -> L41
    L31:
        if (Jd == true) goto L36;
        icD r11 = new AnonymousClass1(r10);     // Catch: Throwable -> L38
        if (sUS != null) goto L35;
        sUS = new ActServiceConnection(r11);     // Catch: Throwable -> L38
    L35:
        d.a(r10, pvs, sUS);     // Catch: Throwable -> L38
        Jd = true;     // Catch: Throwable -> L38
    L36:
        monitor-exit(pvs.class);     // Catch: Throwable -> L38
    L44:
        return pvs;
    L19:
        if (TextUtils.isEmpty(r4) == false) goto L21;
    L25:
        pvs = (String) r6.get(0);     // Catch: Throwable -> L41
        goto L27
    L21:
        if (pvs(r10, r2) == true) goto L25;
        if (r6.contains(r4) == false) goto L25;
        pvs = r4;     // Catch: Throwable -> L41
        goto L27
    L8:
        r4 = null;
    L41:
        th = move-exception;
        Ju.pvs("CustomTabsHelper", th.getMessage());
        goto L44
    }

    public static void pvs(int r0) {
        icD = r0;
    }

    private static boolean pvs(Context r3, Intent r4) {
        List<ResolveInfo> r5 = r3.getPackageManager().queryIntentActivities(r4, 64);     // Catch: RuntimeException -> L19
        if (r5.size() != 0) goto L6;
        return false;
    L6:
        Iterator<ResolveInfo> r6 = r5.iterator();     // Catch: RuntimeException -> L19
    L8:
        if (r6.hasNext() == false) goto L20;
        ResolveInfo r7 = r6.next();     // Catch: RuntimeException -> L19
        IntentFilter r1 = r7.filter;     // Catch: RuntimeException -> L19
        if (r1 == null) goto L8;
        if (r1.countDataAuthorities() == 0) goto L8;
        if (r1.countDataPaths() == 0) goto L8;
        if (r7.activityInfo == null) goto L8;
        return true;
    L20:
        return false;
    L19:
        Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
        goto L20
    }

    public static int vG() {
        return vG;
    }

    static /* synthetic */ int vG(int r0) {
        icD = r0;
        return r0;
    }
}
