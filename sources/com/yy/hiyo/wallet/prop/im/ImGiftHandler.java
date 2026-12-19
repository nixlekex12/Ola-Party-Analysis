package com.yy.hiyo.wallet.prop.im;

import android.os.Bundle;
import android.os.Message;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftExpandInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.d;
import com.yy.hiyo.wallet.base.revenue.gift.im.a;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.b;
import com.yy.hiyo.wallet.base.revenue.moneyreport.ViewType;
import com.yy.hiyo.wallet.base.revenue.prop.bean.e;
import com.yy.hiyo.wallet.prop.handler.g;
import com.yy.hiyo.wallet.prop.handler.i;
import com.yy.hiyo.wallet.prop.im.panel.ImGiftPanel;
import com.yy.hiyo.wallet.prop.im.panel.ImGiftPanelData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGiftHandler extends g implements a {

    @NotNull
    private final GiftHandlerParam l;

    @Nullable
    private ImGiftPanel m;

    @NotNull
    private final ImGiftPanelData n;

    @Nullable
    private ShowGiftPanelParam o;

    @Nullable
    private ViewGroup p;

    @Nullable
    private ViewGroup q;

    @NotNull
    private final List<GiftItemInfo> r;

    @NotNull
    private final j s;

    @NotNull
    private final j t;

    public ImGiftHandler(@NotNull GiftHandlerParam r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, "handleParam");
        Intrinsics.checkNotNullParameter(r3, "manager");
        super(r2, r3, r2.getCurrencyType());
        this.l = r2;
        this.n = new ImGiftPanelData();
        ArrayList r4 = new ArrayList();
        this.r = r4;
        this.s = k.b(new ImGiftHandler$panelCallback$2(this));
        this.t = k.b(new ImGiftHandler$giftListCallback$2(this));
        List<GiftItemInfo> r5 = p();
        if (r4.isEmpty() == false) goto L13;
        if (r5 != null) goto L6;
    L9:
        boolean r0 = true;
    L10:
        if (r0 == true) goto L14;
        Intrinsics.checkNotNullExpressionValue(r5, "list");
        r4.addAll(r5);
        return;
    L14:
        return;
    L6:
        if (r5.isEmpty() == true) goto L9;
        r0 = false;
        goto L10
    }

    private final ViewGroup A0() {
        if (this.p != null) goto L7;
        return null;
    L7:
        if (this.q != null) goto L11;
        ViewGroup r1 = this.p;
        Intrinsics.e(r1);
        this.q = new YYFrameLayout(r1.getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup r2 = this.p;
        if (r2 == null) goto L11;
        r2.addView(this.q, r0);
    L11:
        ViewGroup r3 = this.q;
        Intrinsics.e(r3);
        return r3;
    }

    private final ImGiftHandler$panelCallback$2.a B0() {
        return (ImGiftHandler$panelCallback$2.a) this.s.getValue();
    }

    private final void C0(int r3, String r4) {
        m.d("FTGiftHandler", "handleLoadGiftFail code: " + r3 + ", msg: " + r4, new Object[0]);
        if (this.r.isEmpty() == false) goto L8;
        ImGiftPanel r5 = this.m;
        if (r5 == null) goto L9;
        r5.showError();
        return;
    L9:
        return;
    }

    private final void D0(com.yy.hiyo.wallet.base.revenue.gift.bean.k r4) {
        m.l("FTGiftHandler", "handleLoadGiftSuccess size: " + r4.b().size() + ", isFromCache: " + r4.c(), new Object[0]);
        this.r.clear();
        this.n.setGiftTab(r4.a().a());
        List<GiftItemInfo> r0 = this.r;
        List<GiftItemInfo> r5 = r4.b();
        ArrayList r1 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        GiftItemInfo r2 = (GiftItemInfo) r6.next();
        if (r2 == null) goto L4;
        r1.add(r2);
        goto L4
    L8:
        r0.addAll(r1);
        if (this.r.isEmpty() == false) goto L13;
        ImGiftPanel r7 = this.m;
        if (r7 == null) goto L20;
        r7.e9();
        return;
    L20:
        return;
    L13:
        F0(this.r);
    }

    private final void E0() {
        boolean r0 = false;
        m.l("FTGiftHandler", "openRecharge", new Object[0]);
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putString("gid", this.l.getGameId());
        r2.putString("gameId", this.l.getGameId());
        r2.putString("roomId", this.l.getRoomId());
        int r3 = this.l.getCurrencyType();
        r2.putInt("plugin_type", this.l.getBehavior().l());
        r2.putBoolean("is_on_seat", this.l.getBehavior().R());
        r2.putInt("fromType", 3004);
        r2.putInt("recharge_dialog_act_type", 2);
        if (r3 != 1826) goto L5;
        r0 = true;
    L5:
        r2.putBoolean("crystal_tab", r0);
        r1.setData(r2);
        r1.what = com.yy.appbase.a.a;
        v.r().v(r1);
        com.yy.hiyo.wallet.base.revenue.moneyreport.a r4 = (com.yy.hiyo.wallet.base.revenue.moneyreport.a) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.revenue.moneyreport.a.class);
        ViewType r5 = ViewType.TYPE_DIAMOND_RECHARGE;
        String r6 = this.l.getRoomId();
        Intrinsics.checkNotNullExpressionValue(r6, "handleParam.roomId");
        r4.Ne(r5, "", "", r6);
    }

    private final void F0(List<? extends GiftItemInfo> r10) {
        Map<String, ? extends List<? extends GiftItemInfo>> r0 = new LinkedHashMap();
        GiftItemInfo r1 = this.n.getSelectItem();
        this.n.setSelectItem(null);
        ArrayList r2 = new ArrayList();
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L8;
        Object r4 = r11.next();
        if (((GiftItemInfo) r4).isVisible() == false) goto L4;
        r2.add(r4);
        goto L4
    L8:
        Iterator r12 = r2.iterator();
    L9:
        boolean r5 = true;
        if (r12.hasNext() == false) goto L26;
        GiftItemInfo r3 = (GiftItemInfo) r12.next();
        String r6 = r3.getTabId();
        List<? extends GiftItemInfo> r7 = r0.get(r6);
        if (e0.n(r7) == false) goto L14;
        List<? extends GiftItemInfo> r8 = r7;
    L15:
        if (r8 != null) goto L17;
        r8 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r6, "tab");
        r0.put(r6, r8);
    L17:
        r8.add(r3);
        if (this.n.getSelectItem() != null) goto L9;
        if (r1 != null) goto L21;
    L23:
        r5 = false;
    L24:
        if (r5 == false) goto L9;
        this.n.setSelectItem(r3);
        goto L9
    L21:
        if (r1.getPropsId() != r3.getPropsId()) goto L23;
    L14:
        r8 = null;
        goto L15
    L26:
        Iterator r13 = new CopyOnWriteArraySet(r0.keySet()).iterator();
    L28:
        if (r13.hasNext() == false) goto L59;
        String r9 = (String) r13.next();
        if (r9.length() != 0) goto L32;
        boolean r14 = true;
    L33:
        if (r14 == false) goto L35;
        String r15 = "0";
    L36:
        List<GiftExpandInfo.GiftPanelTabInfo> r16 = this.n.getGiftTab();
        if (r16 == null) goto L46;
        Iterator<T> r17 = r16.iterator();
    L40:
        if (r17.hasNext() == false) goto L44;
        Object r18 = r17.next();
        if (Intrinsics.c(((GiftExpandInfo.GiftPanelTabInfo) r18).getTabId(), r15) == false) goto L40;
    L45:
        GiftExpandInfo.GiftPanelTabInfo r19 = (GiftExpandInfo.GiftPanelTabInfo) r18;
    L47:
        if (r19 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue(r9, "key");
        if (r9.length() != 0) goto L52;
        boolean r20 = true;
    L53:
        if (r20 == false) goto L28;
        if (r0.containsKey(r9) == false) goto L28;
        List<? extends GiftItemInfo> r21 = r0.get(r9);
        if (r21 == null) goto L28;
        r0.remove(r9);
        Intrinsics.checkNotNullExpressionValue(r15, "checkKey");
        r0.put(r15, r21);
        goto L28
    L52:
        r20 = false;
        goto L53
    L48:
        r0.remove(r15);
        goto L28
    L44:
        r18 = null;
        goto L45
    L46:
        r19 = null;
        goto L47
    L35:
        r15 = r9;
        goto L36
    L32:
        r14 = false;
        goto L33
    L59:
        List<GiftExpandInfo.GiftPanelTabInfo> r110 = this.n.getGiftTab();
        if (r110 == null) goto L71;
        Iterator<T> r111 = r110.iterator();
    L63:
        if (r111.hasNext() == false) goto L71;
        GiftExpandInfo.GiftPanelTabInfo r22 = (GiftExpandInfo.GiftPanelTabInfo) r111.next();
        if (this.n.getSelectItem() != null) goto L63;
        ImGiftPanelData r23 = this.n;
        List<? extends GiftItemInfo> r24 = r0.get(r22.getTabId());
        if (r24 == null) goto L69;
        GiftItemInfo r25 = (GiftItemInfo) r.j0(r24);
    L70:
        r23.setSelectItem(r25);
        goto L63
    L69:
        r25 = null;
    L71:
        this.n.setGifts(r0);
    }

    private final void G0() {
        ShowGiftPanelParam r0 = this.o;
        if (r0 == null) goto L21;
        if (r0 == null) goto L6;
        List<b> r1 = r0.getSeatUser();
    L7:
        if (r1 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == true) goto L21;
        if (this.n.getSelectItem() != null) goto L19;
        m.d("FTGiftHandler", "sendImGift no select gift", new Object[0]);
        return;
    L19:
        ShowGiftPanelParam r3 = this.o;
        Intrinsics.e(r3);
        c(new e(r3.getSeatUser(), this.n.getSelectItem(), 3000, this.n.getSelectCount()));
        return;
    L9:
        if (r1.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    L6:
        r1 = null;
    L21:
        m.d("FTGiftHandler", "sendImGift no select user", new Object[0]);
    }

    public static final /* synthetic */ void v0(ImGiftHandler r0, int r1, String r2) {
        r0.C0(r1, r2);
    }

    public static final /* synthetic */ void w0(ImGiftHandler r0, com.yy.hiyo.wallet.base.revenue.gift.bean.k r1) {
        r0.D0(r1);
    }

    public static final /* synthetic */ void x0(ImGiftHandler r0) {
        r0.E0();
    }

    public static final /* synthetic */ void y0(ImGiftHandler r0) {
        r0.G0();
    }

    private final ImGiftHandler$giftListCallback$2.a z0() {
        return (ImGiftHandler$giftListCallback$2.a) this.t.getValue();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public boolean B() {
        ImGiftPanel r0 = this.m;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.V0();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    @NotNull
    protected com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> Y() {
        return z0();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void a0(@NotNull ViewGroup r2) {
        Intrinsics.checkNotNullParameter(r2, "giftLayer");
        this.p = r2;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e, com.yy.hiyo.wallet.prop.common.pannel.y
    public void c(@Nullable e r3) {
        if (r3 == null) goto L4;
        b0(r3, 3);
        return;
    L4:
        m.d("FTGiftHandler", "sendProp param is null", new Object[0]);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void j() {
        ImGiftPanel r0 = this.m;
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void k(@Nullable ShowGiftPanelParam r6) {
        if (A0() != null) goto L6;
        m.d("FTGiftHandler", "showGiftPanel panel is null", new Object[0]);
        return;
    L6:
        this.o = r6;
        if (this.m != null) goto L9;
        ViewGroup r2 = this.p;
        Intrinsics.e(r2);
        this.m = new ImGiftPanel(r2, this.n, B0());
    L9:
        this.c.l(this, z0(), false);
        ImGiftPanel r0 = this.m;
        if (r0 == null) goto L12;
        r0.S3(r6);
    L12:
        F0(this.r);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void m(@NotNull d r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        m.l("FTGiftHandler", "onGiftBroadcast id: " + r3.h().e(), new Object[0]);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void o0(@Nullable GiftItemInfo r1, int r2, @Nullable List<b> r3, int r4, int r5, int r6) {
        ImGiftPanel r7 = this.m;
        if (r7 == null) goto L6;
        r7.hide();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void p0() {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void r(@NotNull GiftPushBroMessage r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
    }
}
