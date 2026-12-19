package com.xiaomi.push;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class af {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f79a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f80a;
    private long b;
    private long c;

    public af() {
        this(0, 0, 0, null);
    }

    public af(int r1, long r2, long r4, Exception r6) {
        this.a = r1;
        this.f79a = r2;
        this.c = r4;
        this.b = System.currentTimeMillis();
        if (r6 == null) goto L6;
        this.f80a = r6.getClass().getSimpleName();
        return;
    }

    public int a() {
        return this.a;
    }

    public af a(JSONObject r3) {
        this.f79a = r3.getLong("cost");
        this.c = r3.getLong("size");
        this.b = r3.getLong("ts");
        this.a = r3.getInt("wt");
        this.f80a = r3.optString("expt");
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public JSONObject m250a() {
        JSONObject r0 = new JSONObject();
        r0.put("cost", this.f79a);
        r0.put("size", this.c);
        r0.put("ts", this.b);
        r0.put("wt", this.a);
        r0.put("expt", this.f80a);
        return r0;
    }
}
