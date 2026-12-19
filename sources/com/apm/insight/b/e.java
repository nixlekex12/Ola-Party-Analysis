package com.apm.insight.b;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static long a;
    public static long b;
    public volatile boolean c;

    static {
    }

    public e() {
    }

    @CallSuper
    public void a(String r1) {
        this.c = true;
    }

    public boolean a() {
        return false;
    }

    @CallSuper
    public void b(String r1) {
        this.c = false;
    }
}
