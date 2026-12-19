package com.yy.appbase.constant;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static String a(PageType r1) {
        if (r1 != PageType.PLAY) goto L7;
        return "HomePageNew#Play";
    L7:
        if (r1 != PageType.DISCOVERY) goto L11;
        return "HomePageNew#Disccover";
    L11:
        if (r1 != PageType.MINE) goto L15;
        return "HomePageNew#Mine";
    L15:
        if (r1 != PageType.CHAT) goto L18;
        return "HomePageNew#Chat";
    L18:
        return "HomePage";
    }

    public static String b(String r1) {
        if (c(r1) == false) goto L8;
        com.yy.appbase.service.home.a r0 = (com.yy.appbase.service.home.a) ServiceManagerProxy.getService(com.yy.appbase.service.home.a.class);
        if (r0 != null) goto L7;
        return r1;
    L7:
        return a(r0.Ta());
    L8:
        return r1;
    }

    public static boolean c(String r1) {
        if (p1.k(r1, "HomePage") == false) goto L5;
    L8:
        return true;
    L5:
        if (p1.k(r1, "HomePageNew") == true) goto L8;
        return false;
    }

    public static boolean d(String r1) {
        return p1.n(r1, "ShareSelectorWindow");
    }
}
