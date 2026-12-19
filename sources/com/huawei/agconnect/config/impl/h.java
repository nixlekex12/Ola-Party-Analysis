package com.huawei.agconnect.config.impl;

import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class h implements d {
    private final JSONObject a;

    h(InputStream r1) {
        this.a = a(r1);
    }

    h(InputStream r1, String r2) {
        this.a = a(r1);
        a(r2);
    }

    private JSONObject a(InputStream r4) {
        if (r4 == null) goto L10;
        return new JSONObject(Utils.toString(r4, "UTF-8"));
    L7:
        String r5 = "IOException when reading the 'Config' from InputStream.";
    L8:
        Log.e("InputStreamReader", r5);
    L6:
        r5 = "JSONException when reading the 'Config' from InputStream.";
    L10:
        return new JSONObject();
    }

    private void a(String r6) {
        JSONObject r7 = b(r6);     // Catch: JSONException -> L22
        if (r7 != null) goto L6;
        return;
    L6:
        String r1 = a("/configuration_version", "");     // Catch: JSONException -> L22
        BigDecimal r2 = new BigDecimal("0.0");     // Catch: JSONException -> L22
        r2 = BigDecimal.valueOf(Double.parseDouble(r1));     // Catch: NumberFormatException -> L21 JSONException -> L22
    L9:
        if (r2.compareTo(new BigDecimal("2.0")) != 0) goto L12;
        this.a.getJSONObject("client").put(HiAnalyticsConstant.BI_KEY_APP_ID, r7.getString(HiAnalyticsConstant.BI_KEY_APP_ID));     // Catch: JSONException -> L22
        return;
    L12:
        if (r2.compareTo(new BigDecimal("3.0")) < 0) goto L31;
        Iterator<String> r0 = r7.keys();     // Catch: JSONException -> L22
    L15:
        if (r0.hasNext() == false) goto L33;
        String r3 = r0.next();     // Catch: JSONException -> L22
        if ("package_name".equals(r3) == true) goto L15;
        a(r3, r7.get(r3), this.a);     // Catch: JSONException -> L22
        goto L15
    L33:
        return;
    L31:
        return;
    }

    private void a(String r5, Object r6, JSONObject r7) throws JSONException {
        if (r5 == null) goto L15;
        if (r6 == null) goto L16;
        if (r7 != null) goto L7;
        return;
    L7:
        if ((r6 instanceof JSONObject) == false) goto L12;
        JSONObject r8 = (JSONObject) r6;
        Iterator<String> r0 = r8.keys();
    L10:
        if (r0.hasNext() == false) goto L18;
        String r1 = r0.next();
        a(r1, r8.get(r1), r7.getJSONObject(r5));
        goto L10
    L18:
        return;
    L12:
        r7.put(r5, r6);
        return;
    L16:
        return;
    }

    private JSONObject b(String r5) throws JSONException {
        JSONArray r0 = this.a.getJSONArray("appInfos");
        int r1 = 0;
    L4:
        if (r1 >= r0.length()) goto L9;
        JSONObject r2 = r0.getJSONObject(r1);
        if (r2.getString("package_name").equals(r5) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return r2;
    L9:
        return null;
    }

    @Override // com.huawei.agconnect.config.impl.d
    public String a(String r6, String r7) {
        if (r6.endsWith("/") == false) goto L5;
        return r7;
    L5:
        String[] r0 = r6.split("/");
        JSONObject r1 = this.a;     // Catch: JSONException -> L15
        int r3 = 1;
    L8:
        if (r3 >= r0.length) goto L16;
        if (r3 == (r0.length - 1)) goto L11;
        r1 = r1.getJSONObject(r0[r3]);     // Catch: JSONException -> L15
        r3 = r3 + 1;
        goto L8
    L11:
        r6 = r1.get(r0[r3]).toString();     // Catch: JSONException -> L15
        return r6;
    L16:
        return r7;
    L15:
        Log.w("InputStreamReader", "JSONException when reading 'path': " + r6);
        goto L16
    }

    public String toString() {
        return "InputStreamReader{config=" + this.a.toString().hashCode() + '}';
    }
}
