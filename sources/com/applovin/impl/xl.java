package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class xl implements Runnable {
    protected final com.applovin.impl.sdk.k a;
    protected final String b;
    protected final com.applovin.impl.sdk.t c;
    private final Context d;
    private String f;
    private boolean g;

    public xl(String r3, com.applovin.impl.sdk.k r4) {
        this(r3, r4, false, null);
    }

    public xl(String r2, com.applovin.impl.sdk.k r3, String r4) {
        this(r2, r3, false, r4);
    }

    public xl(String r2, com.applovin.impl.sdk.k r3, boolean r4) {
        this(r2, r3, r4, null);
    }

    public xl(String r1, com.applovin.impl.sdk.k r2, boolean r3, String r4) {
        this.b = r1;
        this.a = r2;
        this.c = r2.L();
        this.d = com.applovin.impl.sdk.k.k();
        this.g = r3;
        this.f = r4;
    }

    public static /* synthetic */ void a(xl r0, Thread r1, long r2) {
        r0.a(r1, r2);
    }

    private /* synthetic */ void a(Thread r4, long r5) {
        HashMap<String, String> r6 = CollectionUtils.hashMap("name", r4.getState().name());
        if (StringUtils.isValidString(this.f) == false) goto L5;
        r6.put("details", this.f);
    L5:
        this.a.B().a(com.applovin.impl.sdk.o.b.q, this.b, r6);
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.k(this.b, "Task has been executing for over " + TimeUnit.MILLISECONDS.toSeconds(r5) + " seconds");
        return;
    }

    public Context a() {
        return this.d;
    }

    public void a(String r1) {
        this.f = r1;
    }

    public void a(Throwable r3) {
        Map r0 = CollectionUtils.map("source", this.b);
        r0.put("top_main_method", r3.toString());
        r0.put("details", StringUtils.emptyIfNull(this.f));
        this.a.B().a(com.applovin.impl.sdk.o.b.p, r0);
    }

    public void a(boolean r1) {
        this.g = r1;
    }

    public com.applovin.impl.sdk.k b() {
        return this.a;
    }

    public ScheduledFuture b(final Thread r5, final long r6) {
        if (r6 > 0) goto L7;
        return null;
    L7:
        return this.a.l0().b(new kn(this.a, "timeout:" + this.b, new da0(this, r5, r6)), sm.b.d, r6);
    }

    public String c() {
        return this.b;
    }

    public boolean d() {
        return this.g;
    }
}
