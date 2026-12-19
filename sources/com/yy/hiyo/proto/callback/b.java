package com.yy.hiyo.proto.callback;

import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.utils.d1;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b<T> implements g<T> {
    private static long c = -1;
    private a a;
    private boolean b;

    public static class a {
        public String a;
        public String b;
        public int c;
        public long d;

        public a() {
        }
    }

    static {
    }

    public b() {
        this.b = true;
    }

    public a a() {
        return this.a;
    }

    public long b() {
        long r0 = c;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        long r3 = d1.n("rpc_callback_timeout", 10000);
        if (r3 > 5000) goto L8;
    L10:
        c = 10000;
    L12:
        return c;
    L8:
        if (r3 >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L10;
        c = r3;
        goto L12
    }

    public boolean c() {
        return this.b;
    }

    public boolean d() {
        return true;
    }

    public abstract void e(@Nullable T r1);

    @AnyThread
    public abstract boolean f(boolean r1, String r2, int r3);

    @AnyThread
    public abstract boolean g(boolean r1);

    public void h(a r1) {
        this.a = r1;
    }

    public void i(boolean r1) {
        this.b = r1;
    }
}
