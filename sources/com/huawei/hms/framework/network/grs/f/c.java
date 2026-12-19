package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends a {
    public c(Context r1, boolean r2) {
        this.e = r2;
        if (a("grs_sdk_global_route_config.json", r1) != 0) goto L6;
        this.d = true;
        return;
    }

    private List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONObject r13) {
        ArrayList r4 = new ArrayList(16);     // Catch: JSONException -> L27
        Iterator<String> r6 = r13.keys();     // Catch: JSONException -> L27
    L5:
        if (r6.hasNext() == false) goto L26;
        String r7 = r6.next();     // Catch: JSONException -> L27
        com.huawei.hms.framework.network.grs.local.model.b r8 = new com.huawei.hms.framework.network.grs.local.model.b();     // Catch: JSONException -> L27
        r8.b(r7);     // Catch: JSONException -> L27
        JSONObject r9 = r13.getJSONObject(r7);     // Catch: JSONException -> L27
        r8.c(r9.getString("name"));     // Catch: JSONException -> L27
        r8.a(r9.getString("description"));     // Catch: JSONException -> L27
        JSONArray r10 = null;
        if (r9.has("countriesOrAreas") == false) goto L11;
        JSONArray r11 = r9.getJSONArray("countriesOrAreas");     // Catch: JSONException -> L27
    L9:
        r10 = r11;
    L14:
        HashSet r12 = new HashSet(16);     // Catch: JSONException -> L27
        if (r10 == null) goto L24;
        if (r10.length() == 0) goto L24;
        int r14 = 0;
    L21:
        if (r14 >= r10.length()) goto L23;
        r12.add((String) r10.get(r14));     // Catch: JSONException -> L27
        r14 = r14 + 1;     // Catch: JSONException -> L27
        goto L21
    L23:
        r8.a(r12);     // Catch: JSONException -> L27
        r4.add(r8);     // Catch: JSONException -> L27
    L24:
        return new ArrayList();
    L11:
        if (r9.has("countries") == false) goto L13;
        r11 = r9.getJSONArray("countries");     // Catch: JSONException -> L27
        goto L9
    L13:
        Logger.w("LocalManagerV1", "current country or area group has not config countries or areas.");     // Catch: JSONException -> L27
        goto L14
    L26:
        return r4;
    L27:
        e = move-exception;
        Logger.w("LocalManagerV1", "parse countryGroups failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return new ArrayList();
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int a(String r7) {
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();
        JSONObject r8 = new JSONObject(r7).getJSONObject("application");     // Catch: JSONException -> L10
        String r2 = r8.getString("name");     // Catch: JSONException -> L10
        long r3 = r8.getLong("cacheControl");     // Catch: JSONException -> L10
        JSONArray r9 = r8.getJSONArray("services");     // Catch: JSONException -> L10
        this.a.b(r2);     // Catch: JSONException -> L10
        this.a.a(r3);     // Catch: JSONException -> L10
        if (r9 == null) goto L9;
        if (r9.length() == 0) goto L9;
        return 0;
    L9:
        return -1;
    L10:
        e = move-exception;
        Logger.w("LocalManagerV1", "parse appbean failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    public List<com.huawei.hms.framework.network.grs.local.model.b> a(JSONArray r1, JSONObject r2) {
        if (r2 == null) goto L9;
        if (r2.length() == 0) goto L9;
        return a(r2);
    L9:
        return new ArrayList();
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int b(String r8) {
        this.b = new ArrayList(16);
        JSONObject r5 = new JSONObject(r8);     // Catch: JSONException -> L16
        JSONObject r9 = null;
        if (r5.has("countryOrAreaGroups") == false) goto L7;
        r9 = r5.getJSONObject("countryOrAreaGroups");     // Catch: JSONException -> L16
    L10:
        if (r9 != null) goto L13;
        return -1;
    L13:
        if (r9.length() == 0) goto L15;
        this.b.addAll(a(r9));     // Catch: JSONException -> L16
    L15:
        return 0;
    L7:
        if (r5.has("countryGroups") == false) goto L9;
        r9 = r5.getJSONObject("countryGroups");     // Catch: JSONException -> L16
        goto L10
    L9:
        Logger.e("LocalManagerV1", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        Logger.w("LocalManagerV1", "parse countrygroup failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int e(String r21) {
        String r0 = "countryGroup";
        String r2 = "countryOrAreaGroup";
        JSONObject r7 = new JSONObject(r21).getJSONObject("services");     // Catch: JSONException -> L47
        Iterator<String> r8 = r7.keys();     // Catch: JSONException -> L47
    L4:
        if (r8.hasNext() == false) goto L45;
        String r9 = r8.next();     // Catch: JSONException -> L47
        com.huawei.hms.framework.network.grs.local.model.c r10 = new com.huawei.hms.framework.network.grs.local.model.c();     // Catch: JSONException -> L47
        r10.b(r9);     // Catch: JSONException -> L47
        if (this.g.contains(r9) == true) goto L4;
        this.g.add(r9);     // Catch: JSONException -> L47
        if (this.e == false) goto L4;
        JSONObject r11 = r7.getJSONObject(r9);     // Catch: JSONException -> L47
        r10.c(r11.getString("routeBy"));     // Catch: JSONException -> L47
        JSONArray r12 = r11.getJSONArray("servings");     // Catch: JSONException -> L47
        int r13 = 0;
    L12:
        if (r13 >= r12.length()) goto L32;
        JSONObject r14 = (JSONObject) r12.get(r13);     // Catch: JSONException -> L47
        com.huawei.hms.framework.network.grs.local.model.d r15 = new com.huawei.hms.framework.network.grs.local.model.d();     // Catch: JSONException -> L47
        if (r14.has(r2) == false) goto L17;
        String r16 = r14.getString(r2);     // Catch: JSONException -> L47
    L19:
        String r6 = r16;
    L22:
        r15.a(r6);     // Catch: JSONException -> L47
        JSONObject r17 = r14.getJSONObject("addresses");     // Catch: JSONException -> L47
        String r18 = r0;
        ConcurrentHashMap r19 = new ConcurrentHashMap(16);     // Catch: JSONException -> L47
        Iterator<String> r1 = r17.keys();     // Catch: JSONException -> L47
    L24:
        if (r1.hasNext() == false) goto L31;
        r1 = r1;
        String r3 = r1.next();     // Catch: JSONException -> L47
        String r110 = r17.getString(r3);     // Catch: JSONException -> L47
        if (TextUtils.isEmpty(r3) == true) goto L24;
        if (TextUtils.isEmpty(r110) == true) goto L24;
        r19.put(r3, r17.getString(r3));     // Catch: JSONException -> L47
        r2 = r2;
        goto L24
    L31:
        r15.a(r19);     // Catch: JSONException -> L47
        r10.a(r15.b(), r15);     // Catch: JSONException -> L47
        r13 = r13 + 1;     // Catch: JSONException -> L47
        r0 = r18;
        r2 = r2;
        goto L12
    L17:
        if (r14.has(r0) == false) goto L20;
        r16 = r14.getString(r0);     // Catch: JSONException -> L47
        goto L19
    L20:
        Logger.v("LocalManagerV1", "maybe this service routeBy is unconditional.");     // Catch: JSONException -> L47
        r6 = "no-country";
        goto L22
    L32:
        String r111 = r0;
        String r112 = r2;
        List<com.huawei.hms.framework.network.grs.local.model.b> r4 = null;
        if (r11.has("countryOrAreaGroups") == false) goto L36;
        JSONObject r5 = r11.getJSONObject("countryOrAreaGroups");     // Catch: JSONException -> L47
    L38:
        r4 = a(null, r5);     // Catch: JSONException -> L47
    L40:
        r10.a(r4);     // Catch: JSONException -> L47
        if (this.a != null) goto L43;
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();     // Catch: JSONException -> L47
    L43:
        this.a.a(r9, r10);     // Catch: JSONException -> L47
        r0 = r111;
        r2 = r112;
        goto L4
    L36:
        if (r11.has("countryGroups") == false) goto L39;
        r5 = r11.getJSONObject("countryGroups");     // Catch: JSONException -> L47
        goto L38
    L39:
        Logger.v("LocalManagerV1", "service use default countryOrAreaGroup");     // Catch: JSONException -> L47
        goto L40
    L45:
        return 0;
    L47:
        e = move-exception;
        Logger.w("LocalManagerV1", "parse 1.0 services failed maybe because of json style.please check! %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }
}
