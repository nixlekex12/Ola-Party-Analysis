package com.duowan.hiyo.dress.innner.business.send;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.g;
import com.duowan.hiyo.dress.innner.business.mall.detail.desc.DressProductIntroDialog;
import com.duowan.hiyo.dress.innner.business.send.dialog.DressMallFriendsListDialog;
import com.duowan.hiyo.dress.innner.business.send.dialog.DressReceiveCommodityDialog;
import com.duowan.hiyo.dress.innner.business.send.dialog.mall.DressMallSelectDialog;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartPanel;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import commodity.CommodityType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.DataReport;
import net.ihago.money.api.dressup.EReportGiftType;
import net.ihago.money.api.dressup.GiftDataReport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressSendViewController {

    @NotNull
    private final Context a;

    @Nullable
    private FriendInfoList b;

    @Nullable
    private DressMallFriendsListDialog c;

    @Nullable
    private DressSendBehavior d;

    @Nullable
    private h e;
    private boolean f;

    public DressSendViewController(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    private static final void A(DressSendViewController r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d = null;
    }

    public static /* synthetic */ void a(DressSendViewController r0, DialogInterface r1) {
        A(r0, r1);
    }

    public static /* synthetic */ void b(Function0 r0, DialogInterface r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void c(DressSendViewController r0, List r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void d(DressSendViewController r0, ShoppingCartPanel r1, long r2, View r4) {
        y(r0, r1, r2, r4);
    }

    public static /* synthetic */ boolean e(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        return z(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void f(DressSendViewController r0, ShoppingCartData r1, ShoppingCartLayout r2, long r3) {
        r0.k(r1, r2, r3);
    }

    public static final /* synthetic */ h g(DressSendViewController r0) {
        return r0.n();
    }

    public static final /* synthetic */ DressSendBehavior h(DressSendViewController r0) {
        return r0.d;
    }

    public static final /* synthetic */ void i(DressSendViewController r0, CommodityItem r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void j(DressSendViewController r0, UserInfoKS r1, ShoppingCartData r2) {
        r0.s(r1, r2);
    }

    private final void k(final ShoppingCartData r12, final ShoppingCartLayout r13, long r14) {
        com.duowan.hiyo.dress.innner.service.pay.a r2 = (com.duowan.hiyo.dress.innner.service.pay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.pay.a.class);
        GiftDataReport.Builder r1 = new GiftDataReport.Builder().gift_type(Integer.valueOf(EReportGiftType.REPORT_CHOSE_PEOPLE.getValue())).send_role(2L).recv_role(2L);
        com.duowan.hiyo.dress.base.bean.e r3 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        if (TextUtils.isEmpty(r3.a()) == true) goto L25;
        j r4 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        Boolean r5 = null;
        if (r4 == null) goto L7;
        String r6 = r4.e();
    L9:
        if (Intrinsics.c(r6, r3.a()) == false) goto L25;
        if (r4 == null) goto L14;
        h1 r7 = r4.T2();
        if (r7 == null) goto L14;
        Boolean r8 = Boolean.valueOf(r7.Fa(com.yy.appbase.account.b.n()));
    L16:
        if (com.yy.appbase.extension.a.a(r8) == false) goto L18;
        r1.send_role(1L);
    L18:
        if (r4 == null) goto L23;
        h1 r9 = r4.T2();
        if (r9 == null) goto L23;
        r5 = Boolean.valueOf(r9.Fa(r14));
    L23:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L25;
        r1.recv_role(1L);
    L14:
        r8 = null;
        goto L16
    L7:
        r6 = null;
    L25:
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        DataReport r10 = new DataReport.Builder().gid(r0.b()).room_id(r0.a()).build();
        GiftDataReport r11 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r11, "report.build()");
        Intrinsics.checkNotNullExpressionValue(r10, "dataReport");
        r2.eu(r14, r11, r10, r12, new DressSendViewController$buySelectedInCart$1(r13), new DressSendViewController$buySelectedInCart$2(r12, r13), new DressSendViewController$buySelectedInCart$3(r12, this));
    }

    private final h n() {
        if (this.e != null) goto L5;
        this.e = new h(this.a);
    L5:
        h r0 = this.e;
        Intrinsics.e(r0);
        return r0;
    }

    private final void o(CommodityItem r19) {
        g r15 = new g(r19.getIdKey().a(), 0, 0, false, r19.getIdKey().b(), true, false, 8, null, null, 846, null);
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).gw(r15);
    }

    private final void p(List<com.duowan.hiyo.dress.base.bean.h> r19) {
        if (r19.isEmpty() == false) goto L6;
        m.d(com.yy.appbase.extensions.b.a(this), "jumpToDressPage list is empty!", new Object[0]);
        return;
    L6:
        com.duowan.hiyo.dress.base.bean.h r1 = r19.get(0);
        Iterator<T> r0 = r19.iterator();
    L8:
        if (r0.hasNext() == false) goto L12;
        com.duowan.hiyo.dress.base.bean.h r2 = (com.duowan.hiyo.dress.base.bean.h) r0.next();
        if (r2.b() <= r1.b()) goto L8;
        r1 = r2;
        goto L8
    L12:
        com.duowan.hiyo.dress.base.bean.h r3 = r1;
        g r4 = new g(r3.a().getIdKey().a(), 0, 0, false, r3.a().getIdKey().b(), true, false, 8, null, null, 846, null);
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).gw(r4);
    }

    private final void q() {
        FriendInfoList r0 = ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
        this.b = r0;
        if (r0 == null) goto L6;
        com.yy.base.event.kvo.a.e(r0, this);
        com.yy.base.event.kvo.a.c(r0, this);
        return;
    }

    private final void r(int r8, String r9) {
        com.duowan.hiyo.dress.base.bean.d r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud();
        com.duowan.hiyo.dress.innner.business.hiido.e r1 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        int r2 = r0.a().c();
        String r3 = r0.a().b();
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r1.i(r2, r3, r8, r9, true);
    }

    private final void s(final UserInfoKS r12, ShoppingCartData r13) {
        GiftDataReport.Builder r1 = new GiftDataReport.Builder().gift_type(Integer.valueOf(EReportGiftType.REPORT_CHOSE_DRESSUP.getValue())).send_role(2L).recv_role(2L);
        com.duowan.hiyo.dress.base.bean.e r2 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        if (TextUtils.isEmpty(r2.a()) == true) goto L25;
        j r3 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        Boolean r4 = null;
        if (r3 == null) goto L7;
        String r5 = r3.e();
    L9:
        if (Intrinsics.c(r5, r2.a()) == false) goto L25;
        if (r3 == null) goto L14;
        h1 r6 = r3.T2();
        if (r6 == null) goto L14;
        Boolean r7 = Boolean.valueOf(r6.Fa(com.yy.appbase.account.b.n()));
    L16:
        if (com.yy.appbase.extension.a.a(r7) == false) goto L18;
        r1.send_role(1L);
    L18:
        if (r3 == null) goto L23;
        h1 r8 = r3.T2();
        if (r8 == null) goto L23;
        r4 = Boolean.valueOf(r8.Fa(r12.uid));
    L23:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L25;
        r1.recv_role(1L);
    L14:
        r7 = null;
        goto L16
    L7:
        r5 = null;
    L25:
        com.duowan.hiyo.dress.base.bean.e r0 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        DataReport r9 = new DataReport.Builder().gid(r0.b()).room_id(r0.a()).build();
        com.duowan.hiyo.dress.innner.service.pay.a r10 = (com.duowan.hiyo.dress.innner.service.pay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.pay.a.class);
        long r11 = r12.uid;
        GiftDataReport r14 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r14, "report.build()");
        Intrinsics.checkNotNullExpressionValue(r9, "dataReport");
        r10.eu(r11, r14, r9, r13, new DressSendViewController$reqBatchGift$1(r12), DressSendViewController$reqBatchGift$2.INSTANCE, new DressSendViewController$reqBatchGift$3(this));
    }

    private static final void v(DressSendViewController r0, List r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$list");
        r0.p(r1);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.Z(((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
    }

    private static final void w(Function0 r0, DialogInterface r1) {
        if (r0 == null) goto L5;
        r0.invoke();
        return;
    }

    private static final void y(final DressSendViewController r9, ShoppingCartPanel r10, final long r11, View r13) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$shoppingCartPanel");
        if ((r13 instanceof ViewGroup) == false) goto L8;
        DressSendBehavior r0 = r9.d;
        if (r0 == null) goto L9;
        Intrinsics.e(r0);
        final ShoppingCartData r3 = r0.k().getShoppingCartListData().d();
        ShoppingCartPanel.f(r10, (ViewGroup) r13, r3, true, null, new DressSendViewController$showSelectCommodityDialog$dialog$1$1(r9, r3, r11), 8, null);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.C(((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
        return;
    L9:
        return;
    }

    private static final boolean z(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "$shoppingCartPanel");
        return r0.d();
    }

    public final void B(long r9, @NotNull CommodityItem r11) {
        Intrinsics.checkNotNullParameter(r11, "commodity");
        if (this.f == false) goto L5;
        return;
    L5:
        DressProductIntroDialog r1 = new DressProductIntroDialog.a(this.a).n(new DressSendViewController$showSendMountDialog$dialog$1(this)).l();
        r1.y(r9, r11);
        n().x(r1);
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        HashMap r6 = new HashMap();
        ((g0) ServiceManagerProxy.getService(g0.class)).mD(r2, true, true, -1, r6, null);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.l();
    }

    public final void l() {
        this.f = true;
        this.d = null;
        n().a();
        this.e = null;
    }

    @Nullable
    public final h m() {
        return this.e;
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public final void onFriendsList(@Nullable com.yy.base.event.kvo.b r2) {
        if (r2 == null) goto L4;
        FriendInfoList r3 = (FriendInfoList) r2.t();
    L5:
        DressMallFriendsListDialog r0 = this.c;
        if (r0 == null) goto L13;
        if (r3 == null) goto L10;
        List<com.yy.hiyo.relation.base.friend.data.a> r4 = r3.getFriendList();
        if (r4 == null) goto L10;
    L11:
        r0.C(r4);
        return;
    L10:
        r4 = r.m();
        goto L11
    L13:
        return;
    L4:
        r3 = null;
        goto L5
    }

    public final void t(@NotNull final ShoppingCartData r4, @NotNull final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "shopData");
        Intrinsics.checkNotNullParameter(r5, "onClick");
        m.l(com.yy.appbase.extensions.b.a(this), "showFriendsListDialog", new Object[0]);
        this.c = new DressMallFriendsListDialog.a(this.a).n(new DressSendViewController$showFriendsListDialog$1(r5, this, r4)).k(R.style.bottom_dialog_anim).a();
        q();
        n().x(this.c);
    }

    public final void u(@NotNull UserInfo r3, @NotNull final List<com.duowan.hiyo.dress.base.bean.h> r4, @Nullable final Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "sender");
        Intrinsics.checkNotNullParameter(r4, "list");
        if (this.f == false) goto L8;
        if (r5 == null) goto L15;
        r5.invoke();
        return;
    L15:
        return;
    L8:
        if (r4.isEmpty() == false) goto L13;
        m.d(com.yy.appbase.extensions.b.a(this), "showReceiveDressDialog error list is empty!", new Object[0]);
        if (r5 == null) goto L16;
        r5.invoke();
        return;
    L16:
        return;
    L13:
        DressReceiveCommodityDialog r6 = new DressReceiveCommodityDialog.a(this.a).o(new a(this, r4)).n(new b(r5)).k(R.style.bottom_dialog_anim).a();
        r6.B(r3, r4);
        n().x(r6);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.a0(((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b());
    }

    public final void x(final long r5, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "actId");
        this.d = new DressSendBehavior(r5);
        final ShoppingCartPanel r0 = new ShoppingCartPanel();
        final DressMallSelectDialog r1 = new DressMallSelectDialog.a(this.a).p(new c(this, r0, r5)).n(new d(r0)).o(DressSendViewController$showSelectCommodityDialog$dialog$3.INSTANCE).i(new e(this)).k(R.style.bottom_dialog_anim).a();
        DressSendBehavior r2 = this.d;
        if (r2 == null) goto L5;
        r2.k().setCurSelectedCategory(CommodityType.CommodityTypePersonalDecorate.getValue());
        r1.I(r2.k(), r2.i());
    L5:
        UserInfoKS r3 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5);
        Intrinsics.checkNotNullExpressionValue(r3, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (TextUtils.isEmpty(r3.avatar) == true) goto L8;
    L10:
        r1.N(r3);
    L11:
        n().x(r1);
        r(r7, r8);
        return;
    L8:
        if (TextUtils.isEmpty(r3.nick) == false) goto L10;
        com.yy.appbase.user.c.a.a(r5, new DressSendViewController$showSelectCommodityDialog$2(r1));
        goto L11
    }
}
