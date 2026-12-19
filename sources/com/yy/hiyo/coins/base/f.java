package com.yy.hiyo.coins.base;

import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.webservice.WebEnvSettings;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static String a(String r2) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case -794301792: goto L18;
            case -716915165: goto L14;
            case 1337230619: goto L10;
            case 2085227356: goto L6;
            default: goto L21;
        };
    L21:
        switch(r1) {
            case 0: goto L26;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        return "";
    L23:
        return "myMenu";
    L24:
        return "homeModal";
    L25:
        return "gameResult";
    L26:
        return "home";
    L6:
        if (r2.equals("sidebar") == false) goto L21;
        r1 = 3;
        goto L21
    L10:
        if (r2.equals("returnUser") == false) goto L21;
        r1 = 2;
        goto L21
    L14:
        if (r2.equals("coinGame") == false) goto L21;
        r1 = 1;
        goto L21
    L18:
        if (r2.equals("appHome") == false) goto L21;
        r1 = 0;
        goto L21
    }

    public static void b(c0 r1, String r2) {
        d(r1, r2, false);
    }

    public static void c(c0 r1, String r2, String r3, boolean r4, boolean r5) {
        if (r1 != null) goto L4;
        return;
    L4:
        String r6 = UriProvider.i0(r2, r3, r4, a(r2), r5);
        WebEnvSettings r7 = new WebEnvSettings();
        r7.url = r6;
        r7.useYYJsInterface = true;
        r7.usePageTitle = true;
        r7.title = "";
        h0 r8 = (h0) r1.U(h0.class);
        if (r8 == null) goto L8;
        r8.loadUrl(r7);
        return;
    }

    public static void d(c0 r2, String r3, boolean r4) {
        c(r2, r3, null, false, r4);
    }

    public static void e(c0 r3, boolean r4) {
        c(r3, "appHome", null, true, r4);
    }

    public static void f(c0 r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.l1();
        r0.useYYJsInterface = true;
        r0.usePageTitle = true;
        r0.title = "";
        h0 r3 = (h0) r2.U(h0.class);
        if (r3 == null) goto L8;
        r3.loadUrl(r0);
        return;
    }
}
