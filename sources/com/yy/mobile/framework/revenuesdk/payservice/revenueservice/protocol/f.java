package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class f implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public String a;
    public long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public String g;
    public List<Integer> h;

    public f(String r1, String r2, long r3, int r5, int r6, int r7, int r8, String r9, List<Integer> r10) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();
        List<Integer> r2 = this.h;
        if (r2 == null) goto L13;
        Iterator<Integer> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        r1.put(r3.next());
    L13:
        r0.put("cmd", 1052);     // Catch: JSONException -> L10
        r0.put("uid", this.b);     // Catch: JSONException -> L10
        r0.put("appId", this.c);     // Catch: JSONException -> L10
        r0.put("currencyType", this.d);     // Catch: JSONException -> L10
        r0.put("seq", this.a);     // Catch: JSONException -> L10
        r0.put("usedChannel", this.e);     // Catch: JSONException -> L10
        r0.put("userCouponId", this.f);     // Catch: JSONException -> L10
        r0.put("payChannel", this.g);     // Catch: JSONException -> L10
        r0.put("chargeConfigIds", r1);     // Catch: JSONException -> L10
        return r0.toString();
    L10:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetChargeCouponDiscountRequest", "GetChargeCouponDiscountRequest error.", e);
        return "";
    }
}
