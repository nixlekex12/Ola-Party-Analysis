package com.yy.hiyo.wallet.prop.gift.model;

import androidx.annotation.NonNull;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.m;
import com.yy.hiyo.wallet.prop.gift.data.bean.GiftPanelIconInfo;
import com.yy.hiyo.wallet.prop.gift.data.bean.GiftPanelIconMsgInfo;
import com.yy.hiyo.wallet.prop.gift.data.bean.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.act.api.luckygift.LuckyNotify;
import net.ihago.act.api.luckygift.PropLevelNotify;
import net.ihago.act.api.luckygift.RoomNotify;
import net.ihago.act.api.luckygift.WinToastNotify;
import net.ihago.active.api.activity.ActItem;
import net.ihago.active.api.activity.ActiveNotify;
import net.ihago.active.api.activity.PropOne;
import net.ihago.active.api.activity.SendGiftNotify;
import net.ihago.active.api.activity.Uri;
import net.ihago.money.api.newcomerguide.GiftPanelBubbleMsg;
import net.ihago.money.api.newcomerguide.GiftPanelIcon;
import net.ihago.money.api.newcomerguide.GiftPanelIconMsg;
import net.ihago.money.api.newcomerguide.NewbieGuideMsg;
import net.ihago.money.api.newcomerguide.NewbieGuideUri;
import net.ihago.money.api.pay.FreeGiftConversionNotify;
import net.ihago.money.api.pay.MoneyPayPush;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private List<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> a;
    private f<ActiveNotify> b;
    private f<MoneyPayPush> c;
    private f<LuckyNotify> d;
    private f<NewbieGuideMsg> e;

    class a implements f<ActiveNotify> {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull ActiveNotify r2) {
            b.a(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.active.api.activity";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((ActiveNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.model.b$b, reason: collision with other inner class name */
    class C2521b implements f<MoneyPayPush> {
        final /* synthetic */ b a;

        C2521b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull MoneyPayPush r2) {
            b.b(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.pay";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((MoneyPayPush) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class c implements f<LuckyNotify> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull LuckyNotify r2) {
            b.c(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.act.api.luckygift";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((LuckyNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class d implements f<NewbieGuideMsg> {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull NewbieGuideMsg r2) {
            b.d(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.newcomerguide";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((NewbieGuideMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public b() {
        this.a = new CopyOnWriteArrayList();
        this.b = new a(this);
        this.c = new C2521b(this);
        this.d = new c(this);
        this.e = new d(this);
        r.o().B(this.b);
        r.o().B(this.c);
        r.o().B(this.d);
        r.o().B(this.e);
    }

    static /* synthetic */ void a(b r0, ActiveNotify r1) {
        r0.h(r1);
    }

    static /* synthetic */ void b(b r0, MoneyPayPush r1) {
        r0.i(r1);
    }

    static /* synthetic */ void c(b r0, LuckyNotify r1) {
        r0.j(r1);
    }

    static /* synthetic */ void d(b r0, NewbieGuideMsg r1) {
        r0.k(r1);
    }

    private GiftPanelIconInfo f(GiftPanelIcon r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        return new GiftPanelIconInfo(r4.icon, r4.keep_time.intValue(), r4.interval.intValue());
    }

    private int g(int r2, int r3) {
        return new Random().nextInt(r3 - r2) + r2;
    }

    private void h(@NonNull ActiveNotify r8) {
        Uri r0 = r8.uri;
        if (r0 != Uri.UriFreeGiftNotify) goto L17;
        if (r8.free_gift_notify.props.size() < 1) goto L36;
        ArrayList r1 = new ArrayList();
        Iterator<PropOne> r2 = r8.free_gift_notify.props.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        PropOne r3 = r2.next();
        int r4 = g(r3.min_cnt.intValue(), r3.max_cnt.intValue());
        int r5 = 0;
    L10:
        if (r5 >= r4) goto L8;
        GiftItemInfo r6 = new GiftItemInfo();
        r6.setPropsId(r3.prop_id.intValue());
        r6.setStaticIcon(r3.prop_url);
        r1.add(r6);
        r5 = r5 + 1;
        goto L10
    L12:
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r7 = this.a.iterator();
    L14:
        if (r7.hasNext() == false) goto L48;
        r7.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().m(r1).u(2).s(r8.header.roomid).l());
        goto L14
    L48:
        return;
    L36:
        return;
    L17:
        if (r0 != Uri.UriActItemNotify) goto L29;
        if (r8.act_item_notify.items.size() <= 0) goto L45;
        ArrayList r9 = new ArrayList();
        Iterator<ActItem> r10 = r8.act_item_notify.items.iterator();
    L22:
        if (r10.hasNext() == false) goto L24;
        ActItem r11 = r10.next();
        r9.add(com.yy.hiyo.wallet.base.revenue.gift.bean.a.k().p(r11.item_id.longValue()).q(r11.pic_url).r(r11.pop_url).u(r11.type.intValue()).s(r11.rand.intValue()).t(r11.token).l(r11.can_acquire_cnt.intValue()).m(r11.disable_ack.booleanValue()).o(r11.display_sec.intValue()).n(r11.display_cnt.intValue()).k());
        goto L22
    L24:
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r12 = this.a.iterator();
    L26:
        if (r12.hasNext() == false) goto L49;
        r12.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().k(r9).u(3).s(r8.header.roomid).l());
        goto L26
    L49:
        return;
    L45:
        return;
    L29:
        if (r0 != Uri.UriSendGiftNotify) goto L46;
        SendGiftNotify r13 = r8.send_gift_notify;
        if (r13 == null) goto L47;
        m r14 = m.f().g(r13.getTypeValue()).i(r13.recv_uid.longValue()).k(r13.token).h(r13.getIgnore_platformValue()).j(r13.getRecv_typeValue()).f();
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r15 = this.a.iterator();
    L34:
        if (r15.hasNext() == false) goto L50;
        r15.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().t(r14).u(4).s(r8.header.roomid).l());
        goto L34
    L50:
        return;
    L47:
        return;
    }

    private void i(@NonNull MoneyPayPush r5) {
        if (r5.uri != net.ihago.money.api.pay.Uri.kUriFreeGiftConversionNotify) goto L8;
        FreeGiftConversionNotify r6 = r5.free_gift_notify;
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r0 = this.a.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        r0.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().r(r6).u(1).l());
        goto L6
    L10:
        return;
    }

    private void j(@NonNull LuckyNotify r11) {
        net.ihago.act.api.luckygift.Uri r0 = r11.uri;
        net.ihago.act.api.luckygift.Uri r1 = net.ihago.act.api.luckygift.Uri.UriWinToastNotify;
        if (r0 != r1) goto L8;
        WinToastNotify r2 = r11.win_notify;
        com.yy.hiyo.wallet.prop.gift.data.bean.f r3 = com.yy.hiyo.wallet.prop.gift.data.bean.f.e().k(r2.uid.longValue()).g(r2.diamonds.longValue()).h(r2.prop_id.intValue()).j(r2.getTypeValue()).i(r2.ratio.intValue()).f();
        com.yy.base.featurelog.d.b("FTLuckyGift", "handleLuckyGiftyNotify, uri : %s, %s", new Object[]{Integer.valueOf(r1.getValue()), r3});
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r4 = this.a.iterator();
    L6:
        if (r4.hasNext() == false) goto L24;
        r4.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r11.header.roomid).o(r3).u(5).l());
        goto L6
    L24:
        return;
    L8:
        net.ihago.act.api.luckygift.Uri r5 = net.ihago.act.api.luckygift.Uri.UriRoomNotify;
        if (r0 != r5) goto L15;
        RoomNotify r6 = r11.room_notify;
        com.yy.hiyo.wallet.prop.gift.data.bean.e r7 = com.yy.hiyo.wallet.prop.gift.data.bean.e.d().m(r6.winner.longValue()).h(r6.diamonds.longValue()).j(r6.prop_id.intValue()).l(r6.getTypeValue()).i(r6.nick).k(r6.ratio.intValue()).g();
        com.yy.base.featurelog.d.b("FTLuckyGift", "handleLuckyGiftyNotify, uri : %s, %s", new Object[]{Integer.valueOf(r5.getValue()), r7});
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r8 = this.a.iterator();
    L12:
        if (r8.hasNext() == false) goto L25;
        r8.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r11.header.roomid).n(r7).u(6).l());
        goto L12
    L25:
        return;
    L15:
        if (r0 != net.ihago.act.api.luckygift.Uri.UriPropLevelNotify) goto L20;
        PropLevelNotify r9 = r11.prop_level_notify;
        g r10 = new g(r9.uid.longValue(), r9.prop_id.intValue(), r9.prop_level.intValue());
        com.yy.base.featurelog.d.b("FTLuckyGift", "UriPropLevelNotify", new Object[0]);
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r12 = this.a.iterator();
    L18:
        if (r12.hasNext() == false) goto L26;
        r12.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r11.header.roomid).q(r10).u(7).l());
        goto L18
    L26:
        return;
    }

    private void k(@NonNull NewbieGuideMsg r7) {
        com.yy.base.logger.m.l("GiftOperationNotify", "handleNewComerGuideNotify, uri=%s", new Object[]{r7.uri});
        int r0 = r7.uri.intValue();
        NewbieGuideUri r1 = NewbieGuideUri.kUriGiftPanelIcon;
        if (r0 != r1.getValue()) goto L5;
    L19:
        GiftPanelIconMsg r2 = r7.gift_panel_icon;
        GiftPanelIconMsgInfo r3 = new GiftPanelIconMsgInfo(r2.room_id, r2.all_room.booleanValue(), f(r2.icon), r2.gift_id.intValue());
        if (r7.uri.intValue() != r1.getValue()) goto L22;
        int r4 = 8;
    L23:
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r5 = this.a.iterator();
    L25:
        if (r5.hasNext() == false) goto L33;
        r5.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r7.header.roomid).p(r3).u(r4).l());
        goto L25
    L33:
        return;
    L22:
        r4 = 9;
        goto L23
    L5:
        if (r7.uri.intValue() == NewbieGuideUri.kUriSendProp.getValue()) goto L19;
        if (r7.uri.intValue() != NewbieGuideUri.kUriGiftPanelBubble.getValue()) goto L14;
        GiftPanelBubbleMsg r6 = r7.gift_panel_bubble;
        com.yy.hiyo.wallet.prop.gift.data.bean.b r8 = new com.yy.hiyo.wallet.prop.gift.data.bean.b(f(r6.icon), r6.bubble_icon, r6.bubble_content);
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r9 = this.a.iterator();
    L11:
        if (r9.hasNext() == false) goto L31;
        r9.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r7.header.roomid).p(r8).u(10).l());
        goto L11
    L31:
        return;
    L14:
        if (r7.uri.intValue() != NewbieGuideUri.kUriGiftPanelPopUp.getValue()) goto L27;
        com.yy.hiyo.wallet.prop.gift.data.bean.d r10 = new com.yy.hiyo.wallet.prop.gift.data.bean.d(r7.gift_panel_pop_up.gift_id.intValue());
        Iterator<com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a>> r11 = this.a.iterator();
    L17:
        if (r11.hasNext() == false) goto L32;
        r11.next().u(com.yy.hiyo.wallet.prop.gift.data.result.a.k().s(r7.header.roomid).p(r10).u(11).l());
        goto L17
    L32:
        return;
    }

    public void e() {
        r.o().S(this.b);
        r.o().S(this.c);
        r.o().S(this.d);
        r.o().S(this.e);
    }

    public void l(com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a> r2) {
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }

    public void m(com.yy.hiyo.wallet.prop.gift.model.c<com.yy.hiyo.wallet.prop.gift.data.result.a> r2) {
        this.a.remove(r2);
        e();
    }
}
