package com.yy.hiyo.channel.component.seat.seattip;

import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class b extends a {
    public b(@NonNull SeatTipsPresenter r1) {
        super(r1);
    }

    private int e() {
        h1 r0 = ((com.yy.hiyo.channel.cbase.context.c) b().getMvpContext()).getChannel().T2();
        if (r0.W8() == false) goto L5;
        return -1;
    L5:
        d1 r1 = ((com.yy.hiyo.channel.cbase.context.c) b().getMvpContext()).getChannel().t3();
        List<m1> r2 = r0.E();
        int r3 = 0;
    L7:
        if (r3 >= r2.size()) goto L19;
        m1 r4 = r2.get(r3);
        if (r4.a != 1) goto L14;
        if (r1.O(com.yy.appbase.account.b.n()) == true) goto L14;
    L18:
        r3 = r3 + 1;
    L14:
        if (0 != r4.b) goto L18;
        if (e0.c(r4.c) == true) goto L18;
        return r3;
    L19:
        return -1;
    }

    private boolean f() {
        com.yy.hiyo.channel.cbase.e r0 = com.yy.hiyo.channel.cbase.e.b;
        if (r0.getBoolean("key_showed_tips_when_first_enter_voice_room", false) == true) goto L10;
        int r3 = e();
        if (r3 >= 0) goto L7;
        return false;
    L7:
        if (c(r3, x0.k(R.string.tips_seat_guide)) == false) goto L12;
        r0.putBoolean("key_showed_tips_when_first_enter_voice_room", true);
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.seat.seattip.e
    public boolean a() {
        return f();
    }
}
