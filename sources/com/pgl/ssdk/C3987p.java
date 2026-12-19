package com.pgl.ssdk;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.pgl.ssdk.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3987p {
    private static AccessibilityManager a = null;
    private static int b = -1;

    public static int a() {
        return b;
    }

    public static void a(Context r3) {
        if (b == (-1)) goto L5;
        return;
    L5:
        boolean r0 = false;
        b = 0;
        boolean r4 = b(r3);
        r0 = new File("/data/local/tmp/easyagent.apk").exists();     // Catch: Exception -> L8
    L9:
        if (r4 == false) goto L11;
        b |= 1;
    L11:
        if (r0 == false) goto L16;
        b |= 2;
        return;
    }

    public static boolean b(Context r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (a != null) goto L8;
        a = (AccessibilityManager) r6.getSystemService("accessibility");
    L8:
        AccessibilityManager r1 = a;
        if (r1 != null) goto L11;
        return false;
    L11:
        List<AccessibilityServiceInfo> r2 = r1.getInstalledAccessibilityServiceList();
        ZipFile r3 = null;
        List<InputMethodInfo> r7 = ((InputMethodManager) r6.getSystemService("input_method")).getInputMethodList();     // Catch: Exception -> L14
    L15:
        if (r2 == null) goto L51;
        if (r7 == null) goto L51;
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        Iterator<InputMethodInfo> r8 = r7.iterator();
    L19:
        if (r8.hasNext() == false) goto L21;
        r4.add(r8.next().getPackageName());
        goto L19
    L21:
        Iterator<AccessibilityServiceInfo> r9 = r2.iterator();
    L23:
        if (r9.hasNext() == false) goto L29;
        AccessibilityServiceInfo r10 = r9.next();
        if (r10 == null) goto L23;
        if (r4.contains(r10.getResolveInfo().serviceInfo.packageName) == false) goto L23;
        r5.add(r10.getResolveInfo().serviceInfo.applicationInfo.publicSourceDir);
        goto L23
    L29:
        Iterator r11 = r5.iterator();
    L31:
        if (r11.hasNext() == false) goto L51;
        ZipFile r12 = new ZipFile((String) r11.next());     // Catch: Throwable -> L42 IOException -> L46
        goto L47
    L35:
        if (r12.getEntry("assets/easyagent") != null) goto L58;
    L54:
        r12.close();     // Catch: IOException -> L50
        goto L31
    L58:
        r12.close();     // Catch: IOException -> L52
        return true;
    L80:
        return true;
    L39:
        th = th;
        r3 = r12;
    L43:
        if (r3 != null) goto L60;
    L45:
        throw th;
    L60:
        r3.close();     // Catch: IOException -> L53
    L47:
        if (r12 == null) goto L31;
    L46:
        r12 = null;
    L42:
        th = th;
    L51:
        return false;
    L14:
        r7 = null;
        goto L15
    }

    public static String c(Context r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (a != null) goto L8;
        a = (AccessibilityManager) r6.getSystemService("accessibility");
    L8:
        AccessibilityManager r7 = a;
        if (r7 != null) goto L11;
        return null;
    L11:
        List<AccessibilityServiceInfo> r8 = r7.getEnabledAccessibilityServiceList(-1);
        if (r8 != null) goto L14;
        return null;
    L14:
        StringBuilder r0 = new StringBuilder();
        int r2 = 0;
    L16:
        if (r2 >= r8.size()) goto L24;
        AccessibilityServiceInfo r3 = r8.get(r2);
        if (r3 == null) goto L22;
        r0.append(String.format("%s#%s", new Object[]{r3.getResolveInfo().serviceInfo.packageName, r3.getResolveInfo().serviceInfo.name}));
        if (r2 == (r8.size() - 1)) goto L22;
        r0.append(",");
    L22:
        r2 = r2 + 1;
        goto L16
    L24:
        return r0.toString();
    }
}
