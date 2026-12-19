package com.yy.hiyo.loginrequest;

import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class l {
    private static void a(Map<String, String> r8) {
        String r1 = d1.o("mock_login_sys_country");
        if (r.e(r1) == false) goto L14;
        return;
    L14:
        com.yy.base.logger.m.l("LoginUtil", "addMockSysInfo, %s", new Object[]{r1});     // Catch: JSONException -> L11
        JSONObject r4 = new JSONObject(r1);     // Catch: JSONException -> L11
        Iterator<String> r5 = r4.keys();     // Catch: JSONException -> L11
    L8:
        if (r5.hasNext() == false) goto L18;
        String r6 = r5.next();     // Catch: JSONException -> L11
        r8.put(r6, r4.optString(r6));     // Catch: JSONException -> L11
        goto L8
    L18:
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.d("LoginUtil", "addMockSysInfo error, %s ", new Object[]{r1, e});
    }

    public static void b(Map<String, String> r7) {
        if (r7 == null) goto L15;
        String r0 = SystemUtils.l();
        String r1 = SystemUtils.h();
        String r2 = SystemUtils.k();
        String r3 = SystemUtils.f();
        boolean r4 = d1.g("ENV_LOGIN_IGNORE_COUNTRY_CODE", false);
        if (com.yy.base.utils.g.e() == false) goto L7;
        if (r4 == false) goto L7;
        r0 = r1;
        r2 = r0;
    L7:
        r7.put("sim_country", r0);
        r7.put("sys_country", r1);
        r7.put("network_country", r2);
        r7.put("sys_lang", r3);
        if (SystemUtils.u() == false) goto L10;
        String r5 = "1";
    L11:
        r7.put("vpn", r5);
        com.yy.base.logger.m.l("LoginUtil", "initCountryCodeParam %b, %b, params:%s", new Object[]{Boolean.valueOf(r4), Boolean.valueOf(com.yy.base.utils.g.e()), r7});
        if (com.yy.base.utils.g.e() == false) goto L16;
        a(r7);
        return;
    L16:
        return;
    L10:
        r5 = "0";
        goto L11
    }
}
