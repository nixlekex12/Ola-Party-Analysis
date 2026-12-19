package com.yy.hiyo.app.startup;

import com.yy.appbase.unifyconfig.config.y0;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("StepInitUtils", "init imageloader in Executor", new Object[0]);     // Catch: Throwable -> L5
            com.yy.appbase.image.b.b();     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            if (g.e() == true) goto L10;
            m.e("StepInitUtils", th);
            return;
        L10:
            throw th;
        }
    }

    public b() {
    }

    private static void b() {
        if (l.D() == false) goto L6;
    L4:
        com.yy.appbase.image.b.b();
    L8:
        com.yy.hiyo.module.download.b.e(d1.g("collectdownload", true));
        com.yy.base.guid.a.a().init();
        com.yy.hiyo.apm.a.c();
        return;
    L6:
        if (y0.h() == false) goto L4;
        u.q(new a());
        goto L8
    }

    public void a() {
        b();
    }
}
