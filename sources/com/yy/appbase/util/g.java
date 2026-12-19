package com.yy.appbase.util;

import android.os.Build;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static g a;

    static {
    }

    public g() {
    }

    public static g a() {
        if (a != null) goto L6;
        a = new g();
    L6:
        return a;
    }

    public boolean b() {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 != 22) goto L12;
        if (p1.n(Build.BRAND, "vivo") == false) goto L12;
        String r4 = Build.MODEL;
        if (r4 == null) goto L12;
        if (r4.contains("Y31L") == false) goto L12;
        return true;
    L12:
        if (r0 == 23) goto L14;
    L20:
        if (r0 == 22) goto L22;
    L28:
        if (r0 == 22) goto L30;
    L36:
        if (r0 == 22) goto L38;
    L44:
        if (r0 == 23) goto L46;
    L52:
        return false;
    L46:
        if (p1.n(Build.BRAND, "LGE Nexus") == false) goto L52;
        String r1 = Build.MODEL;
        if (r1 == null) goto L52;
        if (r1.contains("5X") == false) goto L52;
        return true;
    L38:
        if (p1.n(Build.BRAND, "SKYMOD") == false) goto L44;
        String r2 = Build.MODEL;
        if (r2 == null) goto L44;
        if (r2.contains("A75A*") == false) goto L44;
        return true;
    L30:
        if (p1.n(Build.BRAND, "Haier Andromax") == false) goto L36;
        String r3 = Build.MODEL;
        if (r3 == null) goto L36;
        if (r3.contains("G36C1H") == false) goto L36;
        return true;
    L22:
        if (p1.n(Build.BRAND, "vivo") == false) goto L28;
        String r5 = Build.MODEL;
        if (r5 == null) goto L28;
        if (r5.contains("V3") == false) goto L28;
        return true;
    L14:
        if (p1.n(Build.BRAND, "manufacturer") == false) goto L20;
        String r6 = Build.MODEL;
        if (r6 == null) goto L20;
        if (r6.contains("A500CG") == false) goto L20;
        return true;
    }
}
