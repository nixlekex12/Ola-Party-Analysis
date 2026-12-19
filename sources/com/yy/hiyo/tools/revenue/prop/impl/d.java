package com.yy.hiyo.tools.revenue.prop.impl;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.l;
import com.yy.hiyo.channel.cbase.publicscreen.callback.k;
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.IShowGiftInterceptor;
import com.yy.hiyo.wallet.base.revenue.gift.event.h;
import com.yy.hiyo.wallet.base.revenue.gift.event.i;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftFlashLocation;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import com.yy.hiyo.wallet.base.revenue.prop.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes9.dex */
public class d implements com.yy.hiyo.tools.revenue.prop.c {
    private static final String p = null;
    private j a;
    private ChannelDetailInfo b;
    private k c;
    private volatile int[] d;
    private boolean e;
    private final List<com.yy.hiyo.wallet.base.revenue.gift.event.a> f;
    private final List<f> g;
    private ShowGiftPanelParam h;
    private com.yy.hiyo.wallet.base.revenue.gift.d i;
    private com.yy.hiyo.wallet.base.revenue.gift.event.f j;
    private com.yy.hiyo.wallet.base.revenue.gift.event.b k;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d l;
    private ViewGroup m;
    private final Set<String> n;
    private final com.yy.base.event.kvo.helper.a o;

    class a implements com.yy.hiyo.wallet.base.revenue.gift.event.a {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
        public void onFinish() {
            Iterator r0 = d.d(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.wallet.base.revenue.gift.event.a) r0.next()).onFinish();
            goto L4
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
        public void v() {
            Iterator r0 = d.d(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.wallet.base.revenue.gift.event.a) r0.next()).v();
            goto L4
        }
    }

    class b extends i {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void a(e r1) {
            super.a(r1);
            if (d.e(this.a) == null) goto L6;
            d.e(this.a).g();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void b(e r1) {
            super.b(r1);
            if (d.e(this.a) == null) goto L6;
            d.e(this.a).q();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void c(e r2) {
            super.c(r2);
            if (d.f(this.a).isEmpty() == true) goto L8;
            Iterator r3 = d.f(this.a).iterator();
        L6:
            if (r3.hasNext() == false) goto L10;
            ((f) r3.next()).o();
            goto L6
        L10:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void d(e r4) {
            super.d(r4);
            if (d.g(this.a) == false) goto L6;
            return;
        L6:
            if (d.f(this.a).isEmpty() == true) goto L11;
            Iterator r5 = d.f(this.a).iterator();
        L9:
            if (r5.hasNext() == false) goto L11;
            ((f) r5.next()).n();
        L11:
            ((com.yy.hiyo.wallet.base.revenue.moneyreport.a) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class)).Ne(ViewType.TYPE_GIFT_PANEL, "", "", d.h(this.a).e());
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void e(e r2, @NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
            super.e(r2, r3);
            z.i().l(y.b(com.yy.appbase.notify.a.e0, r3));
            if (d.f(this.a).isEmpty() == true) goto L8;
            Iterator r4 = d.f(this.a).iterator();
        L6:
            if (r4.hasNext() == false) goto L10;
            ((f) r4.next()).m(r3);
            goto L6
        L10:
            return;
        }
    }

    class c implements k {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.k
        public void a(int[] r8) {
            if (d.g(this.a) == false) goto L6;
            return;
        L6:
            if (r8 != null) goto L8;
        L27:
            d.j(this.a, new int[]{-1, -1});
            boolean r3 = true;
        L28:
            if (r3 == true) goto L30;
            return;
        L30:
            if (d.l(this.a) == null) goto L39;
            if (r8 != null) goto L33;
            return;
        L33:
            if (r8.length != 2) goto L41;
            GiftFlashLocation r9 = d.l(this.a).e().getFlashLocation();
            r9.setMarginTop(d.i(this.a)[1]);
            r9.setMarginLeft(d.i(this.a)[0]);
            r9.notifyLocationChanged();
            return;
        L41:
            return;
        L39:
            return;
        L8:
            if (r8.length != 2) goto L27;
            int r4 = 0;
        L12:
            if (r4 >= r8.length) goto L17;
            if (r8[r4] != d.i(this.a)[r4]) goto L15;
            r4 = r4 + 1;
            goto L12
        L15:
            r3 = true;
        L18:
            if (r3 == false) goto L28;
            d.j(this.a, r8);
            ChannelPluginData r5 = d.k(this.a).R2().yf();
            if (r5.mode == 14) goto L22;
        L24:
            boolean r6 = false;
        L25:
            if (r6 == false) goto L28;
            d.i(this.a)[1] = d.i(this.a)[1] - w0.d(50.0f);
            goto L28
        L22:
            if (r5.isVideoMode() == false) goto L24;
            r6 = true;
            goto L25
        L17:
            r3 = false;
            goto L18
        }
    }

    static {
        p = com.yy.hiyo.tools.revenue.prop.e.a + "RoomGiftService";
    }

    public d() {
        this.d = new int[2];
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.n = new CopyOnWriteArraySet();
        this.o = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ IShowGiftInterceptor.Opt a(d r0, GiftItemInfo r1) {
        return r0.x(r1);
    }

    static /* synthetic */ List d(d r0) {
        return r0.f;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.b e(d r0) {
        return r0.k;
    }

    static /* synthetic */ List f(d r0) {
        return r0.g;
    }

    static /* synthetic */ boolean g(d r0) {
        return r0.e;
    }

    static /* synthetic */ j h(d r0) {
        return r0.a;
    }

    static /* synthetic */ int[] i(d r0) {
        return r0.d;
    }

    static /* synthetic */ int[] j(d r0, int[] r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ j k(d r0) {
        return r0.w();
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.d l(d r0) {
        return r0.i;
    }

    private List<com.yy.hiyo.wallet.base.revenue.gift.param.b> t(List<Long> r4) {
        List<UserInfoKS> r5 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r4, null);
        if (g.f == false) goto L10;
        if (r5 == null) goto L10;
        Iterator<UserInfoKS> r0 = r5.iterator();
    L7:
        if (r0.hasNext() == false) goto L10;
        UserInfoKS r1 = r0.next();
        m.o();
    L10:
        return com.yy.hiyo.tools.revenue.prop.d.a(r5, this.b.baseInfo.ownerUid, w().T2());
    }

    @Nullable
    private j w() {
        return this.a;
    }

    private /* synthetic */ IShowGiftInterceptor.Opt x(GiftItemInfo r4) {
        if (this.e == true) goto L5;
        ArrayList<String> r5 = r4.getShowPluginList();
        if (r.f(r5) == false) goto L11;
        return IShowGiftInterceptor.Opt.NONE;
    L11:
        if (r.a(new Object[]{w(), w().R2(), w().R2().yf()}) == true) goto L13;
        String r0 = w().R2().yf().getPluginId();
    L14:
        Iterator<String> r6 = r5.iterator();
    L16:
        if (r6.hasNext() == false) goto L24;
        String r1 = r6.next();
        if (p1.k(r1, r0) == true) goto L22;
        if (this.n.contains(r1) == false) goto L16;
    L22:
        return IShowGiftInterceptor.Opt.FORCE_SHOW;
    L24:
        return IShowGiftInterceptor.Opt.HIDE;
    L13:
        r0 = "";
        goto L14
    L5:
        return IShowGiftInterceptor.Opt.NONE;
    }

    private void z(List<Long> r8) {
        Iterator<Long> r0 = r8.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().longValue() <= 0) goto L4;
        r1 = r1 + 1;
        goto L4
    L9:
        if (g.f == false) goto L11;
        m.o();
    L11:
        if (r1 <= 0) goto L13;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r8, new com.yy.hiyo.tools.revenue.prop.f(this, r8));
        return;
    L13:
        ShowGiftPanelParam r9 = this.h;
        if (r9 == null) goto L23;
        r9.setSeatUser(Collections.emptyList());
        return;
    }

    public void A() {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.E();
        return;
    }

    public void B() {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.z();
        return;
    }

    public void C(ShowGiftPanelParam r7) {
        if (this.i != null) goto L5;
        return;
    L5:
        if (this.e == true) goto L38;
        this.h = r7;
        r7.setRoomId(w().e());
        ShowGiftPanelParam r8 = this.h;
        com.yy.hiyo.channel.gift.c r0 = com.yy.hiyo.channel.gift.c.a;
        j r1 = w();
        com.yy.hiyo.wallet.base.revenue.gift.event.d r2 = this.l;
        boolean r3 = true;
        if (r2 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        com.yy.hiyo.wallet.base.revenue.gift.event.d r5 = this.l;
        if (r5 != null) goto L15;
    L17:
        r3 = false;
    L18:
        com.yy.hiyo.wallet.base.revenue.gift.event.d r6 = this.l;
        if (r6 != null) goto L21;
        String r9 = null;
    L22:
        r8.setUseChannel(r0.c(r1, r4, r3, r9));
        List<Long> r10 = w().T2().g6().getSeatUidsList();
        List<Long> r11 = w().T2().g6().getOtherSeatList();
        if (r.f(r11) == true) goto L30;
        Iterator<Long> r12 = r11.iterator();
    L26:
        if (r12.hasNext() == false) goto L30;
        Long r13 = r12.next();
        if (r10.contains(r13) == true) goto L26;
        r10.add(r13);
    L30:
        this.h.setSeatUser(t(r10));
        z(r10);
        this.i.k(this.h);
        ((l) ServiceManagerProxy.getService(l.class)).Be();
        return;
    L21:
        r9 = r6.C();
        goto L22
    L15:
        if (r5.B() == false) goto L17;
    L9:
        if (r2.w() == false) goto L11;
        r4 = true;
        goto L12
    }

    public void D(String r5) {
        m.l(p, "startPlay playId: %s, mCurPlays: %s", new Object[]{r5, this.n});
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        this.n.add(r5);
    }

    public void E(String r5) {
        m.l(p, "stopPlay playId: %s, mCurPlays: %s", new Object[]{r5, this.n});
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        this.n.remove(r5);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void H0(f r2) {
        if (r2 == null) goto L5;
        this.g.add(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void Z0(f r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.g.contains(r2) == false) goto L8;
        this.g.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public com.yy.hiyo.wallet.base.revenue.gift.a b() {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r2) {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public boolean isDestroy() {
        return this.e;
    }

    public void m(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3) {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.H(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void n() {
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void o(List<UserInfoKS> r9, List<Long> r10) {
        if (this.e == false) goto L5;
        return;
    L5:
        m.o();
        ArrayList r0 = new ArrayList();
        Iterator<Long> r11 = r10.iterator();
    L7:
        if (r11.hasNext() == false) goto L14;
        long r1 = r11.next().longValue();
        Iterator<UserInfoKS> r3 = r9.iterator();
    L10:
        if (r3.hasNext() == false) goto L7;
        UserInfoKS r4 = r3.next();
        if (r4.uid != r1) goto L10;
        r0.add(r4);
        goto L7
    L14:
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r12 = com.yy.hiyo.tools.revenue.prop.d.a(r0, this.b.baseInfo.ownerUid, w().T2());
        m.o();
        ShowGiftPanelParam r13 = this.h;
        if (r13 == null) goto L24;
        r13.setSeatUser(r12);
        return;
    }

    @KvoMethodAnnotation(name = "id", sourceClass = ChannelPluginData.class, thread = 1)
    public void onGameIdChanged(com.yy.base.event.kvo.b r5) {
        ChannelPluginData r6 = (ChannelPluginData) r5.t();
        m.l(p, "onGameIdChanged，gameId=%s", new Object[]{r6.getPluginId()});
        com.yy.hiyo.wallet.base.revenue.gift.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.e().setGameId(r6.getPluginId());
        return;
    }

    @KvoMethodAnnotation(name = "otherSeatListChanged", sourceClass = SeatData.class, thread = 1)
    public void onOtherSeatListChanged(com.yy.base.event.kvo.b r5) {
        List<Long> r0 = ((SeatData) r5.t()).getSeatUidsList();
        List<Long> r6 = ((SeatData) r5.t()).getOtherSeatList();
        StringBuilder r1 = new StringBuilder();
        if (r.f(r6) == true) goto L11;
        Iterator<Long> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L11;
        Long r2 = r7.next();
        if (r0.contains(r2) == true) goto L10;
        r0.add(r2);
    L10:
        r1.append(r2);
        r1.append(",");
    L11:
        m.l(p, "onSeatListChanged otherSeatUids=%s", new Object[]{r1});
        z(r0);
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class, thread = 1)
    public void onSeatListChanged(com.yy.base.event.kvo.b r10) {
        StringBuilder r0 = new StringBuilder();
        long r1 = this.b.baseInfo.ownerUid;
        List<Long> r3 = ((SeatData) r10.t()).getSeatUidsList();
        Iterator<Long> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.append(r4.next().longValue());
        r0.append(",");
        goto L4
    L6:
        m.l(p, "onSeatListChanged uids=%s, ownerUid:%d", new Object[]{r0, Long.valueOf(r1)});
        List<Long> r11 = ((SeatData) r10.t()).getOtherSeatList();
        if (r.f(r11) == true) goto L15;
        Iterator<Long> r12 = r11.iterator();
    L10:
        if (r12.hasNext() == false) goto L15;
        Long r2 = r12.next();
        if (r3.contains(r2) == true) goto L14;
        r3.add(r2);
    L14:
        r0.append(r2);
        r0.append(",");
    L15:
        z(r3);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void p(ViewGroup r2) {
        this.m = r2;
        this.i.o(r2);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void q(com.yy.hiyo.wallet.base.revenue.gift.event.b r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void r(j r19, ChannelDetailInfo r20, com.yy.hiyo.wallet.base.revenue.gift.event.d r21) {
        String r4 = p;
        m.l(r4, "init %s, RoomData %s", new Object[]{this, r19});
        this.l = r21;
        this.a = r19;
        this.e = false;
        this.b = r20;
        this.j = new h();
        a r1 = new a(this);
        b r5 = new b(this);
        this.c = new c(this);
        IShowGiftInterceptor r8 = new com.yy.hiyo.tools.revenue.prop.impl.c(this);
        String r9 = w().e();
        ChannelInfo r10 = this.b.baseInfo;
        String r11 = r10.cvid;
        long r12 = r10.ownerUid;
        int r13 = w().R2().yf().mode;
        String r14 = w().e();
        if (p1.G(r14) == true) goto L5;
    L7:
        String r15 = "";
    L8:
        GiftHandlerParam.b r16 = GiftHandlerParam.newBuilder(GiftHandlerParam.SCENE_2D);
        com.yy.hiyo.wallet.base.action.c r17 = new com.yy.hiyo.wallet.base.action.c(w().R2().yf().mode, this.b.baseInfo.tag.getFirstTag().getTagId(), this.b.baseInfo.tag.getFirstTag().getName());
        r17.k(w().R2().yf().getPluginId());
        r17.j(w().t3().d4());
        r16.r(r12).A(this.j).B(r5).v(com.yy.hiyo.channel.gift.c.a.c(w(), r21.w(), r21.B(), r21.C())).s(r21).z(com.yy.hiyo.tools.revenue.prop.d.b(this.d)).E(r17).H(w().e()).G(r15).D(r9).y(r11).t(r1).F(r8);
        j r2 = this.a;
        if (r2 != null) goto L11;
    L15:
        com.yy.hiyo.wallet.base.revenue.gift.d r3 = this.i;
        if (r3 != null) goto L18;
    L19:
        e r6 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class)).qm(r9);
        if (r6 == null) goto L26;
        m.d(r4, "init 异常，前一个 IGiftHandler 没正常销毁 或者被异常调起, roomId %s", new Object[]{r9});
        r6.t();
        if (g.f == false) goto L26;
        throw new IllegalStateException("init 异常，前一个 IGiftHandler 没正常销毁 或者被异常调起 " + r9);
    L26:
        this.i = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class)).RK(r16.u());
    L27:
        this.o.d(w().R2().yf());
        this.o.d(w().T2().g6());
        return;
    L18:
        if (r3.X0() == false) goto L27;
    L11:
        if (r2.v() == null) goto L15;
        h1 r7 = (h1) this.a.v().getExtra("from_recommend_info", null);
        if (r7 == null) goto L15;
        r16.C(r7.a());
        goto L15
    L5:
        if (r14.equals(r9) == true) goto L7;
        r15 = r9;
        goto L8
    }

    public void s(com.yy.hiyo.wallet.base.revenue.gift.event.a r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.f.contains(r2) == true) goto L8;
        this.f.add(r2);
        return;
    }

    public ViewGroup u() {
        return this.i.y();
    }

    public k v() {
        return this.c;
    }

    public void y() {
        m.l(p, "onDestroy %s", new Object[]{this});
        this.l = null;
        this.e = true;
        this.o.a();
        com.yy.hiyo.wallet.base.revenue.gift.d r1 = this.i;
        if (r1 == null) goto L5;
        r1.t();
    L5:
        this.a = null;
        this.f.clear();
        this.g.clear();
    }
}
