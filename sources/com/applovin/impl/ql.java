package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ql {
    private final JSONObject a;
    private final Object b;

    public ql(JSONObject r1) {
        this.a = r1;
        this.b = new Object();
    }

    public double a(String r3, double r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        double r5 = JsonUtils.getDouble(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public float a(String r3, float r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        float r5 = JsonUtils.getFloat(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public int a(String r3, int r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        int r5 = JsonUtils.getInt(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public long a(String r3, long r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        long r5 = JsonUtils.getLong(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public Boolean a(String r3, Boolean r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        Boolean r5 = JsonUtils.getBoolean(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public Object a(androidx.arch.core.util.a r2) {
        Object r0 = this.b;
        monitor-enter(r0);
        Object r3 = r2.apply(this);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public String a(String r3, String r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        String r5 = JsonUtils.getString(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public List a(String r3, List r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        List<Integer> r5 = JsonUtils.getIntegerList(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public JSONArray a(String r3, JSONArray r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JSONArray r5 = JsonUtils.getJSONArray(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public JSONObject a() {
        Object r0 = this.b;
        monitor-enter(r0);
        JSONObject r1 = JsonUtils.deepCopy(this.a);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public JSONObject a(String r3, JSONObject r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JSONObject r5 = JsonUtils.getJSONObject(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(androidx.core.util.a r2) {
        Object r0 = this.b;
        monitor-enter(r0);
        r2.accept(this);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(String r3, Object r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JsonUtils.putObject(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(String r3, boolean r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JsonUtils.putBoolean(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean a(String r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        boolean r4 = this.a.has(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public Object b(String r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        Object r4 = this.a.opt(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public List b(String r3, List r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        List<String> r5 = JsonUtils.getStringList(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(String r3, int r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JsonUtils.putInt(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(String r3, long r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JsonUtils.putLong(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(String r3, String r4) {
        Object r0 = this.b;
        monitor-enter(r0);
        JsonUtils.putString(this.a, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void c(String r3) {
        Object r0 = this.b;
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public String toString() {
        Object r0 = this.b;
        monitor-enter(r0);
        String r1 = this.a.toString();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
