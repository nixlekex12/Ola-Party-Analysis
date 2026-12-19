package com.yy.hiyo.login.utils;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.l;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.f;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    class a implements l0 {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.l0
        public void onOk() {
            this.a.a();
            if (ServiceManagerProxy.c().U(com.yy.appbase.service.app.a.class) == null) goto L6;
            ((com.yy.appbase.service.app.a) ServiceManagerProxy.c().U(com.yy.appbase.service.app.a.class)).Ax();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ l b;

        b(h r1, l r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.account.b.n() > 0) goto L6;
            this.a.x(this.b);
            m.l("TestEnvUidNotInWhiteListDialog", "showDialog real!", new Object[0]);
            return;
        }
    }

    public static void a(String r6, Context r7) {
        m.l("TestEnvUidNotInWhiteListDialog", "showDialog", new Object[0]);
        h r1 = new h(r7);
        u.X(new b(r1, l.c().l(true).r(false).p(ChainSpan.L().append("测试环境，需要配置账号白名单，将uid添加到白名单方可登录！该账号的uid是：").w("" + r6, new Object[]{f.d().a(true).c(-16777216).b()}).append(" ,打开 ").w("https://x.ihago.cn/wl/login", new Object[]{f.d().c(-16776961).b()}).append(" 自助添加").w("(长按选择复制)", new Object[]{f.d().e(12).c(-7829368).b()}).l()).q(true).m("OK").n(new a(r1)).j()), 1000);
    }
}
