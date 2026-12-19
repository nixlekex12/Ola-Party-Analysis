package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static final String a = "e";
    public static final Set<String> b = null;

    static class a extends HashSet<String> {
        a(int r1) {
            super(r1);
            add("ser_country");
            add("reg_country");
            add("issue_country");
            add("geo_ip");
        }
    }

    static {
        b = Collections.unmodifiableSet(new a(16));
    }

    private static String a(Context r9, com.huawei.hms.framework.network.grs.e.a r10, String r11, GrsBaseInfo r12, boolean r13) {
        String r0 = r12.getSerCountry();
        String r1 = r12.getRegCountry();
        String r2 = r12.getIssueCountry();
        String[] r14 = r11.split(">");
        int r3 = r14.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L32;
        String r5 = r14[r4];
        if (b.contains(r5.trim()) == false) goto L31;
        if ("ser_country".equals(r5.trim()) == false) goto L15;
        if (TextUtils.isEmpty(r0) == true) goto L15;
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(r0) == true) goto L15;
        String r15 = a;
        StringBuilder r16 = new StringBuilder();
        String r17 = "current route_by is serCountry and routerCountry is:";
    L13:
        r16.append(r17);
        r16.append(r0);
        Logger.i(r15, r16.toString());
        return r0;
    L15:
        if ("reg_country".equals(r5.trim()) == false) goto L22;
        if (TextUtils.isEmpty(r1) == true) goto L22;
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(r1) == true) goto L22;
        Logger.i(a, "current route_by is regCountry and routerCountry is:" + r1);
        return r1;
    L22:
        if ("issue_country".equals(r5.trim()) == false) goto L29;
        if (TextUtils.isEmpty(r2) == true) goto L29;
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(r2) == true) goto L29;
        Logger.i(a, "current route_by is issueCountry and routerCountry is:" + r2);
        return r2;
    L29:
        if ("geo_ip".equals(r5.trim()) == false) goto L31;
        r0 = new com.huawei.hms.framework.network.grs.g.b(r9, r10, r12).a(r13);
        r15 = a;
        r16 = new StringBuilder();
        r17 = "current route_by is geo_ip and routerCountry is: ";
    L31:
        r4 = r4 + 1;
        goto L3
    L32:
        return "";
    }

    public static String b(Context r1, com.huawei.hms.framework.network.grs.e.a r2, String r3, GrsBaseInfo r4, boolean r5) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        Logger.w(a, "routeBy must be not empty string or null.");
        return null;
    L7:
        if ("no_route".equals(r3) == false) goto L9;
    L13:
        Logger.v(a, "routeBy equals NO_ROUTE_POLICY");
        return "no_route_country";
    L9:
        if ("unconditional".equals(r3) == true) goto L13;
        return a(r1, r2, r3, r4, r5);
    }
}
