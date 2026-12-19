package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d extends a {
    public d(Context r1, String r2, boolean r3) {
        this.e = r3;
        if (TextUtils.isEmpty(r2) == false) goto L6;
        r2 = "grs_app_global_route_config.json";
    L6:
        if (a(r2, r1) != 0) goto L9;
        this.d = true;
        return;
    }

    public d(boolean r1, boolean r2) {
        this.e = r2;
        this.d = r1;
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int a(String r6) {
        this.a = new com.huawei.hms.framework.network.grs.local.model.a();
        JSONObject r7 = new JSONObject(r6).getJSONArray("applications").getJSONObject(0);     // Catch: JSONException -> L13
        this.a.b(r7.getString("name"));     // Catch: JSONException -> L13
        JSONArray r3 = r7.getJSONArray("services");     // Catch: JSONException -> L13
        if (r3 != null) goto L6;
    L12:
        return -1;
    L6:
        if (r3.length() == 0) goto L12;
        if (r7.has("customservices") == false) goto L11;
        b(r7.getJSONArray("customservices"));     // Catch: JSONException -> L13
    L11:
        return 0;
    L13:
        e = move-exception;
        Logger.w("LocalManagerV2", "parse appbean failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int b(String r14) {
        this.b = new ArrayList(16);
        JSONObject r8 = new JSONObject(r14);     // Catch: JSONException -> L37
        if (r8.has("countryOrAreaGroups") == false) goto L7;
        JSONArray r15 = r8.getJSONArray("countryOrAreaGroups");     // Catch: JSONException -> L37
    L10:
        if (r15 != null) goto L13;
        return -1;
    L13:
        if (r15.length() == 0) goto L36;
        int r2 = 0;
    L15:
        if (r2 >= r15.length()) goto L36;
        JSONObject r3 = r15.getJSONObject(r2);     // Catch: JSONException -> L37
        com.huawei.hms.framework.network.grs.local.model.b r9 = new com.huawei.hms.framework.network.grs.local.model.b();     // Catch: JSONException -> L37
        r9.b(r3.getString("id"));     // Catch: JSONException -> L37
        r9.c(r3.getString("name"));     // Catch: JSONException -> L37
        r9.a(r3.getString("description"));     // Catch: JSONException -> L37
        if (r3.has("countriesOrAreas") == false) goto L21;
        JSONArray r4 = r3.getJSONArray("countriesOrAreas");     // Catch: JSONException -> L37
    L24:
        HashSet r10 = new HashSet(16);     // Catch: JSONException -> L37
        if (r4 == null) goto L35;
        if (r4.length() == 0) goto L35;
        int r11 = 0;
    L31:
        if (r11 >= r4.length()) goto L33;
        r10.add((String) r4.get(r11));     // Catch: JSONException -> L37
        r11 = r11 + 1;     // Catch: JSONException -> L37
        goto L31
    L33:
        r9.a(r10);     // Catch: JSONException -> L37
        this.b.add(r9);     // Catch: JSONException -> L37
        r2 = r2 + 1;
    L35:
        return -1;
    L21:
        if (r3.has("countries") == false) goto L23;
        r4 = r3.getJSONArray("countries");     // Catch: JSONException -> L37
        goto L24
    L23:
        Logger.w("LocalManagerV2", "current country or area group has not config countries or areas.");     // Catch: JSONException -> L37
        r4 = null;
    L36:
        return 0;
    L7:
        if (r8.has("countryGroups") == false) goto L9;
        r15 = r8.getJSONArray("countryGroups");     // Catch: JSONException -> L37
        goto L10
    L9:
        Logger.e("LocalManagerV2", "maybe local config json is wrong because the default countryOrAreaGroups isn't config.");     // Catch: JSONException -> L37
        r15 = null;
    L37:
        e = move-exception;
        Logger.w("LocalManagerV2", "parse countrygroup failed maybe json style is wrong. %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        return -1;
    }

    @Override // com.huawei.hms.framework.network.grs.f.a
    public int e(String r1) {
        return d(r1);
    }
}
