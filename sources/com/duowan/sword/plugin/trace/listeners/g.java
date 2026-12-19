package com.duowan.sword.plugin.trace.listeners;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class g {
    private boolean a;

    public g() {
    }

    @CallSuper
    public void a(long r1, long r3, long r5) {
        this.a = true;
    }

    @CallSuper
    public void b(long r1, long r3, long r5, long r7, long r9, boolean r11) {
        this.a = false;
    }

    public void c(String r1, long r2, long r4, boolean r6, long r7, long r9, long r11, long r13) {
    }

    public boolean d() {
        return this.a;
    }
}
