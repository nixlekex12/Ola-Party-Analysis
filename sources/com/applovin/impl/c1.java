package com.applovin.impl;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class c1 implements Callable {
    protected final com.applovin.impl.sdk.k a;
    protected final String b;
    protected final com.applovin.impl.sdk.t c;
    private final Context d;
    protected final AtomicBoolean e;

    public c1(String r2, com.applovin.impl.sdk.k r3) {
        this.e = new AtomicBoolean();
        this.b = r2;
        this.a = r3;
        this.c = r3.L();
        this.d = com.applovin.impl.sdk.k.k();
    }

    public Context a() {
        return this.d;
    }

    public void a(boolean r2) {
        this.e.set(r2);
    }
}
