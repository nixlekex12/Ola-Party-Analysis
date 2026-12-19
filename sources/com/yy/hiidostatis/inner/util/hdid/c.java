package com.yy.hiidostatis.inner.util.hdid;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static volatile boolean a;

    static class a implements h {
        final /* synthetic */ Context a;

        a(Context r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.inner.util.hdid.h
        public boolean a() {
            return false;
        }

        @Override // com.yy.hiidostatis.inner.util.hdid.h
        public Application b() {
            Context r0 = this.a;
            if ((r0 instanceof Application) == true) goto L7;
            r0 = r0.getApplicationContext();
        L7:
            return (Application) r0;
        }
    }

    static {
    }

    public c() {
    }

    public static String a(Context r0) {
        if (b(r0) == true) goto L7;
        return "";
    L7:
        return b.j().i();
    }

    private static boolean b(Context r2) {
        if (a == true) goto L15;
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a == true) goto L9;
        b.k(new a(r2));     // Catch: Throwable -> L11
        a = true;     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }
}
