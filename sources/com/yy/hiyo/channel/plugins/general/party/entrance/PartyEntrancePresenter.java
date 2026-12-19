package com.yy.hiyo.channel.plugins.general.party.entrance;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.v1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.hiyo.channel.plugins.general.party.main.PartyPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class PartyEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a o = null;
    private boolean h;
    private boolean i;
    private boolean j;

    @Nullable
    private k k;

    @Nullable
    private com.yy.base.taskexecutor.g l;

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h m;

    @NotNull
    private final c n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ PartyEntrancePresenter a;

        b(PartyEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable z r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 != null) goto L5;
            return;
        L5:
            if (PartyEntrancePresenter.pf(this.a, r2) == true) goto L13;
            k r4 = PartyEntrancePresenter.nf(this.a);
            if (r4 == null) goto L12;
            r4.r3();
            return;
        L12:
            return;
        }
    }

    public static final class c implements v1 {
        final /* synthetic */ PartyEntrancePresenter a;

        public static final class a implements a0 {
            final /* synthetic */ PartyEntrancePresenter a;

            a(PartyEntrancePresenter r1) {
                this.a = r1;
            }

            private final String c(String r4) {
                if (p1.G(r4) == false) goto L15;
                String r0 = null;
                if (r4 == null) goto L7;
                Integer r1 = Integer.valueOf(r4.length());
            L8:
                Intrinsics.e(r1);
                if (r1.intValue() < 15) goto L15;
                StringBuilder r2 = new StringBuilder();
                if (r4 == null) goto L13;
                r0 = r4.substring(0, 15);
                Intrinsics.checkNotNullExpressionValue(r0, "this as java.lang.String…ing(startIndex, endIndex)");
            L13:
                r2.append(r0);
                r2.append("...");
                return r2.toString();
            L7:
                r1 = null;
            L15:
                if (r4 != null) goto L18;
                return "";
            L18:
                return r4;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r1, @Nullable String r2, @Nullable String r3) {
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r4, @Nullable List<UserInfoKS> r5) {
                k r6 = PartyEntrancePresenter.nf(this.a);
                if (r6 == null) goto L12;
                Object[] r1 = new Object[1];
                if (r5 == null) goto L9;
                UserInfoKS r7 = (UserInfoKS) r.h0(r5);
                if (r7 == null) goto L9;
                String r8 = r7.nick;
            L10:
                r1[0] = c(r8);
                String r9 = x0.l(R.string.tips_familt_anchor_living, r1);
                Intrinsics.checkNotNullExpressionValue(r9, "getString(\n             …                        )");
                r6.u3(r9);
                return;
            L9:
                r8 = null;
                goto L10
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return com.yy.appbase.service.callback.z.a(this);
            }
        }

        c(PartyEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v1
        public void a(@NotNull String r5, @NotNull NotifyDataDefine.FamilyShowNotify r6) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r6, "notify");
            if (r6.uid > 0) goto L5;
            return;
        L5:
            if (((GameOpenChannelPresenter) this.a.getPresenter(GameOpenChannelPresenter.class)).jf() == true) goto L9;
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r6.uid, new a(this.a));
            return;
        }
    }

    static {
        o = new a(null);
    }

    public PartyEntrancePresenter() {
        this.m = new com.yy.hiyo.channel.plugins.general.party.entrance.a(this);
        this.n = new c(this);
    }

    public static /* synthetic */ void jf(PartyEntrancePresenter r0) {
        rf(r0);
    }

    public static /* synthetic */ void kf(PartyEntrancePresenter r0, String r1, q r2) {
        wf(r0, r1, r2);
    }

    public static /* synthetic */ void lf(PartyEntrancePresenter r0, String r1, ChannelInfo r2) {
        xf(r0, r1, r2);
    }

    public static /* synthetic */ void mf(PartyEntrancePresenter r0) {
        yf(r0);
    }

    public static final /* synthetic */ k nf(PartyEntrancePresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean pf(PartyEntrancePresenter r0, z r1) {
        return r0.uf(r1);
    }

    private static final void rf(PartyEntrancePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        BasePresenter r4 = r3.getPresenter(PartyPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(PartyPresenter::class.java)");
        PartyPresenter.yf((PartyPresenter) r4, false, 1, null);
    }

    private final void sf() {
        ((l) ServiceManagerProxy.getService(l.class)).tm(e()).E3().t6(com.yy.appbase.account.b.n(), new b(this));
    }

    private final String tf(String r2) {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L7;
        GameInfo r3 = r0.getGameInfoByGid(r2);
        if (r3 == null) goto L7;
        String r4 = r3.getGname();
    L8:
        if (r4 != null) goto L11;
        return "";
    L11:
        return r4;
    L7:
        r4 = null;
        goto L8
    }

    private final boolean uf(z r3) {
        if (1 == getChannel().R2().yf().mode) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r3.d(), e()) == true) goto L7;
        return true;
    }

    private final boolean vf() {
        com.yy.hiyo.channel.cbase.context.c r0 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r0 == null) goto L11;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L11;
        d1 r2 = r1.t3();
        if (r2 == null) goto L11;
        if (r2.d4() != 1) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == true) goto L25;
        com.yy.hiyo.channel.cbase.context.c r4 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r4 == null) goto L22;
        e0 r5 = r4.getChannel();
        if (r5 == null) goto L22;
        d1 r6 = r5.t3();
        if (r6 == null) goto L22;
        if (r6.d4() != (-1)) goto L22;
        boolean r7 = true;
    L23:
        if (r7 == true) goto L25;
        return true;
    L22:
        r7 = false;
    L25:
        return false;
    L11:
        r3 = false;
        goto L12
    }

    private static final void wf(final PartyEntrancePresenter r13, String r14, q r15) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        int r0 = r15.b;
        if (r0 != q.b.R) goto L31;
        q.a r1 = r15.c;
        if (r1 == null) goto L55;
        NotifyDataDefine.AnchorSitDown r2 = r1.T;
        if (r2 == null) goto L56;
        m.l("PartyEntrancePresenter", "anchorSitDown:%s", new Object[]{r2});
        String r3 = r15.c.T.gid;
        Intrinsics.checkNotNullExpressionValue(r3, "notify.notify.anchorSitDown.gid");
        String r4 = r13.tf(r3);
        long r9 = com.yy.base.utils.d1.n("key_party_icon_animator" + r14, 0);
        if (com.yy.base.utils.r.e(r4) == false) goto L11;
    L19:
        long r10 = (r9 / ((long) 1000)) / ((long) 60);
        if (r10 <= 10) goto L26;
        k r16 = r13.k;
        if (r16 == null) goto L24;
    L23:
        r16.t3();
    L24:
        r13.h = true;
        r13.i = false;
        r13.j = false;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.R4();
        return;
    L26:
        if (r10 <= 1) goto L61;
        r16 = r13.k;
        if (r16 == null) goto L24;
    L61:
        return;
    L11:
        if ("chat".equals(r15.c.T.gid) == true) goto L19;
        long r11 = com.yy.base.utils.d1.n("key_party_plugin_tips" + r14, 0);
        if (r11 == 0) goto L16;
        long r5 = 60;
        if (((((System.currentTimeMillis() - r11) / ((long) 1000)) / r5) / r5) > 1) goto L16;
        return;
    L16:
        r13.h = false;
        r13.i = true;
        r13.j = false;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.f5();
        com.yy.base.utils.d1.x("key_party_plugin_tips" + r14, System.currentTimeMillis());
        k r17 = r13.k;
        if (r17 == null) goto L58;
        String r18 = x0.l(R.string.short_tips_party_open, new Object[]{r4});
        Intrinsics.checkNotNullExpressionValue(r18, "getString(\n             …                        )");
        r17.u3(r18);
        return;
    L58:
        return;
    L56:
        return;
    L55:
        return;
    L31:
        if (r0 != q.b.S) goto L41;
        q.a r19 = r15.c;
        if (r19 == null) goto L62;
        NotifyDataDefine.SubFirstOnline r110 = r19.U;
        if (r110 == null) goto L63;
        m.l("PartyEntrancePresenter", "subFirstOnline:%s", new Object[]{r110});
        k r111 = r13.k;
        if (r111 == null) goto L39;
        r111.t3();
    L39:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.R4();
        r13.h = true;
        r13.i = false;
        r13.j = false;
        return;
    L63:
        return;
    L62:
        return;
    L41:
        if (r0 != q.b.T) goto L65;
        q.a r6 = r15.c;
        if (r6 != null) goto L45;
        return;
    L45:
        if (r6.V == null) goto L67;
        long r12 = com.yy.base.utils.d1.n("key_party_hot_animator" + r14, 0);
        if (r12 != 0) goto L49;
    L51:
        com.yy.base.utils.d1.x("key_party_hot_animator" + r14, System.currentTimeMillis());
        m.l("PartyEntrancePresenter", "subSecondOnline:%s", new Object[]{r15.c.V});
        com.yy.hiyo.channel.base.service.j r112 = ((l) ServiceManagerProxy.getService(l.class)).tm(r15.c.V.channelId);
        if (r112 == null) goto L68;
        r112.x().qa(new com.yy.hiyo.channel.plugins.general.party.entrance.b(r13));
        return;
    L68:
        return;
    L49:
        if ((((System.currentTimeMillis() - r12) / ((long) 1000)) / ((long) 60)) > 5) goto L51;
        return;
    L67:
        return;
    }

    private static final void xf(PartyEntrancePresenter r2, String r3, ChannelInfo r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r4 == null) goto L9;
        r2.h = false;
        r2.i = false;
        r2.j = true;
        k r5 = r2.k;
        if (r5 == null) goto L7;
        String r6 = x0.l(R.string.short_tips_party_hot, new Object[]{r4.name});
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.short…ips_party_hot, info.name)");
        r5.u3(r6);
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.e5();
        return;
    }

    private static final void yf(PartyEntrancePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.sf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r1, long r2) {
        super.Hc(r1, r2);
        qf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
        super.g5(r2, r3);
        k r4 = this.k;
        if (r4 == null) goto L13;
        boolean r0 = false;
        if (r3 == null) goto L11;
        ChannelInfo r5 = r3.baseInfo;
        if (r5 == null) goto L11;
        if (r5.version != 0) goto L11;
        r0 = true;
    L11:
        r4.s3(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        if (getChannel().v().openParty == true) goto L5;
    L9:
        ((l) ServiceManagerProxy.getService(l.class)).Cb(this.m);
        com.yy.base.utils.d1.x("key_party_icon_animator" + r3.getChannel().e(), System.currentTimeMillis());
        return;
    L5:
        if (vf() == false) goto L9;
        if (((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf() == true) goto L9;
        ((PartyPresenter) getPresenter(PartyPresenter.class)).Nf(false);
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((l) ServiceManagerProxy.getService(l.class)).Fl(this.m);
        com.yy.base.utils.d1.x("key_party_icon_animator" + ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e(), 0);
        e0 r0 = getChannel();
        if (r0 == null) goto L8;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        r1.Ea(this.n);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        m.l("PartyEntrancePresenter", r3 + " onMyRoleChanged " + r4, new Object[0]);
        u.r(new com.yy.hiyo.channel.plugins.general.party.entrance.c(this), 1500);
    }

    public final void qf() {
        if (this.l != null) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L11;
        com.yy.base.taskexecutor.g r0 = this.l;
        if (r0 == null) goto L12;
        r0.execute(n.f(this, new d(this)));
        return;
    L12:
        return;
    }
}
