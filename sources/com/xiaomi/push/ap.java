package com.xiaomi.push;

import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class ap implements Comparable<ap> {
    protected int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f99a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f100a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final LinkedList<af> f101a;

    public ap() {
        this(null, 0);
    }

    public ap(String r2) {
        this(r2, 0);
    }

    public ap(String r3, int r4) {
        this.f101a = new LinkedList();
        this.f99a = 0;
        this.f100a = r3;
        this.a = r4;
    }

    public int a(ap r2) {
        if (r2 != null) goto L6;
        return 1;
    L6:
        return r2.a - this.a;
    }

    public synchronized ap a(JSONObject r5) {
        monitor-enter(this);
        this.f99a = r5.getLong("tt");     // Catch: Throwable -> L10
        this.a = r5.getInt("wt");     // Catch: Throwable -> L10
        this.f100a = r5.getString("host");     // Catch: Throwable -> L10
        JSONArray r6 = r5.getJSONArray("ah");     // Catch: Throwable -> L10
        int r0 = 0;
    L5:
        if (r0 >= r6.length()) goto L8;
        JSONObject r1 = r6.getJSONObject(r0);     // Catch: Throwable -> L10
        this.f101a.add(new af().a(r1));     // Catch: Throwable -> L10
        r0 = r0 + 1;
        goto L5
    L8:
        monitor-exit(this);
        return this;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized JSONObject a() {
        monitor-enter(this);
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L10
        r0.put("tt", this.f99a);     // Catch: Throwable -> L10
        r0.put("wt", this.a);     // Catch: Throwable -> L10
        r0.put("host", this.f100a);     // Catch: Throwable -> L10
        JSONArray r1 = new JSONArray();     // Catch: Throwable -> L10
        Iterator<af> r2 = this.f101a.iterator();     // Catch: Throwable -> L10
    L5:
        if (r2.hasNext() == false) goto L7;
        r1.put(r2.next().m250a());     // Catch: Throwable -> L10
        goto L5
    L7:
        r0.put("ah", r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    protected synchronized void a(af r4) {
        monitor-enter(this);
        if (r4 != null) goto L22;
    L20:
        monitor-exit(this);
        return;
    L22:
        this.f101a.add(r4);     // Catch: Throwable -> L17
        int r0 = r4.a();     // Catch: Throwable -> L17
        if (r0 <= 0) goto L7;
        this.a += r4.a();     // Catch: Throwable -> L17
    L14:
        if (this.f101a.size() <= 30) goto L20;
        this.a -= this.f101a.remove().a();     // Catch: Throwable -> L17
        goto L20
    L7:
        int r5 = 0;
        int r1 = this.f101a.size() - 1;     // Catch: Throwable -> L17
    L8:
        if (r1 < 0) goto L12;
        if (this.f101a.get(r1).a() >= 0) goto L12;
        r5 = r5 + 1;     // Catch: Throwable -> L17
        r1 = r1 - 1;     // Catch: Throwable -> L17
    L12:
        this.a += r0 * r5;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(ap r1) {
        return a(r1);
    }

    public String toString() {
        return this.f100a + ":" + this.a;
    }
}
