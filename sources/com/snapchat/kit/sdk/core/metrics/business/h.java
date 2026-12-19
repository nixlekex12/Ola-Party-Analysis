package com.snapchat.kit.sdk.core.metrics.business;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    private final SharedPreferences a;
    private long b;

    public h(SharedPreferences r1) {
        this.a = r1;
    }

    public void a() {
        this.b = this.a.getLong("sequence_id_max", 0);
    }

    public long b() {
        long r0 = this.b + 1;
        this.b = r0;
        this.a.edit().putLong("sequence_id_max", this.b).apply();
        return r0;
    }

    public long c() {
        return this.b;
    }
}
