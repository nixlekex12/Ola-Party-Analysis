package com.yy.hiyo.wallet.module.recharge.preconnection;

import android.app.Activity;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.m;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private Activity a;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.module.recharge.preconnection.a$a, reason: collision with other inner class name */
    class C2489a implements com.yy.socialplatformbase.platform.google.billing.a {
        final /* synthetic */ a a;

        C2489a(a r1) {
            this.a = r1;
        }
    }

    a(Activity r1) {
        this.a = r1;
    }

    private void a() {
        ((m) ServiceManagerProxy.c().U(m.class)).Ot().a(new C2489a(this), this.a);
    }

    public static void b(Activity r3) {
        com.yy.base.logger.m.l("PreConnPayService", "start pre connect google service", new Object[0]);
        new a(r3).a();
    }
}
