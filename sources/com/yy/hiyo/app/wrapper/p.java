package com.yy.hiyo.app.wrapper;

import android.os.Build;
import com.yy.appbase.push.PushShowLimitManager;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.r0;

/* JADX INFO: loaded from: classes5.dex */
class p extends com.yy.hiyo.app.wrapper.c {

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ p b;

        a(p r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.push.base.g.d().mo790getPushHelper().f(Long.valueOf(this.a));
            com.yy.hiyo.push.base.g.d().mo790getPushHelper().d();
        }
    }

    class b implements Runnable {
        final /* synthetic */ p a;

        b(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d1.y("date", com.yy.base.utils.m.j());
        }
    }

    class c implements Runnable {
        final /* synthetic */ p a;

        c(p r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = r0.a(this.a.a.getContext());
            com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20025571").p("function_id", "app_start");
            if (r0 == false) goto L5;
            String r2 = "1";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r1.p("switch_state", r2).p("notify_state", com.yy.appbase.push.l.j()).p("backgroud_restricted", p.s(this.a)));
            return;
        L5:
            r2 = "2";
            goto L6
        }
    }

    p() {
    }

    static /* synthetic */ String s(p r0) {
        return r0.t();
    }

    private String t() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        o.a(q1.b(com.yy.base.g.b));
        return "1";
    L7:
        return "1";
    }

    private void u() {
        u.q(new c(this));
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void h() {
        u.W(new a(this, com.yy.appbase.account.b.n()));
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void k() {
        PushShowLimitManager.h();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void o() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 <= 0) goto L5;
        com.yy.hiyo.push.base.g.d().mo790getPushHelper().f(Long.valueOf(r0));
    L5:
        u();
        u.A().execute(new b(this));
    }
}
