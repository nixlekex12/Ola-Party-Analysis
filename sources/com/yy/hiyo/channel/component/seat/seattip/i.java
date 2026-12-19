package com.yy.hiyo.channel.component.seat.seattip;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;

/* JADX INFO: loaded from: classes6.dex */
class i extends a {
    public i(@NonNull SeatTipsPresenter r1) {
        super(r1);
    }

    private boolean e(EnterParam r9) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 != null) goto L5;
        return false;
    L5:
        UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
        if (r1 != null) goto L8;
    L19:
        return false;
    L8:
        if (r1.ver <= 0) goto L19;
        int r2 = b().getChannel().R2().yf().getMode();
        if (r2 == 14) goto L19;
        if (r2 == 15) goto L19;
        boolean r3 = d(r9.showTipsUid, x0.l(R.string.short_tips_location_seat, new Object[]{r1.nick}));
        if (r3 == false) goto L18;
        r9.showTipsUid = 0;
    L18:
        return r3;
    }

    @Override // com.yy.hiyo.channel.component.seat.seattip.e
    public boolean a() {
        return e(b().getChannel().v());
    }
}
