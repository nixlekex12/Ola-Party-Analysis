package com.yy.hiyo.wallet.prop.handler;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.config.zc;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.usercard.VipBrand;

/* JADX INFO: loaded from: classes9.dex */
public abstract class g implements com.yy.hiyo.wallet.base.revenue.prop.e, com.yy.hiyo.wallet.prop.common.combo.d {
    protected final int a;

    @NonNull
    protected final GiftHandlerParam b;

    @NonNull
    protected final i c;
    protected HandlerState d;
    private l e;
    protected com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a f;
    private Runnable g;
    private Runnable h;
    protected com.yy.hiyo.wallet.prop.common.combo.a i;
    private long j;
    private final com.yy.base.event.kvo.helper.a k;

    class a implements com.yy.hiyo.wallet.prop.common.pannel.giftpackage.b {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.common.pannel.giftpackage.b
        @Nullable
        public List<GiftItemInfo> p() {
            return this.a.p();
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ GiftItemInfo a;
        final /* synthetic */ int b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e g;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.e h;
        final /* synthetic */ long i;
        final /* synthetic */ g j;

        b(g r1, GiftItemInfo r2, int r3, List r4, int r5, int r6, int r7, com.yy.hiyo.wallet.base.revenue.gift.event.e r8, com.yy.hiyo.wallet.base.revenue.prop.bean.e r9, long r10) {
            this.j = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.prop.bean.d r10) {
            m.l("FTGiftHandler", "sendGift onSucceed result: %s", new Object[]{r10});
            if (r10 == null) goto L5;
            com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("Complete_Send_Gifts").d("af_revenue", Float.valueOf((((long) r10.c) * com.yy.hiyo.wallet.base.revenue.gift.c.o(this.a)) / 100.0f)));
        L5:
            g r0 = this.j;
            if (r0.d == HandlerState.start) goto L8;
            return;
        L8:
            com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a r1 = r0.f;
            if (r1 == null) goto L12;
            r1.m(this.a, this.b);
        L12:
            if (this.a.getCount() <= 0) goto L14;
            g.O(this.j);
        L14:
            this.j.o0(this.a, this.b, this.c, this.d, this.e, this.f);
            com.yy.hiyo.wallet.base.revenue.gift.event.e r2 = this.g;
            if (r2 == null) goto L17;
            r2.b(r10);
        L17:
            ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
            g.P(this.j, this.h, this.b, 0, this.f);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r17, String r18) {
            m.d("FTGiftHandler", "sendGift onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r17), r18});
            if (g.Q(this.j) != this.i) goto L8;
            if (r17 == 20495) goto L8;
            this.j.V();
        L8:
            if (r17 != 20928) goto L10;
            boolean r14 = true;
        L12:
            if (this.j.d == HandlerState.start) goto L14;
        L33:
            if (r14 == false) goto L39;
            Context r1 = com.yy.base.g.b;
            if (TextUtils.isEmpty(r18) == true) goto L37;
            String r2 = r18;
        L38:
            ToastUtils.q(r1, r2, 0);
            goto L39
        L37:
            r2 = x0.k(R.string.tips_service_default_error);
        L39:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r3 = this.g;
            if (r3 == null) goto L42;
            r3.onFailed(r17, r18);
        L42:
            g.P(this.j, this.h, this.b, r17, this.f);
            if (r17 != 20997) goto L46;
            com.yy.hiyo.wallet.prop.gift.statis.a.R(this.j.a(), this.e, this.a.getPropsId());
            return;
        L46:
            return;
        L14:
            if (this.a.getType() != 36) goto L18;
            if (r17 == 20997) goto L33;
        L18:
            if (r17 != 20988) goto L23;
            if (this.a.getPayLevel() == 0) goto L23;
            this.j.X().e(this.a.getPayLevel());
        L23:
            if (this.c.size() != 1) goto L25;
            String r4 = g.R(this.j, (com.yy.hiyo.wallet.base.revenue.gift.param.b) this.c.get(0));
        L26:
            String r8 = r4;
            if (r14 == true) goto L33;
            l r5 = this.j.X();
            String r6 = this.j.a();
            int r7 = this.e;
            String r9 = this.j.b.getGameId();
            int r10 = this.j.b.getBehavior().l();
            int r11 = this.a.getPropsId();
            if (this.f != 2) goto L31;
            boolean r12 = true;
        L32:
            r5.f(r6, r7, r17, r18, r9, r10, r8, r11, r12);
            goto L33
        L31:
            r12 = false;
            goto L32
        L25:
            r4 = "";
            goto L26
        L10:
            r14 = false;
            goto L12
        }
    }

    class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        public void a(com.yy.hiyo.wallet.base.revenue.gift.bean.k r2) {
            this.a.m0(r2);
            this.a.v(null);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.gift.bean.k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            this.a.l0(r2, r3);
        }
    }

    class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ g b;

        d(g r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(List<GiftItemInfo> r2) {
            com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a r0 = this.b.f;
            if (r0 == null) goto L5;
            r0.h(r2);
        L5:
            com.yy.hiyo.wallet.base.revenue.gift.event.e r1 = this.a;
            if (r1 == null) goto L9;
            r1.b(r2);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            com.yy.hiyo.wallet.base.revenue.gift.event.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailed(r2, r3);
            return;
        }
    }

    public g(@NonNull GiftHandlerParam r3, @NonNull i r4, int r5) {
        this.d = HandlerState.none;
        this.f = new com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a(new a(this));
        this.h = null;
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.b = r3;
        this.c = r4;
        this.a = r5;
        k0();
    }

    public static /* synthetic */ void J(g r0, com.yy.hiyo.wallet.base.revenue.prop.bean.e r1, boolean r2) {
        r0.g0(r1, r2);
    }

    public static /* synthetic */ void K(g r0) {
        r0.h0();
    }

    public static /* synthetic */ void L(g r0) {
        r0.f0();
    }

    public static /* synthetic */ void M(g r0) {
        r0.i0();
    }

    public static /* synthetic */ void N(g r0) {
        r0.e0();
    }

    static /* synthetic */ void O(g r0) {
        r0.r0();
    }

    static /* synthetic */ void P(g r0, com.yy.hiyo.wallet.base.revenue.prop.bean.e r1, int r2, int r3, int r4) {
        r0.t0(r1, r2, r3, r4);
    }

    static /* synthetic */ long Q(g r2) {
        return r2.j;
    }

    static /* synthetic */ String R(g r0, com.yy.hiyo.wallet.base.revenue.gift.param.b r1) {
        return r0.W(r1);
    }

    private void S(Pair<List<Long>, List<Long>> r4, UserInfoKS r5, com.yy.hiyo.wallet.prop.data.bean.c r6) {
        if (this.b.getBehavior().p() == null) goto L12;
        if (r4 != null) goto L6;
        return;
    L6:
        if (((List) r4.first).contains(Long.valueOf(r5.uid)) == false) goto L10;
        int r7 = 1;
    L8:
        r6.e(r7);
        return;
    L10:
        if (((List) r4.second).contains(Long.valueOf(r5.uid)) == false) goto L15;
        r7 = 2;
        goto L8
    L15:
        return;
    }

    private String W(com.yy.hiyo.wallet.base.revenue.gift.param.b r6) {
        if (r6 != null) goto L4;
    L8:
        return "";
    L4:
        if (r6.c() == null) goto L8;
        if (r6.c().uid == com.yy.appbase.account.b.n()) goto L8;
        return r6.c().avatar;
    }

    @NonNull
    private List<com.yy.hiyo.wallet.prop.data.bean.c> Z(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r8) {
        ArrayList r0 = new ArrayList();
        if (r8 == null) goto L10;
        Pair<List<Long>, List<Long>> r1 = this.b.getBehavior().p();
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L10;
        UserInfoKS r2 = r9.next().c();
        if (r2 == null) goto L6;
        com.yy.hiyo.wallet.prop.data.bean.c r3 = new com.yy.hiyo.wallet.prop.data.bean.c(r2.uid, r2.nick);
        S(r1, r2, r3);
        r0.add(r3);
    L10:
        return r0;
    }

    private boolean c0(@NonNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r24, long r25, int r27) {
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r4 = r24.l();
        GiftItemInfo r2 = r24.e();
        int r15 = r24.d();
        int r5 = r24.h();
        String r1 = r24.f();
        com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r8 = r24.b();
        List<com.yy.hiyo.wallet.prop.data.bean.c> r3 = Z(r4);
        if (r3.isEmpty() == false) goto L5;
    L64:
        m.d("FTGiftHandler", "sendGift %s", new Object[]{"illegal argument"});
        if (com.yy.base.g.f == true) goto L70;
        if (r8 == null) goto L68;
        r8.onFailed(10001, "illegal argument");
    L68:
        return false;
    L70:
        throw new IllegalArgumentException("illegal argument");
    L5:
        if (r24.e() == null) goto L64;
        if (com.yy.hiyo.login.base.utils.a.a(8) == false) goto L11;
        return false;
    L11:
        if (r4.size() != 1) goto L13;
        String r6 = W(r4.get(0));
    L15:
        if (com.yy.hiyo.wallet.base.revenue.gift.c.d(r2) == true) goto L24;
        m.l("FTGiftHandler", "sendGift gift can not buy, id: %d, name: %s", new Object[]{Integer.valueOf(r2.getPropsId()), r2.getName()});
        l r13 = X();
        String r14 = a();
        String r18 = this.b.getGameId();
        int r19 = this.b.getBehavior().l();
        int r21 = r2.getPropsId();
        if (r27 != 2) goto L19;
        boolean r22 = true;
    L20:
        r13.f(r14, r15, 20994, "client judge can not buy", r18, r19, r6, r21, r22);
        if (r8 == null) goto L23;
        r8.onFailed(10008, String.format("gift can not be bought, id: %d, name: %s", new Object[]{Integer.valueOf(r2.getPropsId()), r2.getName()}));
    L23:
        return false;
    L19:
        r22 = false;
        goto L20
    L24:
        if (r5 > 0) goto L26;
        int r16 = 1;
    L27:
        c0 r17 = ServiceManagerProxy.d();
        if (r17 != null) goto L30;
    L60:
        m.d("FTGiftHandler", "service is null maybe not init finish", new Object[0]);
        if (r8 == null) goto L63;
        r8.onFailed(10009, "service is null maybe not init finish");
    L63:
        return false;
    L30:
        if (r17.U(g0.class) == null) goto L60;
        UserInfoKS r0 = ((g0) r17.U(g0.class)).u3(com.yy.appbase.account.b.n());
        if (r0 != null) goto L38;
        m.d("FTGiftHandler", "myself user info is null", new Object[0]);
        if (r8 == null) goto L37;
        r8.onFailed(10010, "myself user info is null");
    L37:
        return false;
    L38:
        int r7 = r2.getGiftLevel();
        com.yy.hiyo.wallet.base.bean.b r9 = this.b.getBehavior().h();
        com.yy.hiyo.wallet.base.bean.d r10 = this.b.getBehavior().a();
        VipBrand r11 = ((com.yy.hiyo.channel.base.service.l) r17.U(com.yy.hiyo.channel.base.service.l.class)).ZC().f();
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r12 = com.yy.hiyo.wallet.base.revenue.prop.bean.c.a().c0(this.b.getRoomId()).d0(this.b.getAnchorUid()).f0(p1.I(r0.avatar)).Z(r6).H(this.b.getBehavior().getGameId()).J(r1).I(r7).o0(this.b.getCvid()).m0(this.b.getTopId()).j0(this.b.getSubId()).Q(this.b.getBehavior().l()).q0(this.b.getBehavior().z()).W(this.b.getBehavior().getPkId()).k0(this.b.getBehavior().u()).p0(this.b.getBehavior().Q()).a0(this.b.getRecommendToken()).X(this.b.getBehavior().K()).R(this.b.getBehavior().m()).P(this.b.getBehavior().r()).e0(this.b.getBehavior().H());
        if (r9 != null) goto L41;
        String r20 = "";
    L42:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r23 = r12.F(r20);
        if (r9 != null) goto L45;
        String r26 = "";
    L46:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r28 = r23.E(r26);
        if (r10 != null) goto L49;
        String r29 = "";
    L50:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r30 = r28.g0(r29);
        if (r10 != null) goto L53;
        String r31 = "";
    L54:
        com.yy.hiyo.wallet.base.revenue.prop.bean.c.b r32 = r30.h0(r31);
        if (r11 == null) goto L57;
        String r33 = r11.auth_data;
    L58:
        this.c.k(com.yy.hiyo.wallet.prop.data.param.d.k().m(this.b.getAnchorUid()).o(this.b.getChannelId()).p(r16).r(true).y(com.yy.appbase.account.b.n()).x(p1.I(r0.nick)).v(r3).u(r2.getPropsId()).w(this.b.getRoomId()).q(r32.r0(r33).l0(this.b.getBehavior().b3()).L(this.b.getBehavior().t()).G(r15).s0(this.b.getBehavior().L()).M(this.b.getBehavior().R()).N(this.b.getBehavior().q()).V(r24.g()).C(r24.c()).O(j0()).b0(q0(r4)).U(r24.m()).B()).n(), new b(this, r2, r16, r4, r5, r15, r27, r8, r24, r25));
        return true;
    L57:
        r33 = null;
        goto L58
    L53:
        r31 = r10.b();
        goto L54
    L49:
        r29 = r10.a();
        goto L50
    L45:
        r26 = r9.b();
        goto L46
    L41:
        r20 = r9.c();
        goto L42
    L26:
        r16 = r5;
        goto L27
    L13:
        r6 = "";
        goto L15
    }

    private boolean d0(@NonNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r3) {
        if (r3.e() != null) goto L5;
    L9:
        return false;
    L5:
        if (r3.e().getType() == 15) goto L9;
        if (r3.e().getType() == 33) goto L9;
        return true;
    }

    private /* synthetic */ void e0() {
        this.b.getLifecycle().b(this);
    }

    private /* synthetic */ void f0() {
        this.b.getLifecycle().c(this);
    }

    private /* synthetic */ void g0(com.yy.hiyo.wallet.base.revenue.prop.bean.e r1, boolean r2) {
        u0(r1, r2);
    }

    private /* synthetic */ void h0() {
        m.l("FTGiftHandler", "refreshGiftPackage", new Object[0]);
        v(null);
    }

    private /* synthetic */ void i0() {
        this.b.getLifecycle().a(this);
    }

    private int j0() {
        return e().getBehavior().I();
    }

    private void k0() {
        m.l("FTGiftHandler", "new GiftHandler roomId: %s, mState: %s", new Object[]{a(), this.d});
        this.d = HandlerState.create;
        this.k.d(this.b);
        if (this.b.getLifecycle() != null) goto L5;
        return;
    L5:
        if (u.O() == false) goto L7;
        this.b.getLifecycle().c(this);
        return;
    L7:
        u.W(new com.yy.hiyo.wallet.prop.handler.d(this));
    }

    private int q0(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r4) {
        if (this.b.scene == GiftHandlerParam.SCENE_IM) goto L5;
    L9:
        return 0;
    L5:
        if (r4.size() != 1) goto L9;
        return com.yy.appbase.extensions.f.d(r4.get(0).c()) ? 1 : 0;
    }

    private void r0() {
        if (this.g != null) goto L5;
        this.g = new e(this);
    L5:
        u.Z(this.g);
        u.X(this.g, 5000);
    }

    private void t0(com.yy.hiyo.wallet.base.revenue.prop.bean.e r16, int r17, int r18, int r19) {
        com.yy.hiyo.wallet.prop.gift.statis.a.z0(a(), r16.d(), r16.l(), r16.e(), r17, r18, r19);
        com.yy.hiyo.wallet.base.revenue.gift.event.d r0 = e().getBehavior();
        com.yy.hiyo.wallet.prop.gift.statis.a.B0(a(), r0.l(), r0.getGameId(), this.a, r16.e().getPropsId(), r19, r18, r16.d(), r0.R(), r16.k(), r16.i(), r16.j(), r16.a());
    }

    private void u0(@NonNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r12, boolean r13) {
        if (this.i.e(r12, r13) == false) goto L6;
        com.yy.hiyo.wallet.prop.gift.statis.a.S(r12.d(), a());
        com.yy.hiyo.wallet.base.revenue.gift.event.d r14 = e().getBehavior();
        com.yy.hiyo.wallet.prop.gift.statis.a.T(a(), r14.l(), r14.getGameId(), this.a, r12.e().getPropsId(), r12.d(), r14.R(), r12.k(), r12.i(), r12.j(), r12.a());
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public /* synthetic */ void A(boolean r1, GiftItemInfo r2, com.yy.appbase.push.pushhiido.a r3) {
        com.yy.hiyo.wallet.base.revenue.prop.d.a(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public int D() {
        com.yy.hiyo.wallet.base.h r0 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.Mb(zc.c.a());
    }

    @Override // com.yy.hiyo.wallet.prop.common.combo.d
    public void F(@NonNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r11) {
        if (b0(r11, 2) == false) goto L5;
        com.yy.hiyo.wallet.prop.gift.statis.a.v0(a(), r11.d(), r11.l(), r11.e(), r11.h(), 2, r11.k(), r11.i(), r11.j());
        return;
    L5:
        V();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public com.yy.hiyo.wallet.base.revenue.gift.e I() {
        return this.f;
    }

    protected boolean T() {
        HandlerState r0 = this.d;
        boolean r2 = true;
        if (r0 == HandlerState.start) goto L7;
        r2 = false;
        m.d("FTGiftHandler", "checkResumeState illegal state mState: %s", new Object[]{r0});
        if (com.yy.base.g.f == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, "调试: 礼物状态不对", 0);
    L7:
        return r2;
    }

    protected void U() {
        this.j = 0;
        com.yy.hiyo.wallet.prop.common.combo.a r0 = this.i;
        if (r0 == null) goto L6;
        r0.b();
        this.i = null;
        return;
    }

    protected void V() {
        com.yy.hiyo.wallet.prop.common.combo.a r0 = this.i;
        if (r0 == null) goto L5;
        r0.c();
    L5:
        Runnable r1 = this.h;
        if (r1 == null) goto L9;
        u.Z(r1);
        this.h = null;
        return;
    }

    protected l X() {
        if (this.e != null) goto L6;
        this.e = new l(this.a);
    L6:
        return this.e;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public boolean X0() {
        if (this.d != HandlerState.finish) goto L5;
        return true;
    L5:
        return false;
    }

    protected abstract com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> Y();

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public String a() {
        return this.b.getRoomId();
    }

    protected abstract void a0(@NonNull ViewGroup r1);

    protected boolean b0(@NonNull com.yy.hiyo.wallet.base.revenue.prop.bean.e r3, int r4) {
        long r0 = System.currentTimeMillis();
        this.j = r0;
        return c0(r3, r0, r4);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    @NonNull
    public GiftHandlerParam e() {
        return this.b;
    }

    @Override // com.yy.hiyo.wallet.prop.common.combo.d
    public void g() {
        if (this.b.getGiftListener() != null) goto L5;
        return;
    L5:
        if (X0() == true) goto L9;
        this.b.getGiftListener().a(this);
        return;
    }

    protected void l0(int r1, String r2) {
    }

    protected void m0(com.yy.hiyo.wallet.base.revenue.gift.bean.k r1) {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void n() {
        this.c.l(this, new c(this), false);
    }

    protected void n0(@NonNull final com.yy.hiyo.wallet.base.revenue.prop.bean.e r11, final boolean r12) {
        Runnable r0 = this.h;
        if (r0 == null) goto L6;
        u.Z(r0);
        this.h = null;
    L6:
        if (this.i != null) goto L8;
    L24:
        com.yy.hiyo.wallet.prop.gift.statis.a.v0(a(), r11.d(), r11.l(), r11.e(), r11.h(), 1, r11.k(), r11.i(), r11.j());
        return;
    L8:
        if (r11.n() == false) goto L24;
        if (r11.d() != 17) goto L16;
        if (this.h != null) goto L14;
        this.h = new f(this, r11, r12);
    L14:
        u.X(this.h, 2000);
        goto L24
    L16:
        if (r11.d() == 24) goto L24;
        if (r11.d() == 30) goto L24;
        if (r11.d() == 31) goto L24;
        if (d0(r11) == false) goto L24;
        u0(r11, r12);
        goto L24
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void o(ViewGroup r5) {
        m.l("FTGiftHandler", "start roomId: %s, mState: %s", new Object[]{a(), this.d});
        if (r5 == null) goto L12;
        this.d = HandlerState.start;
        if (this.b.getLifecycle() != null) goto L7;
    L10:
        a0(r5);
        p0();
        return;
    L7:
        if (u.O() == false) goto L9;
        this.b.getLifecycle().a(this);
        goto L10
    L9:
        u.W(new com.yy.hiyo.wallet.prop.handler.a(this));
        goto L10
    L12:
        m.d("FTGiftHandler", "GiftHandlerParam with giftLayer container can not be null", new Object[0]);
        throw new IllegalArgumentException("GiftHandlerParam with giftLayer container can not be null");
    }

    protected abstract void o0(GiftItemInfo r1, int r2, List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, int r4, int r5, int r6);

    @KvoMethodAnnotation(name = "mChannelId", sourceClass = GiftHandlerParam.class)
    public void onChannelIdChanged(com.yy.base.event.kvo.b r5) {
        if (r5.i() == false) goto L5;
        return;
    L5:
        m.l("FTGiftHandler", "onChannelIdChanged new: %d, old: %d", new Object[]{r5.o(), r5.p()});
        if (((GiftHandlerParam) r5.t()).getChannelId() <= 0) goto L9;
        this.c.l(this, Y(), true);
        return;
    }

    public List<GiftItemInfo> p() {
        return this.c.b(this.b.getChannelId(), this.a);
    }

    protected abstract void p0();

    @Override // com.yy.hiyo.wallet.prop.common.combo.d
    public void q() {
        if (this.b.getGiftListener() != null) goto L5;
        return;
    L5:
        if (X0() == true) goto L9;
        this.b.getGiftListener().b(this);
        return;
    }

    protected void s0(ViewGroup r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        ViewParent r0 = r3.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r0).removeView(r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void t() {
        m.l("FTGiftHandler", "finish roomId: %s, mState: %s", new Object[]{a(), this.d});
        this.c.j(this);
        this.d = HandlerState.finish;
        this.k.b(this.b.getClass().getName());
        if (this.b.getLifecycle() != null) goto L5;
    L8:
        com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a r0 = this.f;
        if (r0 != null) goto L11;
        r0.n();
    L11:
        u.Z(this.g);
        this.g = null;
        l r1 = this.e;
        if (r1 == null) goto L14;
        r1.b();
        this.e = null;
    L14:
        u.Z(this.h);
        this.h = null;
        if (u.O() == false) goto L17;
        U();
        return;
    L17:
        u.W(new com.yy.hiyo.wallet.prop.handler.c(this));
        return;
    L5:
        if (u.O() == false) goto L7;
        this.b.getLifecycle().b(this);
        goto L8
    L7:
        u.W(new com.yy.hiyo.wallet.prop.handler.b(this));
        goto L8
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void v(com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r3) {
        this.c.c(this, new d(this, r3));
    }

    public List<GiftItemInfo> w() {
        return this.c.h(com.yy.appbase.account.b.n(), this.a);
    }
}
