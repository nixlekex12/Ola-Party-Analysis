package com.yy.hiyo.wallet.coupon.ui;

import android.os.Message;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k implements g {
    private CouponListWindow a;
    private Long b;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.coupon.ui.a$a, reason: collision with other inner class name */
    class C2474a implements com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> {
        final /* synthetic */ boolean a;
        final /* synthetic */ a b;

        C2474a(a r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<CouponBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<CouponBean> r5) {
            if (a.tO(this.b) != null) goto L5;
            return;
        L5:
            if (a.tO(this.b).getCouponListPage() == null) goto L9;
            a.tO(this.b).getCouponListPage().Ec(r5, this.a, a.uO(this.b).longValue());
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r1, String r2) {
            if (a.tO(this.b) != null) goto L5;
            return;
        L5:
            if (a.tO(this.b).getCouponListPage() == null) goto L9;
            a.tO(this.b).getCouponListPage().Cc(this.a);
            return;
        }
    }

    public a(m r1) {
        super(r1);
    }

    private void n() {
        CouponListWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }

    static /* synthetic */ CouponListWindow tO(a r0) {
        return r0.a;
    }

    static /* synthetic */ Long uO(a r0) {
        return r0.b;
    }

    @Override // com.yy.hiyo.wallet.coupon.ui.g
    public void JJ(boolean r3) {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        CouponListWindow r0 = this.a;
        if (r0 != null) goto L9;
    L11:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Yo(r3, new C2474a(this, r3));
        return;
    L9:
        if (r0.getCouponListPage() == null) goto L11;
        this.a.getCouponListPage().Fc(r3);
        goto L11
    }

    @Override // com.yy.hiyo.wallet.coupon.ui.g
    public void d() {
        n();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what == com.yy.appbase.a.o) goto L5;
        return;
    L5:
        if (this.a != null) goto L7;
        this.a = new CouponListWindow(this.mContext, this);
    L7:
        Object r4 = r3.obj;
        if ((r4 instanceof Long) == false) goto L10;
        this.b = (Long) r4;
    L10:
        this.mWindowMgr.r(this.a, true);
        JJ(false);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
