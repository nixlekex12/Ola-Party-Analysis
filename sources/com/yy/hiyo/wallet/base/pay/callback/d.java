package com.yy.hiyo.wallet.base.pay.callback;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes9.dex */
public class d implements c {
    public d() {
    }

    private void d(int r4, String r5) {
        m.d("FTPay", "handleFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r4), r5});
        if (r4 < 20002) goto L8;
        if (r4 > 21000) goto L8;
        return;
    L8:
        if (com.yy.hiyo.wallet.base.pay.b.a(r4) == false) goto L10;
        return;
    L10:
        if (r4 != 10010) goto L13;
        return;
    L13:
        if (r4 != 40982) goto L16;
        return;
    L16:
        if (r4 != 20001) goto L20;
        int r6 = R.string.tips_cancel_recharge;
    L18:
        f(r6);
        return;
    L20:
        if (r4 != 10008) goto L23;
        r6 = R.string.tips_unknown_error;
        goto L18
    L23:
        if (r4 != 10011) goto L26;
        r6 = R.string.tips_google_service_unavail;
        goto L18
    L26:
        if (r4 != 40995) goto L29;
        r6 = R.string.tips_recharge_user_banned;
        goto L18
    L29:
        if (r4 != 40981) goto L32;
        r6 = R.string.tips_coupon_overdue;
        goto L18
    L32:
        if (r4 != 40495) goto L35;
        r6 = R.string.tips_order_too_frequently;
        goto L18
    L35:
        if (r4 != 10004) goto L38;
        r6 = R.string.tips_recharge_notify_timeout;
        goto L18
    L38:
        if (r4 != 11003) goto L41;
        r6 = R.string.check_network_and_retry;
        goto L18
    L41:
        if (r4 != 11002) goto L44;
        r6 = R.string.tips_huawei_account_not_log_in;
        goto L18
    L44:
        if (r4 != 11001) goto L47;
        r6 = R.string.tips_huawei_hms_unavailable;
        goto L18
    L47:
        if (r4 == 40929) goto L51;
        r6 = R.string.tips_refresh_again;
        goto L18
    }

    private void f(@StringRes int r3) {
        ToastUtils.q(g.b, x0.k(r3), 0);
    }

    @Override // com.yy.hiyo.wallet.base.pay.callback.c
    public void a(com.yy.billing.base.b r1) {
    }

    @Override // com.yy.hiyo.wallet.base.pay.callback.a
    public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
        e(r1);
    }

    @Override // com.yy.hiyo.wallet.base.pay.callback.c
    public int c() {
        return 0;
    }

    public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
    }

    @Override // com.yy.hiyo.wallet.base.pay.callback.a
    public void onFailed(int r1, String r2) {
        d(r1, r2);
    }
}
