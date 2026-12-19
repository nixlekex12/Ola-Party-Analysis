package com.yy.hiyo.channel.component.seat.seattip;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.v8;
import com.yy.appbase.util.w;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends a {
    static final /* synthetic */ l<Object>[] c = null;

    @NotNull
    private final w b;

    static {
        c = new l[]{z.i(new PropertyReference1Impl(d.class, "userService", "getUserService()Lcom/yy/appbase/service/IUserInfoService;", 0))};
    }

    public d(@NotNull SeatTipsPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "seatPresenter");
        super(r2);
        this.b = new w(g0.class);
    }

    private final g0 e() {
        return (g0) this.b.a(this, c[0]);
    }

    @Override // com.yy.hiyo.channel.component.seat.seattip.e
    public boolean a() {
        int r0 = b().getChannel().R2().yf().getMode();
        boolean r1 = false;
        if (r0 != 10) goto L5;
    L15:
        m.l("PeopleEnterRoomBubbleSt", "check -1", new Object[0]);
        long r6 = b().getChannel().v().enterUid;
        if (r6 > 0) goto L18;
        return false;
    L18:
        m.l("PeopleEnterRoomBubbleSt", "check 1", new Object[0]);
        com.yy.appbase.unifyconfig.config.a r2 = UnifyConfig.INSTANCE.getConfigData(BssCode.PEOPLE_ENTER_ROOM_TIP);
        Long r8 = null;
        if ((r2 instanceof v8) == false) goto L21;
        v8 r3 = (v8) r2;
    L23:
        if (r3 != null) goto L25;
    L27:
        boolean r4 = false;
    L28:
        if (r4 == true) goto L30;
        return false;
    L30:
        m.l("PeopleEnterRoomBubbleSt", "check 2", new Object[0]);
        g0 r5 = e();
        if (r5 == null) goto L33;
        UserInfoKS r7 = r5.u3(com.yy.appbase.account.b.n());
    L34:
        if (r7 != null) goto L36;
    L50:
        return r1;
    L36:
        if (r7.ver <= 0) goto L50;
        if (b().getChannel().T2().Fa(r6) == false) goto L43;
        m.l("PeopleEnterRoomBubbleSt", "check 3", new Object[0]);
        r1 = d(r6, x0.l(R.string.short_tips_location_seat, new Object[]{r7.nick}));
        if (r1 == false) goto L50;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.I(com.yy.appbase.account.b.n(), r6, b().e());
        goto L50
    L43:
        m.l("PeopleEnterRoomBubbleSt", "check 4", new Object[0]);
        m1 r9 = (m1) r.j0(b().getChannel().T2().Af());
        if (r9 == null) goto L46;
        r8 = Long.valueOf(r9.b);
    L46:
        if (r8 == null) goto L50;
        r1 = d(r8.longValue(), x0.l(R.string.tip_welcome_user, new Object[]{r7.nick}));
        if (r1 == false) goto L50;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.H(com.yy.appbase.account.b.n(), r6, b().e());
        goto L50
    L33:
        r7 = null;
        goto L34
    L25:
        if (r3.a() != true) goto L27;
        r4 = true;
        goto L28
    L21:
        r3 = null;
        goto L23
    L5:
        if (r0 == 11) goto L15;
        if (r0 == 13) goto L15;
        if (r0 == 12) goto L15;
        if (r0 == 14) goto L13;
    L14:
        return false;
    L13:
        if (b().getChannel().R2().yf().isVideoMode() == false) goto L15;
        goto L14
    }
}
