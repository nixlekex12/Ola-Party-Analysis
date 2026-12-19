package com.yy.hiyo.channel.component.profile.profilecard.voiceroom;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.f9;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.UserTagLocation;
import com.yy.hiyo.channel.base.bean.d2;
import com.yy.hiyo.channel.base.bean.e2;
import com.yy.hiyo.channel.base.bean.h0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.rolepermission.RolePermission;
import com.yy.hiyo.channel.base.rolepermission.RoleSession;
import com.yy.hiyo.channel.base.service.b1;
import com.yy.hiyo.channel.base.service.m0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardStyle;
import com.yy.hiyo.channel.component.profile.profilecard.base.j0;
import com.yy.hiyo.channel.component.profile.profilecard.widget.HorFunctionListView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardBrowserView;
import com.yy.hiyo.channel.component.profile.profilecard.widget.ProfileCardButton;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.relation.base.RelationNumInfo;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.RelativePos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import net.ihago.money.api.anchorlevel.AnchorLevelInfo;
import net.ihago.money.api.anchorlevel.GetAnchorLevelByUIDRes;
import net.ihago.money.api.anchorlevel.SubLevelConfig;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public class w extends com.yy.hiyo.channel.component.profile.profilecard.base.l implements com.yy.hiyo.channel.cbase.tools.f {
    private ProfileCardBrowserView A;
    private ProfileCardBrowserView B;
    private ProfileCardBrowserView C;
    private ProfileCardBrowserView D;
    private ProfileCardButton E;
    private com.yy.weight.bubble.g F;
    private final com.yy.hiyo.channel.base.service.j G;
    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> H;
    private final com.yy.base.event.kvo.helper.a I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Runnable f939J;
    private final Runnable K;
    private final com.yy.appbase.degrade.c<com.yy.hiyo.wallet.base.revenue.gift.bean.d> L;
    protected com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e t;
    private com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a u;
    private final com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d v;
    private boolean w;
    private ProfileCardBrowserView x;
    private ProfileCardBrowserView y;
    private ProfileCardBrowserView z;

    class a implements com.yy.appbase.callback.b<List<e2>> {
        final /* synthetic */ long a;
        final /* synthetic */ w b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.profile.profilecard.voiceroom.w$a$a, reason: collision with other inner class name */
        class C1335a implements m0 {
            final /* synthetic */ List a;
            final /* synthetic */ a b;

            C1335a(a r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.m0
            public void onError(int r3, @Nullable String r4) {
                if (w.q1(this.b.b) == null) goto L6;
                w.r1(this.b.b).g0(this.a, this.b.a);
                return;
            }

            @Override // com.yy.hiyo.channel.base.service.m0
            public void onSuccess(int r12) {
                if (w.o1(this.b.b) != null) goto L5;
                return;
            L5:
                if (r12 != 1) goto L10;
                String r1 = "";
                e2 r13 = new e2(new d2.a(0, 0, "", "", "", "", "", ""), "", "", 0);
                r13.f(true);
                this.a.add(0, r13);
                ChannelPluginData r14 = w.Z0(this.b.b).R2().yf();
                if (r14 == null) goto L9;
                r1 = r14.getId();
            L9:
                com.yy.hiyo.channel.base.hiido.c r2 = com.yy.hiyo.channel.base.hiido.c.a;
                a r15 = this.b;
                long r4 = r15.a;
                String r6 = r15.b.t.c;
                r2.g(6, r4, r6, r1);
            L10:
                w.p1(this.b.b).g0(this.a, this.b.a);
            }
        }

        a(w r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<e2> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<e2> r4, Object... r5) {
            if (w.Z0(this.b).w3().oc() == true) goto L5;
            w.s1(this.b).B5(this.a, new C1335a(this, r4));
            return;
        L5:
            if (w.a1(this.b) == null) goto L9;
            w.l1(this.b).g0(r4, this.a);
            return;
        }
    }

    class b extends com.yy.appbase.degrade.d<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((com.yy.hiyo.wallet.base.revenue.gift.bean.d) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((com.yy.hiyo.wallet.base.revenue.gift.bean.d) r1);
        }

        public boolean h(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            return false;
        }

        public void i(com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
            com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "onAppendItem fetchGoldenBeansValue", new Object[0]);
            w.n1(this.a);
        }
    }

    class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.profilecard.b> {
        final /* synthetic */ w a;

        c(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.profile.profilecard.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(com.yy.hiyo.channel.component.profile.profilecard.b r2, Object... r3) {
            if (w.t1(this.a) != null) goto L5;
        L9:
            com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "fetchFansGroupValue return", new Object[0]);
            return;
        L5:
            if (w.u1(this.a) == null) goto L9;
            w.b1(this.a).k0(r2);
        }
    }

    class d implements com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> {
        final /* synthetic */ w a;

        d(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.component.profile.fanslv.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            com.yy.base.logger.m.d("VoiceRoomProfileCardManager", "fetchFansGroupValue error, code=%d", new Object[]{Integer.valueOf(r1)});
        }

        public void a(com.yy.hiyo.channel.component.profile.fanslv.b r3, Object... r4) {
            if (r3.b().f() != null) goto L5;
        L7:
            boolean r5 = false;
        L9:
            if (w.c1(this.a) != null) goto L11;
        L18:
            com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "fetchFansGroupValue return", new Object[0]);
            return;
        L11:
            if (w.u1(this.a) == null) goto L18;
            if (r5 == true) goto L15;
        L16:
            w.d1(this.a).p0(r3);
            return;
        L15:
            if (w.u1(this.a).O5().booleanValue() == true) goto L16;
            return;
        L5:
            if (r3.b().f().b().c() == false) goto L7;
            r5 = true;
            goto L9
        }
    }

    class e implements com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d.b {
        final /* synthetic */ w a;

        e(w r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d.b
        public void R(long r2) {
            com.yy.base.logger.m.d("VoiceRoomProfileCardManager", "fetchCharmAndContributionValue error, code=%d", new Object[]{Long.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d.b
        public void a(long r2, long r4) {
            this.a.j2(r2);
            this.a.k2(r4);
        }
    }

    class f implements com.yy.hiyo.wallet.base.revenue.a {
        final /* synthetic */ w a;

        f(w r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r1, @NotNull String r3) {
            com.yy.base.logger.m.d("VoiceRoomProfileCardManager", "queryUserPayLevel error code= %d", new Object[]{Long.valueOf(r1)});
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r2) {
            w.e1(this.a, r2);
        }
    }

    class g implements b1 {
        final /* synthetic */ com.yy.hiyo.channel.base.service.l a;
        final /* synthetic */ w b;

        g(w r1, com.yy.hiyo.channel.base.service.l r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.b1
        public void a(long r1, @org.jetbrains.annotations.Nullable String r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.b1
        public void b(@org.jetbrains.annotations.Nullable List<Integer> r3, @org.jetbrains.annotations.Nullable List<Integer> r4, int r5, String r6) {
            if (w.f1(this.b) == null) goto L13;
            j0 r0 = w.g1(this.b);
            if (r3 == null) goto L7;
            List<h0> r7 = this.a.sD(r3);
        L8:
            if (r4 == null) goto L10;
            List<h0> r8 = this.a.sD(r4);
        L11:
            r0.v0(r7, r8, r5, r6);
            return;
        L10:
            r8 = Collections.emptyList();
            goto L11
        L7:
            r7 = Collections.emptyList();
            goto L8
        }
    }

    class h implements com.yy.appbase.callback.b<GetAnchorLevelByUIDRes> {
        final /* synthetic */ w a;

        h(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetAnchorLevelByUIDRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(GetAnchorLevelByUIDRes r5, Object... r6) {
            boolean r1 = false;
            if (com.yy.base.utils.r.o(new Object[]{w.h1(this.a), r5, r5.info}) == true) goto L5;
            return;
        L5:
            if (r5.punish_info.__isDefaultInstance() == false) goto L7;
        L11:
            if (r1 == true) goto L15;
            w r7 = this.a;
            AnchorLevelInfo r8 = r5.info;
            w.i1(r7, r8.level_icon_small, r8.level_name, r8.level_id.intValue());
            return;
        L15:
            return;
        L7:
            if (r5.punish_info.punish_level_info.__isDefaultInstance() == true) goto L11;
            SubLevelConfig r9 = r5.punish_info.punish_level_info;
            if (r9 == null) goto L11;
            w.i1(this.a, r9.level_icon_small, r9.level_name, r9.level_id.intValue());
            r1 = true;
            goto L11
        }
    }

    class i implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ w a;

        i(w r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r2) {
            this.a.M(r2);
            w.j1(this.a);
            com.yy.base.taskexecutor.u.Z(w.k1(this.a));
            return true;
        }
    }

    class j implements Function1<com.yy.hiyo.channel.base.bean.fansgroup.a, Unit> {
        final /* synthetic */ w a;

        j(w r1) {
            this.a = r1;
        }

        public Unit a(com.yy.hiyo.channel.base.bean.fansgroup.a r4) {
            if (w.m1(this.a) == null) goto L7;
            w.m1(this.a).u3(r4.b());
            w.m1(this.a).s3(r4.c());
            return null;
        L7:
            return null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.channel.base.bean.fansgroup.a r1) {
            return a(r1);
        }
    }

    public w(@NonNull Context r1, @NonNull com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r2, com.yy.hiyo.channel.base.service.j r3) {
        super(r1, r2);
        this.v = new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d();
        this.w = false;
        this.H = null;
        this.I = new com.yy.base.event.kvo.helper.a(this);
        this.f939J = new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.f(this);
        this.K = new n(this);
        this.L = new b(this);
        this.t = r2;
        this.G = r3;
    }

    private void A1() {
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d r0 = this.v;
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r1 = this.t;
        r0.a(r1.c, r1.b, new e(this));
    }

    private void B1() {
        ChannelDetailInfo r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.t.c).x().a1();
        if (r0 == null) goto L6;
        s0(this.t.b, r0.baseInfo);
        return;
    }

    private void C1(long r3) {
        com.yy.hiyo.channel.anchorfansclub.b r0 = (com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class);
        if (r0 == null) goto L6;
        r0.eH(r3, new j(this));
        return;
    }

    private void D1() {
        this.g.sb(this.t.b, new d(this));
    }

    private void E1() {
        com.yy.hiyo.channel.component.profile.profilecard.base.q r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.fa(this.t.b, new m(this));
    }

    private void F1() {
        new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.c().a(this.G.e(), new o(this));
    }

    private void G1() {
        if (this.g != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.service.l r0 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
        if (r0 != null) goto L8;
        return;
    L8:
        this.g.e9(this.t.b, new g(this, r0));
    }

    private void H1() {
        ((com.yy.hiyo.wallet.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.l.class)).Rj(this.t.b, new f(this));
    }

    public static /* synthetic */ void I0(w r0, View r1) {
        r0.Q1(r1);
    }

    private void I1() {
        u0(this.b.b, S());
    }

    public static /* synthetic */ void J0(w r0, View r1) {
        r0.N1(r1);
    }

    private com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> J1() {
        if (this.H != null) goto L6;
        this.H = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("profile_golden_beans", this.L);
    L6:
        return this.H;
    }

    public static /* synthetic */ void K0(w r0, View r1) {
        r0.S1(r1);
    }

    private void K1(long r4) {
        ((com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.service.l.class)).Zy(r4, UserTagLocation.LOCATION_MINI_CARD.getLocation(), new a(this, r4));
    }

    public static /* synthetic */ void L0(w r0, View r1) {
        r0.W1(r1);
    }

    private void L1() {
        View r0 = LayoutInflater.from(this.a).inflate(R.layout.layout_golden_beans_guide_channel, null);
        BubbleStyle r1 = (BubbleStyle) r0.findViewById(R.id.bll_root);
        r1.setFillColor(Color.parseColor("#59CB31"));
        r1.setCornerRadius(w0.d(3.0f));
        r1.setPadding(0, 0, w0.d(12.0f), 0);
        this.F = new com.yy.weight.bubble.g(r0, r1);
    }

    public static /* synthetic */ Unit M0(w r0, Boolean r1, Long r2, Boolean r3, Long r4) {
        return r0.a2(r1, r2, r3, r4);
    }

    private /* synthetic */ void M1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.c8(this.t.b);
        return;
    }

    public static /* synthetic */ void N0(w r0) {
        r0.c2();
    }

    private /* synthetic */ void N1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.va(this.t.b);
        return;
    }

    public static /* synthetic */ void O0(w r0, View r1) {
        r0.M1(r1);
    }

    private /* synthetic */ void O1(View r5) {
        if (this.u == null) goto L9;
        H();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L7;
        this.u.Zd(this.t.b);
        return;
    L7:
        this.u.Y(this.t.b);
        return;
    }

    public static /* synthetic */ void P0(w r0, View r1) {
        r0.T1(r1);
    }

    private /* synthetic */ void P1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.F3(this.t.b);
        return;
    }

    public static /* synthetic */ void Q0(w r0, View r1) {
        r0.V1(r1);
    }

    private /* synthetic */ void Q1(View r4) {
        if (this.u == null) goto L10;
        H();
        if (this.t.h.getRole() != 10) goto L7;
        boolean r5 = true;
    L8:
        this.u.Uc(this.t.b, r5);
        return;
    L7:
        r5 = false;
        goto L8
    }

    public static /* synthetic */ void R0(w r0) {
        r0.b2();
    }

    private /* synthetic */ void R1(View r3) {
        if (com.yy.appbase.util.v.b("voice_room_profile_charm_value") == true) goto L5;
        return;
    L5:
        if (this.u == null) goto L9;
        H();
        this.u.x8(this.t.b);
        return;
    }

    public static /* synthetic */ void S0(w r0, View r1) {
        r0.U1(r1);
    }

    private /* synthetic */ void S1(View r3) {
        if (com.yy.appbase.util.v.b("voice_room_profile_contribution_value") == true) goto L5;
        return;
    L5:
        if (this.u == null) goto L9;
        H();
        this.u.id(this.t.b);
        return;
    }

    public static /* synthetic */ void T0(w r0, View r1) {
        r0.P1(r1);
    }

    private /* synthetic */ void T1(View r3) {
        if (com.yy.appbase.util.v.b("voice_room_profile_charm_value") == true) goto L5;
        return;
    L5:
        if (this.u == null) goto L9;
        H();
        this.u.p9(this.t.b);
        return;
    }

    public static /* synthetic */ void U0(w r0, View r1) {
        r0.R1(r1);
    }

    private /* synthetic */ void U1(View r3) {
        if (this.u == null) goto L6;
        H();
        this.u.Y4(this.t.b);
        return;
    }

    public static /* synthetic */ void V0(w r0, View r1) {
        r0.Y1(r1);
    }

    private /* synthetic */ void V1(View r4) {
        if (com.yy.appbase.util.v.b("voice_room_profile_golden_beans_value") == true) goto L5;
    L7:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "picture_bean_but_click").p("room_id", this.t.c);
        if (com.yy.base.env.l.v0() == false) goto L10;
        String r0 = "1";
    L11:
        com.yy.yylite.commonbase.hiido.a r6 = r5.p("mode_key", r0);
        RoomTrack r1 = RoomTrack.INSTANCE;
        com.yy.yylite.commonbase.hiido.i.O(r6.p("gid", r1.getPluginId(this.t.c)).p("user_role", String.valueOf(r1.getUserRole(this.t.c))));
        return;
    L10:
        r0 = "2";
        goto L11
    L5:
        if (this.u == null) goto L7;
        H();
        this.u.q4(this.t.b);
        goto L7
    }

    public static /* synthetic */ void W0(w r0, List r1, RelationInfo r2, Relation r3) {
        r0.X1(r1, r2, r3);
    }

    private /* synthetic */ void W1(View r6) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class) == null) goto L10;
        H();
        long r0 = this.t.z;
        long r2 = com.yy.appbase.account.b.n();
        com.yy.hiyo.channel.anchorfansclub.b r7 = (com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class);
        long r1 = this.t.z;
        if (r0 != r2) goto L7;
        r7.mt(r1);
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "small_card_entry_click"));
        return;
    L7:
        r7.yq(r1);
        goto L8
    }

    public static /* synthetic */ void X0(w r0, com.yy.hiyo.channel.component.profile.giftwall.a r1) {
        r0.Z1(r1);
    }

    private /* synthetic */ void X1(List r9, RelationInfo r10, Relation r11) {
        if (r9.size() > 0) goto L5;
        return;
    L5:
        int r2 = 2;
        int r3 = 1;
        if (r9.size() != 1) goto L8;
        this.m.setTextState(0);
    L10:
        if (r11.getValue() == Relation.FOLLOW.getValue()) goto L19;
        if (r10.isFollow() == false) goto L19;
        if (this.t.b == com.yy.appbase.account.b.n()) goto L19;
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r12 = this.t;
        if (r12.o != 15) goto L19;
        com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "follow uid:%s, role:%s", new Object[]{Long.valueOf(r12.b), Integer.valueOf(this.t.o)});
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(v2.h));
    L19:
        if (r10.isFollow() == false) goto L21;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ola_chat_enter_show").p("clicked_uid", r10.getUid() + "").p("user_uid", com.yy.appbase.account.b.n() + ""));
        this.m.setFollowEachBg(this.a.getResources().getDrawable(R.drawable.bg_follow_base));
        this.m.setFollowingBg(this.a.getResources().getDrawable(R.drawable.bg_follow_base));
        this.m.setFollowIcon(this.a.getResources().getDrawable(R.drawable.icon_follow_chat));
        this.m.setFollowText(x0.k(R.string.profile_chat));
        this.m.setFollowingTextColor(Integer.valueOf(com.yy.base.utils.i.e("#FFFFFF")));
        this.m.setFollowEachTextColor(Integer.valueOf(com.yy.base.utils.i.e("#FFFFFF")));
    L22:
        int r0 = 4;
        if (r9.size() > 1) goto L25;
    L36:
        r0 = 1;
        r2 = 1;
    L37:
        Iterator r13 = r9.iterator();
    L39:
        if (r13.hasNext() == false) goto L51;
        HorFunctionListView.b r14 = (HorFunctionListView.b) r13.next();
        LinearLayout.LayoutParams r15 = (LinearLayout.LayoutParams) r14.d().getLayoutParams();
        if ((r14.c() instanceof FollowView) == false) goto L45;
        float r1 = r2;
    L43:
        r15.weight = r1;
    L50:
        r14.d().setLayoutParams(r15);
        goto L39
    L45:
        if ((r14.c() instanceof YYImageView) == false) goto L48;
        r1 = r3;
        goto L43
    L48:
        if ((r14.c() instanceof ProfileCardButton) == false) goto L50;
        r1 = r0;
        goto L43
    L51:
        return;
    L25:
        if (r10.isFollow() == false) goto L33;
        if (r9.size() <= 2) goto L30;
        r2 = 5;
        r0 = 3;
    L35:
        r3 = 6;
        goto L37
    L30:
        if (this.m.getMIsNewUi() == true) goto L36;
        r0 = 1;
        goto L37
    L33:
        if (r9.size() <= 2) goto L36;
        r2 = 4;
        goto L35
    L21:
        this.m.setFollowText(x0.k(R.string.string_follow));
        goto L22
    L8:
        this.m.setTextState(2);
        goto L10
    }

    public static /* synthetic */ void Y0(w r0, View r1) {
        r0.O1(r1);
    }

    private /* synthetic */ void Y1(View r4) {
        if (this.u == null) goto L6;
        H();
        this.u.v2(this.t.b, this.w);
        return;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.service.j Z0(w r0) {
        return r0.G;
    }

    private /* synthetic */ void Z1(com.yy.hiyo.channel.component.profile.giftwall.a r2) {
        j0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.r0(r2);
        return;
    }

    static /* synthetic */ j0 a1(w r0) {
        return r0.c;
    }

    private /* synthetic */ Unit a2(Boolean r10, Long r11, Boolean r12, Long r13) {
        com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "fetchGoldenBeansValue isVisible %s, bean %s, hasHistorySupperBean %s, supperBean %s", new Object[]{r10, r11, r12, r13});
        l2(r10.booleanValue(), r11.longValue(), r12, r13);
        return null;
    }

    static /* synthetic */ j0 b1(w r0) {
        return r0.c;
    }

    private /* synthetic */ void b2() {
        h2();
    }

    static /* synthetic */ j0 c1(w r0) {
        return r0.c;
    }

    private /* synthetic */ void c2() {
        g2();
    }

    static /* synthetic */ j0 d1(w r0) {
        return r0.c;
    }

    private void d2() {
        com.yy.base.taskexecutor.u.Z(this.f939J);
        ProfileCardButton r0 = this.E;
        if (r0 == null) goto L6;
        this.w = false;
        r0.S();
        return;
    }

    static /* synthetic */ void e1(w r0, int r1) {
        r0.m2(r1);
    }

    static /* synthetic */ j0 f1(w r0) {
        return r0.c;
    }

    static /* synthetic */ j0 g1(w r0) {
        return r0.c;
    }

    private void g2() {
        if (this.B != null) goto L5;
        return;
    L5:
        L1();
        RelativePos r3 = new RelativePos(0, 1);
        this.F.t(this.B, r3, w0.d(12.0f), -w0.d(20.0f), true);
        d1.u("key_show_goden_beans_guide", true);
    }

    static /* synthetic */ j0 h1(w r0) {
        return r0.c;
    }

    private void h2() {
        ProfileCardButton r0 = this.E;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.w == true) goto L13;
        boolean r1 = true;
        this.w = true;
        if (this.t.b == com.yy.appbase.account.b.n()) goto L10;
        r1 = false;
    L10:
        r0.U(r1);
        return;
    }

    static /* synthetic */ void i1(w r0, String r1, String r2, int r3) {
        r0.i2(r1, r2, r3);
    }

    private void i2(String r3, String r4, int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        this.c.j0(r3, r4);
        com.yy.hiyo.channel.module.anchorlevel.hiido.a.a.b(r5, 1, this.t.b);
    }

    static /* synthetic */ void j1(w r0) {
        r0.h2();
    }

    static /* synthetic */ Runnable k1(w r0) {
        return r0.f939J;
    }

    static /* synthetic */ j0 l1(w r0) {
        return r0.c;
    }

    private void l2(boolean r7, long r8, Boolean r10, Long r11) {
        j0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.s0(r7, r8, r10, r11);
        return;
    }

    static /* synthetic */ ProfileCardBrowserView m1(w r0) {
        return r0.D;
    }

    private void m2(int r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card pay level value: %d", new Object[]{Integer.valueOf(r5)});
        ProfileCardBrowserView r1 = this.C;
        if (r1 != null) goto L6;
        return;
    L6:
        if (r5 < 28) goto L10;
        r1.setTextColor(com.yy.base.utils.i.e("#A95B1B"));
        this.C.setBackground(x0.e(R.drawable.bg_profile_card_wealth_28));
        ProfileCardBrowserView r0 = this.C;
        int r2 = R.drawable.icon_profile_card_wealth_level_28;
    L8:
        r0.setLeftIcon(r2);
        this.C.v3(r5);
        return;
    L10:
        if (r5 < 14) goto L13;
        r1.setTextColor(com.yy.base.utils.i.e("#A91B1B"));
        this.C.setBackground(x0.e(R.drawable.bg_profile_card_wealth_14));
        r0 = this.C;
        r2 = R.drawable.icon_profile_card_wealth_level_14;
        goto L8
    L13:
        if (r5 < 5) goto L15;
        r1.setTextColor(com.yy.base.utils.i.e("#1B76A9"));
        this.C.setBackground(x0.e(R.drawable.bg_profile_card_wealth_5));
        r0 = this.C;
        r2 = R.drawable.icon_profile_card_wealth_level_5;
        goto L8
    L15:
        if (r5 < 1) goto L17;
        r1.setTextColor(com.yy.base.utils.i.e("#B32C07"));
        this.C.setBackground(x0.e(R.drawable.bg_profile_card_wealth_1));
        r0 = this.C;
        r2 = R.drawable.icon_profile_card_wealth_level_1;
        goto L8
    L17:
        r1.setTextColor(com.yy.base.utils.i.e("#999999"));
        this.C.setBackground(x0.e(R.drawable.bg_profile_card_revenue_0));
        r0 = this.C;
        r2 = R.drawable.icon_profile_card_wealth_level_0;
        goto L8
    }

    static /* synthetic */ void n1(w r0) {
        r0.F1();
    }

    static /* synthetic */ j0 o1(w r0) {
        return r0.c;
    }

    static /* synthetic */ j0 p1(w r0) {
        return r0.c;
    }

    static /* synthetic */ j0 q1(w r0) {
        return r0.c;
    }

    static /* synthetic */ j0 r1(w r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.profile.profilecard.base.q s1(w r0) {
        return r0.g;
    }

    static /* synthetic */ j0 t1(w r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a u1(w r0) {
        return r0.u;
    }

    private List<HorFunctionListView.b> v1(int r6) {
        ArrayList r0 = new ArrayList(4);
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 1) == false) goto L6;
        r0.add(K(R.drawable.icon_profile_card_lock, R.string.btn_profile_card_bottom_leave_lock, new p(this)));
    L6:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 2) == false) goto L9;
        r0.add(K(R.drawable.icon_profile_card_sit, R.string.btn_profile_card_bottom_sit, new q(this)));
    L9:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 4) == false) goto L14;
        if ("hago.amongus".equals(this.t.q) == true) goto L14;
        r0.add(K(R.drawable.icon_profile_card_leave_seat, R.string.btn_profile_card_bottom_leave_seat, new r(this)));
    L14:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 8) == false) goto L17;
        r0.add(K(R.drawable.icon_profile_card_tick_out, R.string.btn_profile_card_bottom_tick_out, new s(this)));
    L17:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 16) == false) goto L20;
        r0.add(K(R.drawable.icon_profile_card_tick_out, R.string.title_channel_remove_manager, new t(this)));
    L20:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, TJ.FLAG_FORCESSE3) == false) goto L23;
        r0.add(J());
    L23:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 32) == false) goto L26;
        r0.add(L());
    L26:
        if (com.yy.hiyo.channel.component.profile.profilecard.voiceroom.b.a(r6, 64) == false) goto L28;
        r0.add(I());
    L28:
        return r0;
    }

    private boolean w1() {
        com.yy.hiyo.channel.base.service.j r0 = this.G;
        if (r0 != null) goto L5;
    L11:
        return false;
    L5:
        if (r0.t3() == null) goto L11;
        boolean r1 = this.G.t3().J();
        boolean r2 = this.G.t3().O(this.t.b);
        if (r1 == true) goto L10;
        return false;
    L10:
        return !r2;
    }

    private boolean x1() {
        if (this.t.b != com.yy.appbase.account.b.n()) goto L12;
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a r0 = this.u;
        if (r0 == null) goto L12;
        if (r0.O5().booleanValue() == false) goto L12;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_CARD_GIFT_ENTRY_SWITCH);
        if ((r1 instanceof f9) == false) goto L12;
        return !((f9) r1).a(com.yy.appbase.account.b.v());
    L12:
        return true;
    }

    private void y1() {
        com.yy.hiyo.channel.base.service.j r1 = this.G;
        if (com.yy.base.utils.r.o(new Object[]{r1, r1.R2(), this.G.x(), this.G.x().U5(null)}) == false) goto L14;
        ChannelPluginData r0 = this.G.R2().yf();
        ChannelInfo r2 = this.G.x().U5(null).baseInfo;
        if (com.yy.base.utils.r.o(new Object[]{r0, r2}) == true) goto L7;
        return;
    L7:
        if (com.yy.hiyo.channel.module.endpage.utils.a.a.c(r0) == true) goto L9;
        return;
    L9:
        if ("radio".equals(r0.getId()) == false) goto L17;
        long r3 = this.t.b;
        if (r3 != r2.ownerUid) goto L18;
        com.yy.hiyo.channel.module.anchorlevel.a.a.a(r3, new h(this));
        return;
    L18:
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void C0(int r3) {
        com.yy.appbase.service.t.a r0 = ((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).W3(r3);
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.G(r0.a) == true) goto L7;
        return;
    L7:
        if (r0.b == true) goto L12;
        super.C0(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void F0(UserInfoKS r4) {
        super.F0(r4);
        j0 r0 = this.c;
        if (r0 == null) goto L10;
        r0.A0(r4, ProfileCardStyle.NONE);
        j0 r5 = this.c;
        com.yy.hiyo.channel.component.profile.profilecard.base.v r1 = this.b;
        if (r1.m == false) goto L7;
        int r2 = r1.o;
    L8:
        com.yy.hiyo.channel.component.profile.profilecard.base.v r3 = this.b;
        r5.x0(r2, r3.i, r3.m);
        return;
    L7:
        r2 = r1.h.getRole();
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void M(RelationInfo r6) {
        if (r6 != null) goto L4;
    L10:
        super.M(r6);
        return;
    L4:
        if (r6.isFollow() == false) goto L10;
        Bundle r0 = new Bundle();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r0.putLong("target_uid", r6.getUid());
        r1.setData(r0);
        com.yy.framework.core.v.r().n(r1);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ola_chat_enter_click").p("clicked_uid", r6.getUid() + "").p("user_uid", com.yy.appbase.account.b.n() + ""));
        com.yy.framework.core.ui.dialog.frame.h r7 = this.h;
        if (r7 == null) goto L8;
        r7.a();
    L8:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.X1(this.b.c, S().R2().yf().getPluginId());
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void O() {
        super.O();
        R();
        if (this.b.b == com.yy.appbase.account.b.n()) goto L5;
        Q();
    L5:
        A1();
        H1();
        y1();
        D1();
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r0 = this.t;
        if (r0.y == false) goto L8;
        C1(r0.b);
    L8:
        z1();
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r1 = this.t;
        r0(r1.c, r1.b, this.G);
        K1(this.t.b);
        if (h() == true) goto L11;
        F1();
    L11:
        B1();
        N();
        I1();
        P();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected com.yy.hiyo.channel.base.service.j S() {
        return this.G;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l, com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public void a() {
        super.a();
        d2();
        com.yy.base.taskexecutor.u.Y(this.K);
        com.yy.weight.bubble.g r0 = this.F;
        if (r0 == null) goto L6;
        r0.dismiss();
        this.F = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean b() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L5;
        boolean r1 = ((q2) r0).a().R;
    L6:
        if (r1 == false) goto L8;
        E1();
    L8:
        return r1;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l, com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public void c() {
        super.c();
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l, com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean d() {
        boolean r0 = com.yy.appbase.abtest.newab.a.d.equals(com.yy.appbase.abtest.newab.d.F.getTest());
        if (com.yy.appbase.account.b.n() != this.t.b) goto L5;
        boolean r1 = true;
    L6:
        int r2 = d1.l("AVATAR_SHAKE_TIMES", 0);
        com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "avatarNeedShake abSwitch = " + r0 + ",counter = " + r2 + ",self = " + r1, new Object[0]);
        if (r0 == true) goto L9;
    L12:
        return false;
    L9:
        if (r2 >= 2) goto L12;
        if (r1 == true) goto L12;
        return true;
    L5:
        r1 = false;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> e() {
        final ArrayList r0 = new ArrayList(2);
        if (this.t.b == com.yy.appbase.account.b.n()) goto L12;
        FollowView r1 = new FollowView(this.a);
        this.m = r1;
        r1.setMFollowBackString(this.a.getString(R.string.follow_back));
        if (this.m.getMIsNewUi() == true) goto L7;
        this.m.setFollowEachBg(this.a.getResources().getDrawable(R.drawable.select_ffc102_bg));
        this.m.setFollowBg(this.a.getResources().getDrawable(R.drawable.select_ffc102_bg));
        com.yy.weight.press.a.a(this.m);
    L8:
        this.m.setTextSize(16.0f);
        this.m.Cc();
        this.m.setFollowStatusListener(new k(this, r0));
        this.m.setClickInterceptor(new i(this));
        if (this.m.getMIsNewUi() == false) goto L11;
        this.m.setWidthMathParent(true);
    L11:
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, w0.d(40.0f));
        r0.add(HorFunctionListView.b.b(this.a).c(this.m, r2).a());
        goto L12
    L7:
        this.m.setFollowBg(this.a.getResources().getDrawable(R.drawable.bg_follow_base));
        this.m.setFollowEachBg(this.a.getResources().getDrawable(R.drawable.bg_follow_no_base));
    L12:
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r3 = this.t;
        if (r3.r == true) goto L17;
        if (r3.s == true) goto L17;
    L21:
        return r0;
    L17:
        if (x1() == false) goto L21;
        ProfileCardButton r4 = new ProfileCardButton(this.a);
        this.E = r4;
        r4.setOnClickListener(new l(this));
        this.E.V(R.drawable.shape_profile_card_gift_bg_new);
        this.E.W(R.drawable.icon_profile_card_send_gift);
        this.E.X(R.color.white, R.string.btn_profile_card_send_gift);
        this.E.setTextSize(16);
        this.E.T();
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, w0.d(40.0f));
        r0.add(HorFunctionListView.b.b(this.a).c(this.E, r5).a());
        if (this.t.b == com.yy.appbase.account.b.n()) goto L21;
        com.yy.base.taskexecutor.u.X(this.f939J, 5000);
        goto L21
    }

    public void e2(com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a r1) {
        w0(r1);
        this.u = r1;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> f() {
        int r4 = 4;
        int r5 = 0;
        if (this.t.b != com.yy.appbase.account.b.n()) goto L17;
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r0 = this.t;
        if (r0.r == false) goto L99;
        if (r0.w == true) goto L11;
        r4 = 0;
    L11:
        if (r0.v == false) goto L13;
        r5 = r4 | TJ.FLAG_FORCESSE3;
    L15:
        if (r0.x == false) goto L99;
        r5 = (r5 | 32) | 64;
        goto L99
    L13:
        r5 = r4;
    L99:
        if ("radio".equals(this.G.R2().yf().getId()) == false) goto L108;
        if (this.t.j.getRole() == 15) goto L105;
        if (this.G.t3().N() == true) goto L105;
    L106:
        r5 = (r5 & (-3)) & (-5);
    L105:
        if (this.t.b != com.yy.appbase.account.b.n()) goto L106;
    L108:
        return v1(r5);
    L17:
        com.yy.hiyo.channel.base.service.j r1 = this.G;
        if (r1 != null) goto L20;
    L26:
        boolean r2 = false;
    L27:
        boolean r3 = false;
    L28:
        boolean r6 = w1();
        if (this.t.j.getRole() > this.t.h.getRole()) goto L34;
        if (r6 == true) goto L34;
        if (r2 == false) goto L99;
        if (this.t.h.getRole() >= 10) goto L99;
    L34:
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.e r7 = this.t;
        if (r7.r == false) goto L77;
        RoleSession r8 = r7.j;
        RolePermission r9 = RolePermission.MANAGE_SEAT;
        if (r8.hasPermission(r9) == true) goto L41;
        if (this.G.t3().J() == true) goto L41;
    L54:
        if (this.t.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == true) goto L58;
        if (this.G.t3().J() == true) goto L58;
    L64:
        if (this.t.j.hasPermission(RolePermission.SET_ROLE) == false) goto L67;
        r5 = r5 | 16;
    L67:
        if (this.t.j.hasPermission(r9) == true) goto L71;
        if (this.G.t3().J() == true) goto L71;
    L74:
        if (this.t.x == false) goto L99;
        r5 = r5 | 32;
    L71:
        if (this.t.v == false) goto L74;
        r5 = r5 | TJ.FLAG_FORCESSE3;
    L58:
        if (this.t.h.getRole() != 1) goto L64;
        if (this.t.j.getRole() > this.t.h.getRole()) goto L62;
        if (r6 == false) goto L67;
    L62:
        r5 = r5 | 8;
    L41:
        if (this.t.w == false) goto L54;
        if ("multivideo".equals(this.G.R2().yf().getId()) == true) goto L52;
        if (r3 == true) goto L52;
        if (this.t.u == true) goto L48;
    L51:
        r5 = 1;
        goto L52
    L48:
        if (this.G.R2().yf().getMode() == 16) goto L51;
        if (this.G.R2().yf().getMode() == 17) goto L51;
    L52:
        r5 = r5 | 4;
        goto L54
    L77:
        if (r7.g == false) goto L99;
        if (r7.j.hasPermission(RolePermission.MANAGE_SEAT) == true) goto L83;
        if (this.G.t3().J() == true) goto L83;
    L86:
        if (this.t.j.hasPermission(RolePermission.KICK_OUT_CHANNEL) == true) goto L90;
        if (this.G.t3().J() == true) goto L90;
    L96:
        if (this.t.j.hasPermission(RolePermission.SET_ROLE) == false) goto L99;
        r5 = r5 | 16;
    L90:
        if (this.t.h.getRole() != 1) goto L96;
        if (this.t.j.getRole() > this.t.h.getRole()) goto L94;
        if (r6 == false) goto L99;
    L94:
        r5 = r5 | 8;
    L83:
        if (this.t.w == false) goto L86;
        r5 = 2;
        goto L86
    L20:
        if (r1.t3() == null) goto L26;
        r2 = this.G.t3().N();
        if (this.G.R2().yf().mode != 13) goto L27;
        if (this.G.T2().Eb(this.t.b) != 10) goto L27;
        r3 = true;
        goto L28
    }

    public void f2(boolean r2) {
        j0 r0 = this.c;
        if (r0 == null) goto L6;
        r0.c0(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public List<HorFunctionListView.b> g() {
        h5 r0 = (h5) UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        int r4 = 3;
    L12:
        ArrayList r3 = new ArrayList(r4);
        if (r1 == false) goto L15;
        ProfileCardBrowserView r2 = new ProfileCardBrowserView(this.a);
        this.C = r2;
        r2.setBg(x0.e(R.drawable.bg_profile_card_wealth_1));
        this.C.setTextColor(com.yy.base.utils.i.e("#B32C07"));
        this.C.setLevelPattern(true);
        this.C.v3(0);
        this.C.t3(R.string.tips_vip_msg);
        this.C.setLeftIcon(R.drawable.icon_profile_card_wealth_level_0);
        HorFunctionListView.b r5 = HorFunctionListView.b.b(this.a).b(this.C, -1, -2).a();
        r5.d().setOnClickListener(new u(this));
        r3.add(r5);
    L15:
        ProfileCardBrowserView r6 = new ProfileCardBrowserView(this.a);
        this.A = r6;
        r6.setBg(x0.e(R.drawable.bg_profile_card_contribution));
        this.A.setTextColor(com.yy.base.utils.i.e("#007E76"));
        this.A.s3(0);
        this.A.t3(R.string.btn_profile_contribution_value);
        this.A.setLeftIcon(R.drawable.ic_contribution_value);
        HorFunctionListView.b r7 = HorFunctionListView.b.b(this.a).b(this.A, -1, -2).a();
        r7.d().setOnClickListener(new v(this));
        r3.add(r7);
        ProfileCardBrowserView r8 = new ProfileCardBrowserView(this.a);
        this.z = r8;
        r8.setBg(x0.e(R.drawable.bg_profile_card_charisma));
        this.z.setTextColor(com.yy.base.utils.i.e("#DB6600"));
        this.z.s3(0);
        this.z.t3(R.string.btn_profile_charm_value);
        this.z.setLeftIcon(R.drawable.ic_charm_value);
        HorFunctionListView.b r9 = HorFunctionListView.b.b(this.a).b(this.z, -1, -2).a();
        r9.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.g(this));
        r3.add(r9);
        if (this.t.b == com.yy.appbase.account.b.n()) goto L20;
        ProfileCardBrowserView r10 = new ProfileCardBrowserView(this.a);
        this.y = r10;
        r10.t3(R.string.btn_profile_card_bottom_fans);
        HorFunctionListView.b r11 = HorFunctionListView.b.b(this.a).b(this.y, -1, -2).a();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L20;
        r11.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.h(this));
    L20:
        com.yy.base.featurelog.d.b("FTVoiceRoomChat", "The profile golden bean ABTest result is A: %b", new Object[]{Boolean.TRUE});
        if (this.t.b != com.yy.appbase.account.b.n()) goto L24;
        ProfileCardBrowserView r12 = new ProfileCardBrowserView(this.a);
        this.B = r12;
        r12.s3(0);
        this.B.t3(R.string.title_wallet_bean);
        this.B.setLeftIcon(R.drawable.icon_golden_bean);
        HorFunctionListView.b.b(this.a).b(this.B, -1, -2).a().d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.i(this));
    L24:
        if (this.t.y == false) goto L26;
        ProfileCardBrowserView r13 = new ProfileCardBrowserView(this.a);
        this.D = r13;
        r13.setBg(x0.e(R.drawable.bg_profile_card_fans_club));
        this.D.setTextColor(com.yy.base.utils.i.e("#6949C9"));
        this.D.s3(0);
        this.D.u3("");
        this.D.setLeftIcon(R.drawable.icon_fans_club_default);
        HorFunctionListView.b r14 = HorFunctionListView.b.b(this.a).b(this.D, -1, -2).a();
        r14.d().setOnClickListener(new com.yy.hiyo.channel.component.profile.profilecard.voiceroom.j(this));
        r3.add(r14);
    L26:
        return r3;
    L11:
        r4 = 2;
        goto L12
    L5:
        if (r0.a().v().b() == false) goto L7;
        r1 = true;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean h() {
        if (this.t.b == com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.p0
    public boolean j() {
        G1();
        return true;
    }

    public void j2(long r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card charm value: %s", new Object[]{Long.valueOf(r4)});
        ProfileCardBrowserView r0 = this.z;
        if (r4 > 0) goto L5;
        r0.setLeftIcon(R.drawable.ic_charm_value_0);
        this.z.setBackgroundResource(R.drawable.bg_profile_card_revenue_0);
        ProfileCardBrowserView r1 = this.z;
        String r2 = "#999999";
    L6:
        r1.setTextColor(com.yy.base.utils.i.e(r2));
        ProfileCardBrowserView r3 = this.z;
        if (r3 == null) goto L10;
        r3.s3(r4);
        return;
    L10:
        return;
    L5:
        r0.setLeftIcon(R.drawable.ic_charm_value);
        this.z.setBackgroundResource(R.drawable.bg_profile_card_charisma);
        r1 = this.z;
        r2 = "#DB6600";
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void k0() {
        super.k0();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L5;
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
    L5:
        FollowView r0 = this.m;
        if (r0 == null) goto L8;
        r0.jc(this.t.b);
    L8:
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class);
        r1.lC(this.t.b, null, null);
        RelationNumInfo r2 = r1.Eq(this.t.b);
        this.I.d(r2);
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a r3 = this.u;
        if (r3 == null) goto L12;
        r3.H0(this);
        return;
    }

    public void k2(long r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card contribution: %s", new Object[]{Long.valueOf(r4)});
        ProfileCardBrowserView r0 = this.A;
        if (r4 > 0) goto L5;
        r0.setLeftIcon(R.drawable.ic_contribution_value_0);
        this.A.setBackgroundResource(R.drawable.bg_profile_card_revenue_0);
        ProfileCardBrowserView r1 = this.A;
        String r2 = "#999999";
    L6:
        r1.setTextColor(com.yy.base.utils.i.e(r2));
        ProfileCardBrowserView r3 = this.A;
        if (r3 == null) goto L10;
        r3.s3(r4);
        return;
    L10:
        return;
    L5:
        r0.setLeftIcon(R.drawable.ic_contribution_value);
        this.A.setBackgroundResource(R.drawable.bg_profile_card_contribution);
        r1 = this.A;
        r2 = "#007e76";
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.profile.profilecard.base.l
    protected void l0() {
        super.l0();
        if (this.t.b != com.yy.appbase.account.b.n()) goto L5;
        com.yy.base.event.kvo.a.h(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
    L5:
        FollowView r0 = this.m;
        if (r0 == null) goto L8;
        r0.uc();
    L8:
        com.yy.hiyo.channel.component.profile.profilecard.voiceroom.a r1 = this.u;
        if (r1 == null) goto L11;
        r1.Z0(this);
    L11:
        this.I.a();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.f
    public void m(com.yy.hiyo.wallet.base.revenue.gift.bean.d r4) {
        com.yy.base.logger.m.l("VoiceRoomProfileCardManager", "onGiftBroadcast", new Object[0]);
        if (r4.y() == true) goto L5;
        return;
    L5:
        if (h() == true) goto L9;
        J1().b(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.f
    public /* synthetic */ void n() {
        com.yy.hiyo.channel.cbase.tools.e.b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.tools.f
    public /* synthetic */ void o() {
        com.yy.hiyo.channel.cbase.tools.e.a(this);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r6) {
        if (this.t.b == com.yy.appbase.account.b.n()) goto L5;
        return;
    L5:
        C0((int) ((HeadFrameType) r6.t()).headFrameType);
    }

    @KvoMethodAnnotation(name = "fansNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFansNumber(com.yy.base.event.kvo.b r5) {
        long r0 = ((RelationNumInfo) r5.t()).getFansNum();
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card fans number: %s", new Object[]{Long.valueOf(r0)});
        ProfileCardBrowserView r6 = this.y;
        if (r6 == null) goto L5;
        r6.s3(r0);
    L5:
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r7 = this.p;
        if (r7 == null) goto L8;
        r7.r(r0);
    L8:
        j0 r8 = this.c;
        if (r8 == null) goto L12;
        r8.w0(r0);
        return;
    }

    @KvoMethodAnnotation(name = "followNum", sourceClass = RelationNumInfo.class, thread = 1)
    public void updateFollowNumber(com.yy.base.event.kvo.b r5) {
        long r0 = ((RelationNumInfo) r5.t()).getFollowNum();
        if (r0 >= 0) goto L5;
        r0 = 0;
    L5:
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "profile card follow number: %s", new Object[]{Long.valueOf(r0)});
        ProfileCardBrowserView r6 = this.x;
        if (r6 == null) goto L8;
        r6.s3(r0);
    L8:
        com.yy.hiyo.channel.component.profile.profilecard.widget.b r7 = this.o;
        if (r7 == null) goto L12;
        r7.r(r0);
        return;
    }

    public void z1() {
        this.g.xd(this.t.b, new c(this));
    }
}
