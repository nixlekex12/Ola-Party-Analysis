package com.yy.hiyo.login.auto;

import com.yy.framework.core.m;
import com.yy.hiyo.login.account.AccountInfo;
import com.yy.hiyo.login.account.n;
import com.yy.hiyo.login.g0;
import com.yy.hiyo.loginrequest.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.login.auto.a$a, reason: collision with other inner class name */
    class C2025a implements i {
        final /* synthetic */ g0 a;

        C2025a(g0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void a(n r5) {
            if (r5 == null) goto L5;
            AccountInfo r6 = AccountInfo.obtain(r5);
            r6.loginType = 10;
            m r1 = this.a.getEnvironment();
            g0 r2 = this.a;
            com.yy.hiyo.login.guest.a r0 = new com.yy.hiyo.login.guest.a(r1, r2, r2.zP());
            this.a.mg(r0, r6);
            return;
        }

        @Override // com.yy.hiyo.loginrequest.i
        public void b(String r1, String r2, String r3) {
        }
    }

    public static void a(g0 r3, boolean r4) {
        com.yy.base.logger.m.l("AutoLoginUtil", "checkAutoLogin isCmdMonitor: %s  TargetBuildConstant.autoLogin: %s", new Object[]{Boolean.valueOf(r4), Boolean.valueOf(com.yy.base.env.m.a)});
        if (r4 == false) goto L5;
    L7:
        b(r3);
        return;
    L5:
        if (com.yy.base.env.m.a == true) goto L7;
    }

    private static void b(g0 r5) {
        AccountInfo r0 = com.yy.hiyo.login.account.m.q().n();
        if (r0 != null) goto L5;
    L6:
        r5.IL().W(new C2025a(r5));
        return;
    L5:
        if (r0.uuid <= 0) goto L6;
    }
}
