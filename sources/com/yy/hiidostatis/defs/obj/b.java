package com.yy.hiidostatis.defs.obj;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b implements c, Cloneable {
    private int a;
    private String b;
    private String c;
    private long d;
    private int f;

    public b(int r1, String r2, String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public synchronized void b(long r3, int r5) {
        monitor-enter(this);
        this.d += r3;     // Catch: Throwable -> L6
        this.f += r5;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public int c() {
        return this.f;
    }

    protected Object clone() {
        b r0 = new b(this.a, this.b, this.c);
        r0.d = this.d;
        r0.f = this.f;
        return r0;
    }

    public String e() {
        return String.format("%d&%s&%s", new Object[]{Integer.valueOf(this.a), this.b, this.c});
    }

    public long f() {
        return this.d;
    }

    @Override // com.yy.hiidostatis.defs.obj.c
    public JSONObject toJson() {
        monitor-enter(this);
        long r0 = this.d;     // Catch: Throwable -> L17
        long r2 = this.f;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L17
        if (r0 == 0) goto L8;
    L22:
        JSONObject r5 = new JSONObject();     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        r5.put("scode", this.a);     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        r5.put("uri", URLEncoder.encode(this.b, "utf-8"));     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        r5.put("counterName", URLEncoder.encode(this.c, "utf-8"));     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        r5.put("value", r0);     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        r5.put("invokecount", (int) r2);     // Catch: UnsupportedEncodingException -> L12 Throwable -> L14
        return r5;
    L14:
        e = move-exception;
        e.printStackTrace();
        return null;
    L8:
        if (r2 != 0) goto L22;
        return null;
    L17:
        th = move-exception;
        throw th;
    }
}
