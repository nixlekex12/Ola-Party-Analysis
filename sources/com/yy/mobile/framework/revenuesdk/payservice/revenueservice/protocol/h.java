package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class h implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b {
    public long a;
    public int b;
    public List<Integer> c;
    public int d;
    public String e;
    public String f;

    public h(long r1, int r3, List<Integer> r4, int r5, String r6, String r7, String r8) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.b
    @NonNull
    public String getProtocol() {
        JSONObject r0 = new JSONObject();
        JSONArray r1 = new JSONArray();
        List<Integer> r2 = this.c;
        if (r2 == null) goto L13;
        Iterator<Integer> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        r1.put(r3.next());
    L13:
        r0.put("cmd", 1060);     // Catch: JSONException -> L10
        r0.put("uid", this.a);     // Catch: JSONException -> L10
        r0.put("appId", this.b);     // Catch: JSONException -> L10
        r0.put("usedChannelList", r1);     // Catch: JSONException -> L10
        r0.put("currencyType", this.d);     // Catch: JSONException -> L10
        r0.put("seq", this.e);     // Catch: JSONException -> L10
        r0.put("expand", this.f);     // Catch: JSONException -> L10
        return r0.toString();
    L10:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("GetChargeCurrencyConfigChannelsRequest", "GetChargeCurrencyConfigChannelsRequest error.", e);
        return "";
    }
}
