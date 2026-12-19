package com.duowan.hiyo.dress.innner.business.collect;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartLayout;
import com.duowan.hiyo.dress.innner.business.shopcart.ShoppingCartPanel;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.j;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.DataReport;
import net.ihago.money.api.dressup.EReportGiftType;
import net.ihago.money.api.dressup.GiftDataReport;
import net.ihago.money.api.dressup.PurchaseResInfo;
import net.ihago.money.api.dressup.WishList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCollectViewController {

    @NotNull
    private final Context a;

    @Nullable
    private DressCollectWishDialogBehavior b;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.collect.dialog.f c;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.collect.dialog.c d;

    @Nullable
    private h e;

    public DressCollectViewController(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    private final void A(long r4, final Function1<? super List<WishList>, Unit> r6) {
        ArrayList r0 = new ArrayList();
        r0.add(Integer.valueOf(CommodityType.CommodityTypePersonalDecorate.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMakeUp.getValue()));
        r0.add(Integer.valueOf(CommodityType.CommodityTypeMount.getValue()));
        ((com.duowan.hiyo.dress.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.c.class)).e3(r4, r0, new DressCollectViewController$updateCollectionsData$1(r6));
    }

    public static /* synthetic */ void a(DressCollectViewController r0, ShoppingCartPanel r1, long r2, View r4) {
        r(r0, r1, r2, r4);
    }

    public static /* synthetic */ void b(DressCollectViewController r0, DialogInterface r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void c(DressCollectViewController r0, ShoppingCartPanel r1, long r2, View r4) {
        v(r0, r1, r2, r4);
    }

    public static /* synthetic */ void d(DressCollectViewController r0, DialogInterface r1) {
        x(r0, r1);
    }

    public static /* synthetic */ boolean e(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        return w(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean f(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        return s(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void g(DressCollectViewController r0, ShoppingCartData r1, ShoppingCartLayout r2, long r3, Function0 r5) {
        r0.m(r1, r2, r3, r5);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.collect.dialog.c h(DressCollectViewController r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.collect.dialog.f i(DressCollectViewController r0) {
        return r0.c;
    }

    public static final /* synthetic */ DressCollectWishDialogBehavior j(DressCollectViewController r0) {
        return r0.b;
    }

    public static final /* synthetic */ void k(DressCollectViewController r0, com.duowan.hiyo.dress.innner.business.collect.dialog.f r1, List r2) {
        r0.z(r1, r2);
    }

    public static final /* synthetic */ void l(DressCollectViewController r0, long r1, Function1 r3) {
        r0.A(r1, r3);
    }

    private final void m(final ShoppingCartData r13, final ShoppingCartLayout r14, long r15, final Function0<Unit> r17) {
        GiftDataReport.Builder r2 = new GiftDataReport.Builder().gift_type(Integer.valueOf(EReportGiftType.REPORT_CHOSE_PEOPLE.getValue())).send_role(2L).recv_role(2L);
        com.duowan.hiyo.dress.base.bean.e r3 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN();
        if (TextUtils.isEmpty(r3.a()) == true) goto L27;
        j r4 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        Boolean r6 = null;
        if (r4 == null) goto L7;
        String r7 = r4.e();
    L9:
        if (Intrinsics.c(r7, r3.a()) == false) goto L27;
        if (r4 == null) goto L14;
        h1 r8 = r4.T2();
        if (r8 == null) goto L14;
        Boolean r9 = Boolean.valueOf(r8.Fa(com.yy.appbase.account.b.n()));
    L16:
        if (com.yy.appbase.extension.a.a(r9) == false) goto L18;
        r2.send_role(1L);
    L18:
        if (r4 == null) goto L24;
        h1 r5 = r4.T2();
        if (r5 == null) goto L24;
        r6 = Boolean.valueOf(r5.Fa(r15));
    L24:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L27;
        r2.recv_role(1L);
    L14:
        r9 = null;
        goto L16
    L7:
        r7 = null;
    L27:
        DataReport.Builder r10 = new DataReport.Builder().gid(r3.b());
        String r11 = r3.a();
        if (r11 != null) goto L30;
        r11 = "";
    L30:
        DataReport r12 = r10.room_id(r11).build();
        GiftDataReport r16 = r2.build();
        Intrinsics.checkNotNullExpressionValue(r16, "report.build()");
        Intrinsics.checkNotNullExpressionValue(r12, "dataReport");
        p(r15, r16, r12, r13, new DressCollectViewController$buySelectedInCart$1(r14, r17), new DressCollectViewController$buySelectedInCart$2(r13, r14, r17), new DressCollectViewController$buySelectedInCart$3(r13, this));
    }

    private final h o() {
        if (this.e != null) goto L5;
        this.e = new h(this.a);
    L5:
        h r0 = this.e;
        Intrinsics.e(r0);
        return r0;
    }

    private final void p(long r11, GiftDataReport r13, DataReport r14, ShoppingCartData r15, Function1<? super List<PurchaseResInfo>, Unit> r16, Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r17, Function1<? super List<com.duowan.hiyo.dress.innner.service.c>, Unit> r18) {
        com.duowan.hiyo.dress.innner.service.pay.a r1 = (com.duowan.hiyo.dress.innner.service.pay.a) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.service.pay.a.class);
        if (com.yy.appbase.account.b.n() != r11) goto L5;
        r1.r7(r15, r14, r16, r17, r18);
        return;
    L5:
        r1.eu(r11, r13, r14, r15, r16, r17, r18);
    }

    private static final void r(final DressCollectViewController r8, ShoppingCartPanel r9, final long r10, View r12) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$shoppingCartPanel");
        if ((r12 instanceof ViewGroup) == false) goto L16;
        DressCollectWishDialogBehavior r0 = r8.b;
        if (r0 == null) goto L17;
        Intrinsics.e(r0);
        final ShoppingCartData r3 = r0.h().getShoppingCartListData().d();
        ViewGroup r2 = (ViewGroup) r12;
        boolean r13 = true;
        if (r10 == com.yy.appbase.account.b.n()) goto L9;
        boolean r4 = true;
    L10:
        com.duowan.hiyo.dress.innner.business.hiido.e r1 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        r9.e(r2, r3, r4, r1.r(), new DressCollectViewController$showCollectWishFullDialog$1$1(r8, r3, r10));
        if (r10 != com.yy.appbase.account.b.n()) goto L14;
        r13 = false;
    L14:
        r1.e(r13);
        return;
    L9:
        r4 = false;
        goto L10
    L17:
        return;
    }

    private static final boolean s(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "$shoppingCartPanel");
        return r0.d();
    }

    private static final void t(DressCollectViewController r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b = null;
        r0.d = null;
    }

    private static final void v(final DressCollectViewController r7, ShoppingCartPanel r8, final long r9, View r11) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$shoppingCartPanel");
        if ((r11 instanceof ViewGroup) == false) goto L12;
        DressCollectWishDialogBehavior r0 = r7.b;
        if (r0 == null) goto L13;
        Intrinsics.e(r0);
        final ShoppingCartData r3 = r0.h().getShoppingCartListData().d();
        ViewGroup r2 = (ViewGroup) r11;
        if (r9 == com.yy.appbase.account.b.n()) goto L9;
        boolean r4 = true;
    L10:
        com.duowan.hiyo.dress.innner.business.hiido.e r12 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        r8.e(r2, r3, r4, r12.q(), new DressCollectViewController$showCollectWishHalfDialog$1$1(r7, r3, r9));
        r12.g();
        return;
    L9:
        r4 = false;
        goto L10
    L13:
        return;
    }

    private static final boolean w(ShoppingCartPanel r0, DialogInterface r1, int r2, KeyEvent r3) {
        Intrinsics.checkNotNullParameter(r0, "$shoppingCartPanel");
        return r0.d();
    }

    private static final void x(DressCollectViewController r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c = null;
        r0.b = null;
    }

    private final void z(com.duowan.hiyo.dress.innner.business.collect.dialog.f r3, List<WishList> r4) {
        DressCollectWishDialogBehavior r0 = this.b;
        if (r0 == null) goto L6;
        r0.h().setWishList(r4);
        r3.C(r0.h(), r0.f());
        return;
    }

    public final void n() {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    @NotNull
    public final com.duowan.hiyo.dress.innner.business.collect.dialog.c q(final long r5) {
        this.b = new DressCollectWishDialogBehavior(r5);
        final ShoppingCartPanel r0 = new ShoppingCartPanel();
        this.d = new com.duowan.hiyo.dress.innner.business.collect.dialog.c.a(this.a).o(new d(this, r0, r5)).n(new e(r0)).i(new f(this)).k(R.style.alpha_dialog_anim).a();
        com.yy.appbase.user.c.a.a(r5, new DressCollectViewController$showCollectWishFullDialog$4(this));
        o().x(this.d);
        com.duowan.hiyo.dress.innner.business.hiido.e r1 = com.duowan.hiyo.dress.innner.business.hiido.e.a;
        if (com.yy.appbase.account.b.n() != r5) goto L5;
        boolean r6 = true;
    L6:
        r1.u0(r6);
        com.duowan.hiyo.dress.innner.business.collect.dialog.c r7 = this.d;
        Intrinsics.e(r7);
        return r7;
    L5:
        r6 = false;
        goto L6
    }

    public final void u(final long r4, @NotNull List<WishList> r6) {
        Intrinsics.checkNotNullParameter(r6, "wishList");
        this.b = new DressCollectWishDialogBehavior(r4);
        final ShoppingCartPanel r0 = new ShoppingCartPanel();
        com.duowan.hiyo.dress.innner.business.collect.dialog.f r1 = new com.duowan.hiyo.dress.innner.business.collect.dialog.f.a(this.a).o(new a(this, r0, r4)).n(new b(r0)).i(new c(this)).k(R.style.bottom_dialog_anim).a();
        this.c = r1;
        Intrinsics.e(r1);
        z(r1, r6);
        com.yy.appbase.user.c.a.a(r4, new DressCollectViewController$showCollectWishHalfDialog$4(this));
        o().x(this.c);
        com.duowan.hiyo.dress.innner.business.hiido.e.a.v0();
    }

    public final void y(@NotNull com.duowan.hiyo.dress.innner.business.collect.dialog.c r3, @NotNull List<WishList> r4) {
        Intrinsics.checkNotNullParameter(r3, "dialog");
        Intrinsics.checkNotNullParameter(r4, "wishList");
        DressCollectWishDialogBehavior r0 = this.b;
        if (r0 == null) goto L6;
        r0.h().setWishList(r4);
        r3.C(r0.h(), r0.f());
        return;
    }
}
