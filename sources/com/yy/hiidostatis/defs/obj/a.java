package com.yy.hiidostatis.defs.obj;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a implements c {
    private int a;
    private String b;
    private long c;
    private String d;
    private long f;
    private Map<String, String> g;

    public a(int r1, String r2, long r3, String r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r5;
        this.f = System.currentTimeMillis();
    }

    public a(int r1, String r2, long r3, String r5, Map<String, String> r6) {
        this(r1, r2, r3, r5);
        this.g = r6;
    }

    @Override // com.yy.hiidostatis.defs.obj.c
    public JSONObject toJson() {
        JSONObject r2 = new JSONObject();     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r2.put("scode", this.a);     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r2.put("uri", URLEncoder.encode(this.b, "utf-8"));     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r2.put("reqtime", this.c);     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r2.put("ret", URLEncoder.encode(this.d, "utf-8"));     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r2.put("rtime", this.f);     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        Map<String, String> r0 = this.g;     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        if (r0 != null) goto L6;
    L12:
        return r2;
    L6:
        if (r0.isEmpty() == true) goto L12;
        JSONObject r1 = new JSONObject();     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        Iterator<Map.Entry<String, String>> r3 = this.g.entrySet().iterator();     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
    L9:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, String> r4 = r3.next();     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        r1.put(r4.getKey(), r4.getValue());     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
        goto L9
    L11:
        r2.put("moreinfo", r1);     // Catch: UnsupportedEncodingException -> L13 JSONException -> L15
    L13:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        return null;
    L15:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        return null;
    }
}
