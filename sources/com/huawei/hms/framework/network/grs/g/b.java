package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private final Context a;
    private final GrsBaseInfo b;
    private final com.huawei.hms.framework.network.grs.e.a c;

    public b(Context r1, com.huawei.hms.framework.network.grs.e.a r2, GrsBaseInfo r3) {
        this.a = r1;
        this.b = r3;
        this.c = r2;
    }

    public String a(boolean r12) {
        String r0 = com.huawei.hms.framework.network.grs.a.a(this.c.a().a("geoipCountryCode", ""), "geoip.countrycode").get("ROOT");
        Logger.i("GeoipCountry", "geoIpCountry is: " + r0);
        String r4 = this.c.a().a("geoipCountryCodetime", "0");
        long r7 = 0;
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (r4.matches("\\d+") == false) goto L11;
        r7 = Long.parseLong(r4);     // Catch: NumberFormatException -> L8
    L8:
        e = move-exception;
        Logger.w("GeoipCountry", "convert urlParamKey from String to Long catch NumberFormatException.", e);
    L11:
        if (TextUtils.isEmpty(r0) == false) goto L13;
    L14:
        com.huawei.hms.framework.network.grs.g.k.c r5 = new com.huawei.hms.framework.network.grs.g.k.c(this.b, this.a);
        r5.a("geoip.countrycode");
        com.huawei.hms.framework.network.grs.e.c r6 = this.c.c();
        if (r6 != null) goto L33;
    L24:
        if (r12 == false) goto L29;
        d r13 = this.c.b().a(r5, "geoip.countrycode", r6);
        if (r13 == null) goto L28;
        r0 = com.huawei.hms.framework.network.grs.a.a(r13.j(), "geoip.countrycode").get("ROOT");
    L28:
        Logger.i("GeoipCountry", "sync request to query geoip.countrycode is:" + r0);
    L30:
        return r0;
    L29:
        Logger.i("GeoipCountry", "async request to query geoip.countrycode");
        this.c.b().a(r5, null, "geoip.countrycode", r6);
        goto L30
    L33:
        String r2 = i.a(r6.a("services", ""), r5.c());     // Catch: JSONException -> L19
    L22:
        if (TextUtils.isEmpty(r2) == true) goto L24;
        r6.b("services", r2);
    L19:
        e = move-exception;
        Logger.w("GeoipCountry", "getGeoipCountry merge services occure jsonException. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        r2 = null;
        goto L22
    L13:
        if (com.huawei.hms.framework.network.grs.h.e.a(Long.valueOf(r7)) == false) goto L30;
        goto L14
    }
}
