package com.yy.hiidostatis.defs.obj;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private ConcurrentLinkedQueue<c> a;
    private ConcurrentLinkedQueue<c> b;
    private HashMap<String, b> c;
    private int d;

    public d(int r2) {
        this.a = new ConcurrentLinkedQueue();
        this.b = new ConcurrentLinkedQueue();
        this.c = new HashMap();
        this.d = r2;
    }

    private JSONObject c(JSONArray r3, JSONArray r4, JSONArray r5, long r6) {
        JSONObject r0 = new JSONObject();
        if (r3 != null) goto L15;
    L7:
        if (r4 == null) goto L9;
        r0.put("counterdata", r4);     // Catch: JSONException -> L5
    L9:
        if (r5 == null) goto L11;
        r0.put("flatdata", r5);     // Catch: JSONException -> L5
    L11:
        r0.put("clienttime", r6);     // Catch: JSONException -> L5
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    L15:
        r0.put("reqdata", r3);     // Catch: JSONException -> L5
        goto L7
    }

    public void a(a r2) {
        this.a.add(r2);
    }

    public boolean b(b r7) {
        String r0 = r7.e();
        b r1 = this.c.get(r0);
        boolean r2 = false;
        if (r1 != null) goto L15;
        HashMap<String, b> r3 = this.c;
        monitor-enter(r3);
        b r4 = this.c.get(r0);     // Catch: Throwable -> L12
        if (r4 != null) goto L9;
        this.c.put(r0, (b) r7.clone());     // Catch: Throwable -> L12
        r2 = true;
    L10:
        monitor-exit(r3);     // Catch: Throwable -> L12
    L16:
        return r2;
    L9:
        r4.b(r7.f(), r7.c());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L15:
        r1.b(r7.f(), r7.c());
        goto L16
    }

    public boolean d() {
        if (this.a.isEmpty() == true) goto L5;
    L9:
        return false;
    L5:
        if (this.b.isEmpty() == false) goto L9;
        if (this.c.isEmpty() == false) goto L9;
        return true;
    }

    public List<JSONObject> e() {
        ArrayList r0 = new ArrayList();
        long r7 = System.currentTimeMillis();
        Iterator<c> r9 = this.a.iterator();
        JSONArray r2 = new JSONArray();
    L3:
        int r1 = 0;
    L5:
        if (r9.hasNext() == false) goto L12;
        r2.put(r9.next().toJson());
        r1 = r1 + 1;
        if (r1 < this.d) goto L5;
        JSONObject r3 = c(r2, null, null, r7);
        if (r3 == null) goto L11;
        r0.add(r3);
    L11:
        r2 = new JSONArray();
        goto L3
    L12:
        Iterator<b> r10 = this.c.values().iterator();
        JSONArray r4 = new JSONArray();
    L14:
        if (r10.hasNext() == false) goto L21;
        r4.put(r10.next().toJson());
        r1 = r1 + 1;
        if (r1 < this.d) goto L14;
        JSONObject r5 = c(r2, r4, null, r7);
        if (r5 == null) goto L20;
        r0.add(r5);
    L20:
        r2 = new JSONArray();
        r4 = new JSONArray();
        r1 = 0;
        goto L14
    L21:
        Iterator<c> r11 = this.b.iterator();
        JSONArray r6 = new JSONArray();
    L23:
        if (r11.hasNext() == false) goto L31;
        r6.put(r11.next().toJson());
        r1 = r1 + 1;
        if (r1 < this.d) goto L23;
        JSONObject r8 = c(r2, r4, r6, r7);
        if (r8 == null) goto L29;
        r0.add(r8);
    L29:
        r2 = new JSONArray();
        r4 = new JSONArray();
        r6 = new JSONArray();
        r1 = 0;
        goto L23
    L31:
        if (((r2.length() + r4.length()) + r6.length()) <= 0) goto L35;
        JSONObject r12 = c(r2, r4, r6, r7);
        if (r12 == null) goto L35;
        r0.add(r12);
    L35:
        return r0;
    }
}
