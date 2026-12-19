package com.yy.hiyo.channel.component.seat.seattip;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;

/* JADX INFO: loaded from: classes6.dex */
class h extends a {
    public h(@NonNull SeatTipsPresenter r1) {
        super(r1);
    }

    private boolean e(EnterParam r4) {
        int r0 = b().getChannel().R2().yf().getMode();
        if (r0 != 14) goto L5;
        return false;
    L5:
        if (r0 == 15) goto L13;
        boolean r1 = d(r4.showShortTipsUid, x0.k(R.string.tips_be_invited_public_screen_msg));
        if (r1 == false) goto L10;
        r4.showShortTipsUid = 0;
    L10:
        return r1;
    L13:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.seat.seattip.e
    public boolean a() {
        return e(b().getChannel().v());
    }
}
