package com.bytedance.sdk.openadsdk.core.yiw;

import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    private final String Jd;
    private final URL icD;
    private final String pvs;
    private final String vG;

    private Wyp(String r1, String r2, String r3, String r4) throws MalformedURLException {
        this.pvs = r2;
        this.icD = new URL(r1);
        this.vG = r3;
        this.Jd = r4;
    }

    public static Wyp pvs(String r1, String r2, String r3, String r4, String r5) {
        if ("omid".equalsIgnoreCase(r1) == true) goto L5;
    L9:
        return null;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        return new Wyp(r2, r3, r4, r5);
    }

    public static Wyp pvs(JSONObject r5) {
        String r1 = r5.optString("apiFramework");     // Catch: Throwable -> L11
        String r2 = r5.optString("javascriptResourceUrl");     // Catch: Throwable -> L11
        if ("omid".equalsIgnoreCase(r1) == false) goto L10;
        if (TextUtils.isEmpty(r2) == true) goto L10;
        return new Wyp(r2, r5.optString("vendorKey"), r5.optString("verificationParameters"), r5.optString("verificationNotExecuted"));
    L10:
        return null;
    }

    public static Set<Wyp> pvs(JSONArray r3) {
        HashSet r0 = new HashSet();
        if (r3 != null) goto L5;
        return r0;
    L5:
        int r1 = 0;
    L12:
        if (r1 >= r3.length()) goto L10;
        r0.add(pvs(r3.getJSONObject(r1)));     // Catch: Throwable -> L11
        r1 = r1 + 1;
    L10:
        return r0;
    }

    private boolean pvs(Object r1, Object r2) {
        return Objects.equals(r1, r2);
    }

    public JSONObject Jd() {
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L12
        r0.put("apiFramework", "omid");     // Catch: Throwable -> L12
        r0.put("javascriptResourceUrl", this.icD.toString());     // Catch: Throwable -> L12
        if (TextUtils.isEmpty(this.pvs) == true) goto L6;
        r0.put("vendorKey", this.pvs);     // Catch: Throwable -> L12
    L6:
        if (TextUtils.isEmpty(this.vG) == true) goto L9;
        r0.put("verificationParameters", this.vG);     // Catch: Throwable -> L12
    L9:
        if (TextUtils.isEmpty(this.Jd) == true) goto L11;
        r0.put("verificationNotExecuted", this.Jd);     // Catch: Throwable -> L12
    L11:
        return r0;
    L12:
        return null;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof Wyp) == true) goto L8;
        return false;
    L8:
        Wyp r5 = (Wyp) r4;
        if (pvs(this.pvs, r5.pvs) == true) goto L12;
        return false;
    L12:
        if (pvs(this.icD, r5.icD) == true) goto L15;
        return false;
    L15:
        if (pvs(this.vG, r5.vG) == true) goto L18;
        return false;
    L18:
        return pvs(this.Jd, r5.Jd);
    }

    public int hashCode() {
        String r0 = this.pvs;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = ((r2 * 31) + this.icD.hashCode()) * 31;
        String r4 = this.vG;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        String r7 = this.Jd;
        if (r7 == null) goto L14;
        r1 = r7.hashCode();
    L14:
        return r6 + r1;
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    public String icD() {
        return this.vG;
    }

    public String pvs() {
        return this.pvs;
    }

    public URL vG() {
        return this.icD;
    }
}
