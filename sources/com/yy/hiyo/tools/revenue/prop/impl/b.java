package com.yy.hiyo.tools.revenue.prop.impl;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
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
import com.yy.hiyo.channel.cbase.tools.f;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.event.IShowGiftInterceptor;
import com.yy.hiyo.wallet.base.revenue.gift.event.h;
import com.yy.hiyo.wallet.base.revenue.gift.event.i;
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
public class b implements com.yy.hiyo.tools.revenue.prop.c {
    private static final String n = null;
    private j a;
    private ChannelDetailInfo b;
    private boolean c;
    private final List<f> d;
    private ShowGiftPanelParam e;
    private com.yy.hiyo.wallet.base.revenue.prop.c f;
    private com.yy.hiyo.wallet.base.revenue.gift.event.f g;
    private com.yy.hiyo.wallet.base.revenue.gift.event.b h;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d i;
    private ViewGroup j;
    private final Set<String> k;
    private final int[] l;
    private final com.yy.base.event.kvo.helper.a m;

    class a extends i {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void a(e r1) {
            super.a(r1);
            if (b.d(this.a) == null) goto L6;
            b.d(this.a).g();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void b(e r1) {
            super.b(r1);
            if (b.d(this.a) == null) goto L6;
            b.d(this.a).q();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void c(e r2) {
            super.c(r2);
            if (b.e(this.a).isEmpty() == true) goto L8;
            Iterator r3 = b.e(this.a).iterator();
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
            if (b.f(this.a) == false) goto L6;
            return;
        L6:
            if (b.e(this.a).isEmpty() == true) goto L11;
            Iterator r5 = b.e(this.a).iterator();
        L9:
            if (r5.hasNext() == false) goto L11;
            ((f) r5.next()).n();
        L11:
            ((com.yy.hiyo.wallet.base.revenue.moneyreport.a) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class)).Ne(ViewType.TYPE_GIFT_PANEL, "", "", b.g(this.a).e());
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.i, com.yy.hiyo.wallet.base.revenue.gift.event.g
        public void e(e r2, @NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
            super.e(r2, r3);
            z.i().l(y.b(com.yy.appbase.notify.a.e0, r3));
            if (b.e(this.a).isEmpty() == true) goto L8;
            Iterator r4 = b.e(this.a).iterator();
        L6:
            if (r4.hasNext() == false) goto L10;
            ((f) r4.next()).m(r3);
            goto L6
        L10:
            return;
        }
    }

    static {
        n = com.yy.hiyo.tools.revenue.prop.e.a + "RoomGiftService";
    }

    public b() {
        this.d = new ArrayList();
        this.k = new CopyOnWriteArraySet();
        this.l = new int[2];
        this.m = new com.yy.base.event.kvo.helper.a(this);
    }

    public static /* synthetic */ IShowGiftInterceptor.Opt a(b r0, GiftItemInfo r1) {
        return r0.j(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.b d(b r0) {
        return r0.h;
    }

    static /* synthetic */ List e(b r0) {
        return r0.d;
    }

    static /* synthetic */ boolean f(b r0) {
        return r0.c;
    }

    static /* synthetic */ j g(b r0) {
        return r0.a;
    }

    private List<com.yy.hiyo.wallet.base.revenue.gift.param.b> h(List<Long> r4) {
        List<UserInfoKS> r5 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r4, null);
        if (g.f == false) goto L10;
        if (r5 == null) goto L10;
        Iterator<UserInfoKS> r0 = r5.iterator();
    L7:
        if (r0.hasNext() == false) goto L10;
        UserInfoKS r1 = r0.next();
        m.o();
    L10:
        return com.yy.hiyo.tools.revenue.prop.d.a(r5, this.b.baseInfo.ownerUid, i().T2());
    }

    private j i() {
        return this.a;
    }

    private /* synthetic */ IShowGiftInterceptor.Opt j(GiftItemInfo r4) {
        if (this.c == true) goto L5;
        ArrayList<String> r5 = r4.getShowPluginList();
        if (r.f(r5) == false) goto L11;
        return IShowGiftInterceptor.Opt.NONE;
    L11:
        if (r.a(new Object[]{i(), i().R2(), i().R2().yf()}) == true) goto L13;
        String r0 = i().R2().yf().getPluginId();
    L14:
        Iterator<String> r6 = r5.iterator();
    L16:
        if (r6.hasNext() == false) goto L24;
        String r1 = r6.next();
        if (p1.k(r1, r0) == true) goto L22;
        if (this.k.contains(r1) == false) goto L16;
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

    private void l(List<Long> r8) {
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
        ShowGiftPanelParam r9 = this.e;
        if (r9 == null) goto L23;
        r9.setSeatUser(Collections.emptyList());
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void H0(f r2) {
        if (r2 == null) goto L5;
        this.d.add(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void Z0(f r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.d.contains(r2) == false) goto L8;
        this.d.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public com.yy.hiyo.wallet.base.revenue.gift.a b() {
        com.yy.hiyo.wallet.base.revenue.prop.c r0 = this.f;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.b();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r2) {
        com.yy.hiyo.wallet.base.revenue.prop.c r0 = this.f;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public boolean isDestroy() {
        return this.c;
    }

    public void k() {
        m.l(n, "onDestroy %s", new Object[]{this});
        this.i = null;
        this.c = true;
        this.m.a();
        com.yy.hiyo.wallet.base.revenue.prop.c r1 = this.f;
        if (r1 == null) goto L5;
        r1.t();
    L5:
        this.a = null;
    }

    public void m(int r2) {
        if (this.f == null) goto L7;
        if (r2 <= 0) goto L8;
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r0 = new com.yy.hiyo.wallet.base.revenue.prop.bean.b();
        r0.c(r2);
        this.f.e().setExpand(r0);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void n() {
        com.yy.hiyo.wallet.base.revenue.prop.c r0 = this.f;
        if (r0 == null) goto L6;
        r0.n();
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void o(List<UserInfoKS> r9, List<Long> r10) {
        if (this.c == false) goto L5;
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
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r12 = com.yy.hiyo.tools.revenue.prop.d.a(r0, this.b.baseInfo.ownerUid, i().T2());
        m.o();
        ShowGiftPanelParam r13 = this.e;
        if (r13 == null) goto L24;
        r13.setSeatUser(r12);
        return;
    }

    @KvoMethodAnnotation(name = "id", sourceClass = ChannelPluginData.class, thread = 1)
    public void onGameIdChanged(com.yy.base.event.kvo.b r5) {
        ChannelPluginData r6 = (ChannelPluginData) r5.t();
        m.l(n, "onGameIdChanged，gameId=%s", new Object[]{r6.getPluginId()});
        com.yy.hiyo.wallet.base.revenue.prop.c r0 = this.f;
        if (r0 == null) goto L8;
        r0.e().setGameId(r6.getPluginId());
        if (this.f.e().getRoomTag() == null) goto L9;
        this.f.e().getRoomTag().k(r6.getPluginId());
        return;
    L9:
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
        m.l(n, "onSeatListChanged otherSeatUids=%s", new Object[]{r1});
        l(r0);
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
        m.l(n, "onSeatListChanged uids=%s, ownerUid:%d", new Object[]{r0, Long.valueOf(r1)});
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
        l(r3);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void p(ViewGroup r2) {
        this.j = r2;
        this.f.o(r2);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void q(com.yy.hiyo.wallet.base.revenue.gift.event.b r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.c
    public void r(j r17, ChannelDetailInfo r18, com.yy.hiyo.wallet.base.revenue.gift.event.d r19) {
        String r4 = n;
        m.l(r4, "init %s, RoomData %s", new Object[]{this, r17});
        this.i = r19;
        this.a = r17;
        this.c = false;
        this.b = r18;
        this.g = new h();
        this.l[1] = w0.d(63.0f);
        a r1 = new a(this);
        IShowGiftInterceptor r5 = new com.yy.hiyo.tools.revenue.prop.impl.a(this);
        String r8 = i().e();
        ChannelInfo r9 = this.b.baseInfo;
        String r10 = r9.cvid;
        long r11 = r9.ownerUid;
        String r12 = i().e();
        if (p1.G(r12) == true) goto L5;
    L7:
        String r13 = "";
    L8:
        GiftHandlerParam.b r14 = GiftHandlerParam.newBuilder(GiftHandlerParam.SCENE_3D);
        com.yy.hiyo.wallet.base.action.c r15 = new com.yy.hiyo.wallet.base.action.c(i().R2().yf().mode, this.b.baseInfo.tag.getFirstTag().getTagId(), this.b.baseInfo.tag.getFirstTag().getName());
        r15.j(i().t3().d4());
        r15.k(i().R2().yf().getPluginId());
        r14.r(r11).A(this.g).B(r1).v(com.yy.hiyo.channel.gift.c.a.c(i(), r19.w(), r19.B(), r19.C())).s(r19).z(com.yy.hiyo.tools.revenue.prop.d.b(this.l)).E(r15).H(i().e()).G(r13).D(r8).y(r10).F(r5);
        j r2 = this.a;
        if (r2 != null) goto L11;
    L15:
        com.yy.hiyo.wallet.base.revenue.prop.c r3 = this.f;
        if (r3 != null) goto L18;
    L19:
        e r6 = ((k) ServiceManagerProxy.d().U(k.class)).qm(r8);
        if (r6 == null) goto L26;
        m.d(r4, "init 异常，前一个 IGiftHandler 没正常销毁 或者被异常调起, roomId %s", new Object[]{r8});
        r6.t();
        if (g.f == false) goto L26;
        throw new IllegalStateException("init 异常，前一个 IGiftHandler 没正常销毁 或者被异常调起 " + r8);
    L26:
        this.f = ((k) ServiceManagerProxy.d().U(k.class)).lF(r14.u());
    L27:
        this.m.d(i().R2().yf());
        this.m.d(i().T2().g6());
        return;
    L18:
        if (r3.X0() == false) goto L27;
    L11:
        if (r2.v() == null) goto L15;
        h1 r7 = (h1) this.a.v().getExtra("from_recommend_info", null);
        if (r7 == null) goto L15;
        r14.C(r7.a());
        goto L15
    L5:
        if (r12.equals(r8) == true) goto L7;
        r13 = r8;
        goto L8
    }

    public void s(ShowGiftPanelParam r7) {
        if (this.f != null) goto L5;
        return;
    L5:
        if (this.c == true) goto L38;
        this.e = r7;
        r7.setRoomId(i().e());
        ShowGiftPanelParam r8 = this.e;
        com.yy.hiyo.channel.gift.c r0 = com.yy.hiyo.channel.gift.c.a;
        j r1 = i();
        com.yy.hiyo.wallet.base.revenue.gift.event.d r2 = this.i;
        boolean r3 = true;
        if (r2 != null) goto L9;
    L11:
        boolean r4 = false;
    L12:
        com.yy.hiyo.wallet.base.revenue.gift.event.d r5 = this.i;
        if (r5 != null) goto L15;
    L17:
        r3 = false;
    L18:
        com.yy.hiyo.wallet.base.revenue.gift.event.d r6 = this.i;
        if (r6 != null) goto L21;
        String r9 = null;
    L22:
        r8.setUseChannel(r0.c(r1, r4, r3, r9));
        List<Long> r10 = i().T2().g6().getSeatUidsList();
        List<Long> r11 = i().T2().g6().getOtherSeatList();
        if (r.f(r11) == true) goto L30;
        Iterator<Long> r12 = r11.iterator();
    L26:
        if (r12.hasNext() == false) goto L30;
        Long r13 = r12.next();
        if (r10.contains(r13) == true) goto L26;
        r10.add(r13);
    L30:
        this.e.setSeatUser(h(r10));
        l(r10);
        this.f.k(this.e);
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
}
