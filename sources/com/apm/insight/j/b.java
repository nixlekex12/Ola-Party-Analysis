package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.i;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.s;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private static Runnable b;
    private Context a;

    static {
        b = new AnonymousClass1();
    }

    public b(Handler r1, long r2, long r4, Context r6) {
        super(r1, r2, r4);
        this.a = r6;
    }

    public static void d() {
        p.b().a(b, 100);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> r0 = i.a().c().getCommonParams();     // Catch: Throwable -> L4
    L5:
        if (r0 != null) goto L13;
    L9:
        s.a().a(r0, com.apm.insight.entity.b.b());     // Catch: Throwable -> L11
    L12:
        return;
    L17:
        return;
    L13:
        if (com.apm.insight.runtime.d.a(r0) == false) goto L9;
        a(c());     // Catch: Throwable -> L11
    L4:
        r0 = null;
        goto L5
    }
}
