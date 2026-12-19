package com.yy.abtest.utils;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private com.yy.abtest.core.a a;
    private SharedPreferences b;
    private String c;

    public c(com.yy.abtest.core.a r2, String r3) {
        this.c = "";
        this.a = r2;
        if (r2 == null) goto L6;
        this.b = r2.a.getSharedPreferences(r3, 0);
        this.c = r3;
        return;
    }

    public Map<String, com.yy.abtest.config.a> a() {
        ConcurrentHashMap r0 = new ConcurrentHashMap();
        Map<String, ?> r1 = this.b.getAll();
        Iterator<String> r2 = r1.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();
        r0.put(r3, new com.yy.abtest.config.a(new JSONObject((String) r1.get(r3))));     // Catch: Exception -> L8
    L8:
        e = move-exception;
        d.e(this.c + " getAllExptConfig() exception " + e.getMessage());
        goto L4
    L10:
        return r0;
    }

    public void b(Map<String, com.yy.abtest.config.a> r5) {
        SharedPreferences.Editor r0 = this.b.edit();
        r0.clear().apply();
        Iterator<String> r1 = r5.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.putString(r2, r5.get(r2).toString());
        goto L4
    L6:
        Log.i("saveExptConfig", String.valueOf(r0.commit()));
    }
}
