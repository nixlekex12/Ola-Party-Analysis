package com.duowan.hiyo.dress.innner.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.duowan.hiyo.dress.databinding.j0;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectData;
import com.duowan.hiyo.dress.innner.business.coupons.select.b;
import com.duowan.hiyo.dress.innner.business.coupons.select.d;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.a;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPriceView extends YYConstraintLayout {
    private int d;

    @NotNull
    private final j0 f;

    @NotNull
    private final j g;

    @Nullable
    private DressCouponSelectData h;
    private long i;
    private long j;

    @Nullable
    private b k;
    private boolean l;

    @JvmOverloads
    public DressPriceView(@NotNull final Context r18, @Nullable AttributeSet r19) {
        Intrinsics.checkNotNullParameter(r18, "context");
        super(r18, r19);
        this.d = 1;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        LayoutInflater r0 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "from(context)");     // Catch: Exception -> L5
        j0 r1 = j0.b(r0, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Lay…CartViewBinding::inflate)");
        this.f = r1;
        this.g = k.b(new DressPriceView$kvoBinder$2(this));
        YYTextView r3 = r1.i;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.originPrice");
        com.yy.weight.extensions.k.H(r3);
        YYTextView r5 = r1.f;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.discountPrice");
        com.yy.weight.extensions.k.H(r5);
        YYTextView r6 = r1.l;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.totalPrice");
        com.yy.weight.extensions.k.H(r6);
        com.yy.weight.extensions.k.k(r1.h, 0, new AnonymousClass1(this, r18), 1, null);
        com.yy.weight.extensions.k.k(r1.f, 0, new AnonymousClass2(this, r18), 1, null);
        com.yy.weight.extensions.k.k(r1.g, 0, new AnonymousClass3(this, r18), 1, null);
        com.yy.weight.extensions.k.k(r1.d, 0, new AnonymousClass4(this, r18), 1, null);
        return;
    L5:
        e = move-exception;
        c.b.a(r4, e);
        LayoutInflater r2 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r1 = j0.b(r2, this);
        goto L7
    }

    private final void B3() {
        z3();
        DressCouponSelectData r0 = this.h;
        if (r0 == null) goto L10;
        ShoppingCartData r1 = r0.getCartData();
        if (r1 == null) goto L11;
        a<CartItem> r2 = r1.getSelectCartList();
        if (r2 == null) goto L12;
        L3(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void C3() {
        StringBuilder r0 = new StringBuilder();
        r0.append("reloadCoupons ");
        DressCouponSelectData r1 = this.h;
        if (r1 == null) goto L7;
        ShoppingCartData r2 = r1.getCartData();
        if (r2 == null) goto L7;
        Integer r3 = r2.getReloadCoupons();
    L8:
        r0.append(r3);
        m.l("FTDressPriceView", r0.toString(), new Object[0]);
        DressCouponSelectData r4 = this.h;
        if (r4 == null) goto L12;
        ((com.duowan.hiyo.dress.innner.business.coupons.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.b.class)).Zd(r4.getCartData(), new DressPriceView$reloadCoupons$1$1(this));
        return;
    L12:
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void D3() {
        YYTextView r0 = this.f.l;
        DressCouponSelectData r1 = this.h;
        if (r1 == null) goto L7;
        ShoppingCartData r2 = r1.getCartData();
        if (r2 == null) goto L7;
        a<CartItem> r3 = r2.getSelectCartList();
    L8:
        r0.setText(y3(r3));
        YYImageView r4 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.discountPriceIcon");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.discountPrice");
        com.yy.weight.extensions.k.E(r5);
        this.f.d.setText(x0.k(R.string.dress_coupon_cart_has_no_coupons));
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void H3() {
        YYTextView r0 = this.f.l;
        DressCouponSelectData r1 = this.h;
        if (r1 == null) goto L7;
        ShoppingCartData r2 = r1.getCartData();
        if (r2 == null) goto L7;
        a<CartItem> r3 = r2.getSelectCartList();
    L8:
        r0.setText(y3(r3));
        YYImageView r4 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.discountPriceIcon");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.discountPrice");
        com.yy.weight.extensions.k.E(r5);
        this.f.d.setText(x0.k(R.string.dress_coupon_cart_no_use_coupons));
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void J3() {
        if (this.l == false) goto L5;
        return;
    L5:
        DressCouponSelectData r0 = this.h;
        boolean r1 = false;
        if (r0 == null) goto L12;
        List<b> r2 = r0.getCoupons();
        if (r2 == null) goto L12;
        if (r2.isEmpty() != true) goto L12;
        r1 = true;
    L12:
        if (r1 == false) goto L15;
        setForbidCoupon(true);
        YYConstraintLayout r3 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.couponArea");
        com.yy.weight.extensions.k.E(r3);
        return;
    L15:
        DressCouponSelectData r4 = this.h;
        d r5 = null;
        if (r4 == null) goto L18;
        d r6 = r4.getSelectItem();
    L19:
        if (r6 == null) goto L24;
        DressCouponSelectData r7 = this.h;
        if (r7 == null) goto L23;
        r5 = r7.getSelectItem();
    L23:
        Intrinsics.e(r5);
        K3(r5);
        return;
    L24:
        D3();
        return;
    L18:
        r6 = null;
        goto L19
    }

    private final void K3(d r7) {
        if ((r7 instanceof com.duowan.hiyo.dress.innner.business.coupons.select.c) == false) goto L6;
        H3();
        return;
    L6:
        Intrinsics.f(r7, "null cannot be cast to non-null type com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectItem");
        b r8 = (b) r7;
        this.f.d.setText(r8.b().getName());
        YYImageView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.discountPriceIcon");
        com.yy.weight.extensions.k.Y(r0);
        YYTextView r1 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.discountPrice");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.f.f;
        long r3 = 0 - r8.c();
        s0 r4 = s0.a;
        r2.setText(r4.c(r3));
        this.f.l.setText(r4.c(this.j - r8.c()));
        com.duowan.hiyo.dress.innner.business.hiido.c.a.a(r8.b().getKey().b(), this.d);
    }

    private final void L3(List<CartItem> r5) {
        if (this.l == false) goto L5;
        this.f.l.setText(y3(r5));
    L6:
        int r0 = this.d;
        if (r0 != 1) goto L9;
    L10:
        YYTextView r1 = this.f.o;
        if (r5.size() <= 1) goto L13;
        int r2 = R.string.dress_mall_shopping_cart_sel_num_multi;
    L14:
        r1.setText(x0.l(r2, new Object[]{Integer.valueOf(r5.size())}));
        return;
    L13:
        r2 = R.string.dress_mall_shopping_cart_sel_num_single;
        goto L14
    L9:
        if (r0 == 3) goto L10;
        return;
    L5:
        this.f.i.setText(y3(r5));
        this.f.l.setText(y3(r5));
        J3();
        goto L6
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.g.getValue();
    }

    @KvoMethodAnnotation(name = "kvo_selectCartList", sourceClass = ShoppingCartData.class)
    private final void onCartSelectChanged(final com.yy.base.event.kvo.b r2) {
        com.yy.weight.extensions.k.w(this, new C29271(r2, this));
    }

    public static final /* synthetic */ DressCouponSelectData r3(DressPriceView r0) {
        return r0.h;
    }

    public static final /* synthetic */ void s3(DressPriceView r0, Context r1) {
        r0.w3(r1);
    }

    private final void setData(DressCouponSelectData r4) {
        DressCouponSelectData r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        this.h = r4;
        if (this.l == false) goto L10;
    L12:
        setForbidCoupon(true);
        YYConstraintLayout r5 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.couponArea");
        com.yy.weight.extensions.k.E(r5);
    L13:
        B3();
        return;
    L10:
        if ((!r4.getCoupons().isEmpty()) == false) goto L12;
        YYConstraintLayout r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.couponArea");
        com.yy.weight.extensions.k.Y(r1);
        getKvoBinder().d(r4);
        goto L13
    L5:
        if (Intrinsics.c(r0, r4) == true) goto L7;
        getKvoBinder().a();
        goto L7
    }

    public static final /* synthetic */ void t3(DressPriceView r0) {
        r0.z3();
    }

    public static final /* synthetic */ void u3(DressPriceView r0, DressCouponSelectData r1) {
        r0.setData(r1);
    }

    public static final /* synthetic */ void v3(DressPriceView r0, List r1) {
        r0.L3(r1);
    }

    private final void w3(Context r6) {
        DressCouponSelectData r0 = this.h;
        if (r0 == null) goto L20;
        b r1 = null;
        if (r0 == null) goto L7;
        d r2 = r0.getSelectItem();
    L9:
        if ((r2 instanceof b) == false) goto L11;
        r1 = (b) r2;
    L11:
        if (r1 == null) goto L17;
        DressCouponItem r3 = r1.b();
        if (r3 == null) goto L17;
        com.duowan.hiyo.virtualmall.resource.a r4 = r3.getKey();
        if (r4 == null) goto L17;
        long r5 = r4.b();
    L18:
        com.duowan.hiyo.dress.innner.business.hiido.c.a.j(r5, this.d);
        ((com.duowan.hiyo.dress.innner.business.coupons.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.b.class)).Td(r6, r0, this.d, new DressPriceView$openSelectDialog$1$1(this));
        return;
    L17:
        r5 = 0;
        goto L18
    L7:
        r2 = null;
        goto L9
    }

    private final String y3(List<CartItem> r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L11;
        return "0";
    L11:
        long r1 = 0;
        Iterator<T> r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L19;
        CartItem r2 = (CartItem) r6.next();
        if (r2.getItemUiState().getOpenAutoRenewal() == false) goto L17;
        long r3 = r2.discountPrice();
    L18:
        r1 = r1 + r3;
        goto L13
    L17:
        r3 = r2.originPrice();
        goto L18
    L19:
        this.j = r1;
        return s0.a.c(r1);
    L4:
        if (r5.isEmpty() == true) goto L7;
        r0 = false;
        goto L8
    }

    private final void z3() {
        DressCouponSelectData r0 = this.h;
        if (r0 == null) goto L6;
        ((com.duowan.hiyo.dress.innner.business.coupons.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.b.class)).Z3(r0, this.k);
        return;
    }

    public final boolean getForbidCoupon() {
        return this.l;
    }

    public final int getSource() {
        return this.d;
    }

    @Nullable
    public final b getUseSelectCoupon() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @KvoMethodAnnotation(name = "kco_selectItem", sourceClass = DressCouponSelectData.class, thread = 1)
    public final void onCouponSelectChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        J3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getKvoBinder().a();
    }

    @KvoMethodAnnotation(name = "openAutoRenewal", sourceClass = ItemUiState.class, thread = 1)
    public final void onPriceSelectedChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == true) goto L6;
        B3();
        return;
    }

    @KvoMethodAnnotation(name = "kco_reloadCoupons", sourceClass = ShoppingCartData.class, thread = 1)
    public final void onReloadCoupons(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (r2.i() == true) goto L6;
        C3();
        return;
    }

    public final void setForbidCoupon(boolean r2) {
        this.l = r2;
        YYConstraintLayout r3 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "vb.couponArea");
        com.yy.weight.extensions.k.E(r3);
    }

    public final void setShoppingData(@NotNull ShoppingCartData r5) {
        Intrinsics.checkNotNullParameter(r5, "shopData");
        getKvoBinder().d(r5);
        Iterator<T> r0 = r5.getCartList().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        CartItem r1 = (CartItem) r0.next();
        getKvoBinder().e(r1.getMallItem().getKey().toString(), r1.getItemUiState());
        goto L4
    L6:
        ((com.duowan.hiyo.dress.innner.business.coupons.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.b.class)).Zd(r5, new C29282(this));
    }

    public final void setSource(int r1) {
        this.d = r1;
    }

    public final void setTotalPrice(long r4) {
        if (this.i == r4) goto L6;
        this.i = r4;
        B3();
        return;
    }

    public final void setUseSelectCoupon(@Nullable b r1) {
        this.k = r1;
    }

    public final void setValidTime(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "validTime");
        this.f.o.setText(r2);
    }
}
