package com.yy.appbase.ui.country;

import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.q1;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static a c;
    public String a;
    public String b;

    public a() {
    }

    public static a a() {
        a r1 = c;
        if (r1 == null) goto L5;
        return r1;
    L5:
        CountryHelper.CountryInfo r2 = null;
        String r3 = q1.o(g.b).getSimCountryIso();     // Catch: Exception -> L11
        m.l("CountryData", r3, new Object[0]);     // Catch: Exception -> L9
    L15:
        if (p1.E(r3) == true) goto L59;
    L20:
        a r0 = new a();
        if (p1.E(r3) == false) goto L24;
        r3 = Locale.getDefault().getCountry();
    L24:
        if (p1.G(r3) == true) goto L26;
    L52:
        r0.a = "ID";
        r0.b = "62";
    L53:
        c = r0;
        return r0;
    L26:
        if (p1.n(r3, "ID") == true) goto L52;
        if (p1.n(r3, "IN") == false) goto L32;
        r0.a = "IN";
        String r4 = "91";
    L31:
        r0.b = r4;
        goto L53
    L32:
        List<CountryHelper.CountryInfo> r5 = CountryHelper.c();
        if (r5 != null) goto L35;
    L46:
        if (r2 == null) goto L52;
        if (p1.G(r2.code) == false) goto L52;
        if (p1.G(r2.numberCode) == false) goto L52;
        r0.a = r2.code;
        r4 = r2.numberCode;
        goto L31
    L35:
        if (r5.size() <= 0) goto L46;
        Iterator<CountryHelper.CountryInfo> r6 = r5.iterator();
    L38:
        if (r6.hasNext() == false) goto L46;
        CountryHelper.CountryInfo r7 = r6.next();
        if (r7 == null) goto L38;
        if (r7.isIndex == true) goto L38;
        if (p1.m(r7.code, r3.toUpperCase(Locale.US)) == false) goto L38;
        r2 = r7;
        goto L46
    L59:
        r3 = q1.o(g.b).getNetworkCountryIso();     // Catch: Exception -> L18
        m.l("CountryData", r3, new Object[0]);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        m.e("CountryData", e);
    L9:
        e = e;
    L13:
        m.e("CountryData", e);
    L11:
        e = e;
        r3 = null;
        goto L13
    }
}
