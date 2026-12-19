package com.yy.hiyo.wallet.coupon.ui.popupwindow;

import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.toast.h;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends k {
    private c a;
    private long b;

    class a implements com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<CouponBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<CouponBean> r4) {
            if (d.tO(this.a) == null) goto L6;
            d.tO(this.a).m(r4, d.uO(this.a));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r1, String r2) {
            if (d.tO(this.a) == null) goto L6;
            d.tO(this.a).k();
            return;
        }
    }

    public d(m r1) {
        super(r1);
    }

    static /* synthetic */ c tO(d r0) {
        return r0.a;
    }

    static /* synthetic */ long uO(d r2) {
        return r2.b;
    }

    private void vO() {
        if (g.N(this.mContext) == true) goto L6;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        c r0 = this.a;
        if (r0 == null) goto L9;
        r0.o();
    L9:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Yo(false, new a(this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        if (r4.what != com.yy.appbase.a.p) goto L11;
        if ((r4.obj instanceof View) == false) goto L11;
        if (this.a != null) goto L9;
        this.a = new c(this.mContext);
    L9:
        View r0 = (View) r4.obj;
        this.b = ((Long) r0.getTag()).longValue();
        this.a.n(r0);
        vO();
    L11:
        if (r4.what != com.yy.appbase.a.q) goto L14;
        this.a = null;
        return;
    }
}
