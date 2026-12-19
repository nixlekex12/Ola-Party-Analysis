package com.yy.hiyo.wallet.pay.handler;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.x;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.pay.k;
import com.yy.hiyo.wallet.pay.l;

/* JADX INFO: loaded from: classes9.dex */
public class h implements com.yy.hiyo.wallet.base.revenue.internal.b, t {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private com.yy.hiyo.wallet.pay.question.c b;
    private Activity c;
    private boolean d;
    private boolean f;
    private f g;
    private int h;

    class a implements l {
        final /* synthetic */ f a;
        final /* synthetic */ String b;
        final /* synthetic */ h c;

        a(h r1, f r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.pay.l
        public void a() {
            f r0 = this.a;
            if (r0 == null) goto L5;
            r0.a(true);
        L5:
            Message r1 = Message.obtain();
            Bundle r2 = new Bundle();
            r2.putLong("target_uid", 13);
            r2.putBoolean("xiaolang_from_push", true);
            r2.putString("recharge_order_id", this.b);
            r2.putInt("recharge_order_state", 11);
            r1.setData(r2);
            r1.what = com.yy.appbase.a.n;
            v.r().v(r1);
            com.yy.hiyo.wallet.pay.stats.a.z("succ_no_dia_pop_sure_but_click");
            com.yy.hiyo.wallet.pay.stats.a.y();
        }

        @Override // com.yy.hiyo.wallet.pay.l
        public void onDismiss() {
            f r0 = this.a;
            if (r0 == null) goto L5;
            r0.a(true);
        L5:
            com.yy.hiyo.wallet.pay.stats.a.z("succ_no_dia_pop_close_but_click");
        }
    }

    class b implements h0 {
        final /* synthetic */ f a;
        final /* synthetic */ h b;

        b(h r1, f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.wallet.pay.stats.a.z("unsucc_guide_pop_retry_but_click");
            h.b(this.b, false);
            f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(true);
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onClose() {
            this.b.o(this.a);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onDismiss() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.wallet.pay.stats.a.z("unsucc_guide_pop_gp_but_click");
            h r0 = this.b;
            if (h.d(r0, h.c(r0)) == true) goto L7;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_google_service_unavail), 0);
            f r1 = this.a;
            if (r1 == null) goto L9;
            r1.a(false);
            return;
        L9:
            return;
        L7:
            h.f(this.b, this.a);
        }
    }

    class c implements DialogInterface.OnCancelListener {
        final /* synthetic */ f a;
        final /* synthetic */ h b;

        c(h r1, f r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r2) {
            this.b.o(this.a);
        }
    }

    class d implements h0 {
        final /* synthetic */ h a;

        d(h r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.hiyo.wallet.pay.stats.a.z("unsucc_check_pop_gp_but_click");
            h r0 = this.a;
            if (h.d(r0, h.c(r0)) == true) goto L8;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_google_service_unavail), 0);
            if (h.e(this.a) == null) goto L9;
            h.e(this.a).a(false);
            h.f(this.a, null);
            return;
        L9:
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onClose() {
            h.g(this.a);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.hiyo.wallet.pay.stats.a.z("unsucc_check_pop_retry_but_click");
            h.b(this.a, false);
            if (h.e(this.a) == null) goto L6;
            h.e(this.a).a(true);
            h.f(this.a, null);
            return;
        }
    }

    class e implements DialogInterface.OnCancelListener {
        final /* synthetic */ h a;

        e(h r1) {
            this.a = r1;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface r1) {
            h.g(this.a);
        }
    }

    public interface f {
        void a(boolean r1);
    }

    public h(Activity r2) {
        this.d = true;
        this.c = r2;
        z.i().p(com.yy.framework.core.e.e, this);
        this.d = com.yy.base.g.t;
    }

    public static /* synthetic */ void a(h r0) {
        r0.q();
    }

    static /* synthetic */ boolean b(h r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ Activity c(h r0) {
        return r0.c;
    }

    static /* synthetic */ boolean d(h r0, Activity r1) {
        return r0.n(r1);
    }

    static /* synthetic */ f e(h r0) {
        return r0.g;
    }

    static /* synthetic */ f f(h r0, f r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void g(h r0) {
        r0.h();
    }

    private void h() {
        this.f = false;
        f r1 = this.g;
        if (r1 == null) goto L5;
        r1.a(false);
        this.g = null;
    L5:
        com.yy.hiyo.wallet.pay.stats.a.z("unsucc_check_pop_close_but_click");
    }

    private com.yy.framework.core.ui.dialog.frame.h i() {
        if (this.a != null) goto L6;
        this.a = new com.yy.framework.core.ui.dialog.frame.h(this.c);
    L6:
        return this.a;
    }

    private void l(boolean r2) {
        if (this.d == true) goto L8;
        if (r2 == false) goto L8;
        if (this.f == false) goto L8;
        p();
    L8:
        this.d = r2;
    }

    private boolean n(Activity r1) {
        boolean r2 = x.i(r1);
        this.f = r2;
        return r2;
    }

    private void p() {
        f0 r0 = new f0(new f0.e().e(x0.k(R.string.tips_recharge_fail_confirm_gp)).f(x0.k(R.string.btn_recharge_fail_had_confirm_gp)).h(x0.k(R.string.btn_recharge_fail_open_gp)).c(true).g(false).i(true).d(new d(this)));
        r0.c(new e(this));
        i().x(r0);
        com.yy.hiyo.wallet.pay.stats.a.z("unsucc_check_pop_show");
    }

    private void q() {
        if (this.b != null) goto L5;
        this.b = new com.yy.hiyo.wallet.pay.question.c();
    L5:
        this.b.u(this.c, null);
    }

    private void s(f r5) {
        f0 r0 = new f0(new f0.e().e(x0.k(R.string.tips_recharge_fail_try_open_gp)).f(x0.k(R.string.btn_recharge_fail_open_gp)).h(x0.k(R.string.btn_recharge_fail_retry)).c(true).g(false).i(true).d(new b(this, r5)));
        r0.c(new c(this, r5));
        i().x(r0);
        com.yy.hiyo.wallet.pay.stats.a.z("unsucc_guide_pop_show");
    }

    @Override // com.yy.hiyo.wallet.base.revenue.internal.b
    public void destroy() {
        this.c = null;
        com.yy.framework.core.ui.dialog.frame.h r1 = this.a;
        if (r1 == null) goto L5;
        r1.a();
        this.a = null;
    L5:
        this.f = false;
        this.g = null;
        this.h = 0;
    }

    public boolean j(com.yy.hiyo.wallet.base.pay.bean.d r3, String r4, int r5, String r6, f r7) {
        m.d("FTPayRechargeRetryHandler", "interceptRechargeFail code: %d, msg: %s", new Object[]{Integer.valueOf(r5), r6});
        if (r5 != 20701) goto L7;
        r7.a(false);
        return true;
    L7:
        if (r5 >= 20002) goto L9;
    L17:
        return false;
    L9:
        if (r5 > 21000) goto L17;
        int r8 = this.h;
        if (r8 != 0) goto L13;
        s(r7);
    L15:
        this.h++;
        return true;
    L13:
        if (r8 != 1) goto L17;
        m(r7);
        u.V(50, new g(this));
        goto L15
    }

    public boolean k(int r5, String r6, String r7, int r8, f r9) {
        m.d("FTPayRechargeRetryHandler", "interceptReportFail code: %d, msg: %s", new Object[]{Integer.valueOf(r5), r7});
        if (com.yy.hiyo.wallet.base.pay.b.a(r5) == false) goto L5;
    L8:
        r(r9, r6, r8);
        return true;
    L5:
        if (r5 == 10010) goto L8;
        return false;
    }

    public void m(f r2) {
        if (r2 == null) goto L4;
        r2.a(false);
    L4:
        com.yy.hiyo.wallet.pay.stats.a.z("unsucc_sure_pop_close_but_click");
    }

    @Override // com.yy.framework.core.t
    public void notify(y r3) {
        if (r3.a != com.yy.framework.core.e.e) goto L8;
        Object r4 = r3.b;
        if ((r4 instanceof Boolean) == false) goto L9;
        l(((Boolean) r4).booleanValue());
        return;
    L9:
        return;
    }

    public void o(f r2) {
        if (r2 == null) goto L4;
        r2.a(false);
    L4:
        com.yy.hiyo.wallet.pay.stats.a.z("unsucc_guide_pop_close_but_click");
    }

    public void r(f r4, String r5, int r6) {
        k r0 = new k(this.c, new a(this, r4, r5));
        if (r6 != 1805) goto L5;
        int r7 = R.string.tips_recharge_report_fail;
    L6:
        r0.r(x0.k(r7));
        r0.show();
        com.yy.hiyo.wallet.pay.stats.a.z("succ_no_dia_pop_show");
        return;
    L5:
        r7 = R.string.tips_recharge_crystal_report_fail;
        goto L6
    }
}
