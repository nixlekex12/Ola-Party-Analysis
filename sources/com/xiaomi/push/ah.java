package com.xiaomi.push;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class ah {
    private String a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<ag> f85a;

    public ah() {
        this.f85a = new ArrayList();
    }

    public ah(String r2) {
        this.f85a = new ArrayList();
        if (TextUtils.isEmpty(r2) == true) goto L7;
        this.a = r2;
        return;
    L7:
        throw new IllegalArgumentException("the host is empty");
    }

    public synchronized ag a() {
        monitor-enter(this);
        int r0 = this.f85a.size() - 1;     // Catch: Throwable -> L14
    L4:
        if (r0 < 0) goto L12;
        ag r1 = this.f85a.get(r0);     // Catch: Throwable -> L14
        if (r1.m254a() == true) goto L7;
        r0 = r0 - 1;
        goto L4
    L7:
        ak.a().m265a(r1.a());     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized ah a(JSONObject r5) {
        monitor-enter(this);
        this.a = r5.getString("host");     // Catch: Throwable -> L10
        JSONArray r6 = r5.getJSONArray("fbs");     // Catch: Throwable -> L10
        int r0 = 0;
    L5:
        if (r0 >= r6.length()) goto L8;
        this.f85a.add(new ag(this.a).a(r6.getJSONObject(r0)));     // Catch: Throwable -> L10
        r0 = r0 + 1;
        goto L5
    L8:
        monitor-exit(this);
        return this;
    L10:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m255a() {
        return this.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ArrayList<ag> m256a() {
        return this.f85a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m257a() {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L10
        r0.put("host", this.a);     // Catch: Throwable -> L10
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L10
        Iterator<ag> r2 = this.f85a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L7;
        r1.put(r2.next().m252a());     // Catch: Throwable -> L10
        goto L5
    L7:
        r0.put("fbs", r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void a(ag r3) {
        monitor-enter(this);
        int r0 = 0;
    L18:
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0 >= this.f85a.size()) goto L11;
        if (this.f85a.get(r0).a(r3) == true) goto L8;
        r0 = r0 + 1;     // Catch: Throwable -> L15
        goto L18
    L8:
        this.f85a.set(r0, r3);     // Catch: Throwable -> L15
    L11:
        if (r0 < this.f85a.size()) goto L13;
        this.f85a.add(r3);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
    }

    public synchronized void a(boolean r3) {
        monitor-enter(this);
        int r0 = this.f85a.size() - 1;     // Catch: Throwable -> L18
    L4:
        if (r0 < 0) goto L16;
        ag r1 = this.f85a.get(r0);     // Catch: Throwable -> L18
        if (r3 == false) goto L12;
        if (r1.c() == false) goto L15;
        ArrayList<ag> r2 = this.f85a;     // Catch: Throwable -> L18
    L10:
        r2.remove(r0);     // Catch: Throwable -> L18
    L15:
        r0 = r0 - 1;
        goto L4
    L12:
        if (r1.b() == true) goto L15;
        r2 = this.f85a;     // Catch: Throwable -> L18
        goto L10
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.a);
        r0.append("\n");
        Iterator<ag> r1 = this.f85a.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.append(r1.next());
        goto L4
    L7:
        return r0.toString();
    }
}
