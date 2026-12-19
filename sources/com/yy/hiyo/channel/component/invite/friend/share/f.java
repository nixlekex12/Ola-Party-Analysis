package com.yy.hiyo.channel.component.invite.friend.share;

import androidx.annotation.NonNull;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.appbase.util.r;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.invite.InviteData;
import com.yy.hiyo.share.base.dataprovider.ShareDataProvider;
import com.yy.hiyo.share.base.n;
import com.yy.socialplatformbase.data.HagoShareData;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class f {
    private com.yy.hiyo.mvp.base.h a;
    private ShareDataProvider b;
    private com.yy.framework.core.ui.dialog.frame.h c;
    private long d;

    class a implements com.yy.hiyo.share.base.dataprovider.b {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void a() {
            f.f(this.a);
        }

        @Override // com.yy.hiyo.share.base.dataprovider.b
        public void onStart() {
            f.e(this.a);
        }
    }

    class b implements com.yy.hiyo.share.base.k {
        final /* synthetic */ int a;
        final /* synthetic */ InviteData b;
        final /* synthetic */ f c;

        b(f r1, int r2, InviteData r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.share.base.k
        public void a(n r5) {
            int r0 = this.a;
            if (r0 != 13) goto L5;
        L12:
            f.g(this.c, r0, this.b, r5, null);
            return;
        L5:
            if (r0 == 17) goto L12;
            if (r0 == 18) goto L12;
            if (r0 == 19) goto L12;
            f.h(this.c, r0, r5);
        }
    }

    class c implements com.yy.hiyo.share.base.g {
        private boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ f c;

        c(f r1, int r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NonNull com.yy.hiyo.share.base.g.a r5) {
            m.l("shareReal", "onResult, code %d, msg %s, hasReported %b", new Object[]{Integer.valueOf(r5.a()), r5.b(), Boolean.valueOf(this.a)});
            if (r5.a() == 1) goto L5;
            return;
        L5:
            if (this.a == false) goto L7;
            return;
        L7:
            if ((f.i(this.c) instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L12;
            this.a = true;
            new k(((com.yy.hiyo.channel.cbase.context.c) f.i(this.c)).getChannel()).b(this.b);
            return;
        }
    }

    class d implements t {
        final /* synthetic */ InviteData a;
        final /* synthetic */ com.yy.socialplatformbase.callback.h b;
        final /* synthetic */ f c;

        d(f r1, InviteData r2, com.yy.socialplatformbase.callback.h r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(String r1, long r2) {
            this.b.a(true);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(List<UserInfoKS> r7) {
            boolean r0 = false;
            if (r7 != null) goto L5;
        L7:
            UserInfoKS r8 = null;
        L8:
            if (r8 != null) goto L10;
        L14:
            com.yy.socialplatformbase.callback.h r9 = this.b;
            r0 = true;
        L15:
            r9.a(r0);
            return;
        L10:
            if (r8.ver <= 0) goto L14;
            if (r.a(this.a.m, r8.region) == false) goto L14;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_cross_region_invite_channel), 0);
            r9 = this.b;
            goto L15
        L5:
            if (r7.isEmpty() == true) goto L7;
            r8 = r7.get(0);
            goto L8
        }
    }

    public f(@NotNull com.yy.hiyo.mvp.base.h r1, ShareDataProvider r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(f r0, InviteData r1, String r2, n r3) {
        r0.s(r1, r2, r3);
    }

    public static /* synthetic */ void b(f r0, InviteData r1, long r2, com.yy.socialplatformbase.callback.h r4) {
        r0.p(r1, r2, r4);
    }

    public static /* synthetic */ Unit c(f r0, InviteData r1, int r2, String r3, HagoShareData.a r4) {
        return r0.q(r1, r2, r3, r4);
    }

    public static /* synthetic */ void d(f r0, String r1, InviteData r2, String r3, int r4, String r5, String r6, String r7, n r8, String r9) {
        r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    static /* synthetic */ void e(f r0) {
        r0.w();
    }

    static /* synthetic */ void f(f r0) {
        r0.o();
    }

    static /* synthetic */ void g(f r0, int r1, InviteData r2, n r3, String r4) {
        r0.m(r1, r2, r3, r4);
    }

    static /* synthetic */ void h(f r0, int r1, n r2) {
        r0.u(r1, r2);
    }

    static /* synthetic */ com.yy.hiyo.mvp.base.h i(f r0) {
        return r0.a;
    }

    private String j(int r3) {
        if (r3 != 3) goto L7;
        return "text_channel";
    L7:
        if (r3 != 1) goto L10;
        return "voice_channel";
    L10:
        if (r3 != 2) goto L14;
        return "live_channel";
    L14:
        if (r3 != 4) goto L17;
        return "team_up_room";
    L17:
        return "voice_channel";
    }

    private String k(int r3) {
        if (r3 != 3) goto L8;
        int r4 = R.string.desc_join_group_room;
    L6:
        return x0.k(r4);
    L8:
        if (r3 != 1) goto L12;
        return x0.k(R.string.desc_join_party_room);
    L12:
        if (r3 != 2) goto L15;
        r4 = R.string.desc_join_live_room;
        goto L6
    L15:
        if (r3 != 4) goto L18;
        r4 = R.string.tip_share_team_up_content;
        goto L6
    L18:
        return x0.k(R.string.desc_join_party_room);
    }

    private String l(int r3) {
        if (r3 != 3) goto L8;
        int r4 = R.string.title_share_invite_to_group;
    L6:
        return x0.k(r4);
    L8:
        if (r3 != 1) goto L12;
        return x0.k(R.string.title_share_invite_to_party);
    L12:
        if (r3 != 2) goto L15;
        r4 = R.string.title_share_invite_to_live_room;
        goto L6
    L15:
        if (r3 != 4) goto L18;
        r4 = R.string.title_share_invite_to_team_up;
        goto L6
    L18:
        return x0.k(R.string.title_share_invite_to_party);
    }

    private void m(final int r14, final InviteData r15, final n r16, @Nullable final String r17) {
        String r0 = t1.a("hago://channel/exactlyChannel?channelId=%s&show_guide=false&channel_token=%s&targetShare=%s", "channel_entry", String.valueOf(154));
        if ("hago.amongus".equals(r15.s) == false) goto L5;
        r0 = t1.a(r0, "isamongus", "1");
    L5:
        final String r4 = r0;
        final String r2 = j(r15.q);
        final String r6 = l(r15.q);
        final String r7 = k(r15.q);
        r15.j.a(new com.yy.hiyo.channel.component.invite.friend.share.c(this, r2, r15, r4, r14, r6, r7, r17, r16));
    }

    private com.yy.framework.core.ui.dialog.frame.h n() {
        if (this.c != null) goto L8;
        if (this.a == null) goto L8;
        this.c = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
    L8:
        return this.c;
    }

    private void o() {
        if (this.a != null) goto L5;
        return;
    L5:
        com.yy.framework.core.ui.dialog.frame.h r0 = this.c;
        if (r0 == null) goto L9;
        r0.a();
        return;
    }

    private /* synthetic */ void p(InviteData r3, long r4, com.yy.socialplatformbase.callback.h r6) {
        com.yy.hiyo.channel.base.bean.invite.b r0 = r3.i;
        if (r0 != null) goto L5;
    L9:
        r6.a(true);
        return;
    L5:
        if (r0.a() == true) goto L9;
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r4, new d(this, r3, r6));
    }

    private /* synthetic */ Unit q(final InviteData r3, int r4, String r5, HagoShareData.a r6) {
        r6.F(r3.d);
        r6.G(r3.h);
        r6.E(r3.v);
        r6.D(r3.u);
        r6.C(0);
        r6.I(r3.a);
        r6.J(new e(this, r3));
        if (r4 != 16) goto L7;
        if (r5 == null) goto L7;
        r6.K(2);
        r6.N(r5);
    L7:
        return Unit.a;
    }

    private /* synthetic */ void r(String r17, final InviteData r18, String r19, final int r20, String r21, String r22, final String r23, n r24, String r25) {
        String r5 = "";
        if ("text_channel".equalsIgnoreCase(r17) == false) goto L7;
        String r4 = r18.e;
        if (r4 != null) goto L12;
        r4 = "";
    L12:
        String r14 = r4;
    L15:
        if (r18.n == false) goto L20;
        com.yy.appbase.unifyconfig.config.a r6 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r6 instanceof q2) == false) goto L20;
        r5 = p1.o(((q2) r6).a().H, new Object[]{r18.c});
    L20:
        if (p1.G(r5) == false) goto L22;
        String r7 = t1.a(r5, "useNativeDetail", "true");
    L23:
        HagoShareData r8 = HagoShareData.build(1, r17, com.yy.appbase.account.b.n(), r18.c, r21, r18.d, r22, r7, r14, new com.yy.hiyo.channel.component.invite.friend.share.d(this, r18, r20, r23));
        HashMap r9 = new HashMap();
        r9.put("gid", r18.a);
        r9.put("roomid", r18.c);
        r9.put("is_me_anchor_in_room", r18.A);
        r9.put("is_seat_in_room", r18.B);
        r9.put(RemoteMessageConst.FROM, "channel");
        r24.g(r9);
        r24.h(r8);
        u(r20, r24);
        return;
    L22:
        r7 = p1.o(r19, new Object[]{r18.c, r25, Integer.valueOf(r20)});
        goto L23
    L7:
        UserInfoKS r10 = ((g0) ServiceManagerProxy.c().U(g0.class)).u3(r18.h);
        if (r10 != null) goto L10;
    L13:
        r14 = "";
        goto L15
    L10:
        if (r10.ver <= 0) goto L13;
        r4 = r10.avatar;
        goto L12
    }

    private /* synthetic */ void s(InviteData r2, String r3, n r4) {
        m(16, r2, r4, r3);
    }

    private void u(int r3, n r4) {
        if (r4 == null) goto L5;
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)).LB(r3, r4, new c(this, r3));
        return;
    }

    private void w() {
        if (this.a != null) goto L5;
        return;
    L5:
        n().x(new m0());
    }

    public void t(int r6, InviteData r7) {
        if ((System.currentTimeMillis() - this.d) >= 2000) goto L6;
        m.d("FTVoiceRoom", "share too frequent", new Object[0]);
        return;
    L6:
        this.d = System.currentTimeMillis();
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class);
        if (r0 != null) goto L10;
        return;
    L10:
        if (r6 != 10) goto L12;
    L22:
        this.b.M();
        this.b.b(new a(this));
        this.b.d(new b(this, r6, r7));
        return;
    L12:
        if (r6 == 5) goto L22;
        if (r6 == 9) goto L22;
        if (r6 == 13) goto L22;
        if (r6 == 17) goto L22;
        if (r0.sj(r6) == true) goto L22;
    }

    public void v(final InviteData r3, final String r4) {
        if (((com.yy.hiyo.share.base.c) ServiceManagerProxy.d().U(com.yy.hiyo.share.base.c.class)) != null) goto L5;
        return;
    L5:
        this.b.d(new com.yy.hiyo.channel.component.invite.friend.share.b(this, r3, r4));
    }
}
