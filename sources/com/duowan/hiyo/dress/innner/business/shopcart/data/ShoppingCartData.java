package com.duowan.hiyo.dress.innner.business.shopcart.data;

import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.c;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ShoppingCartData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final com.yy.base.event.kvo.list.a<CartItem> _cartList;

    @KvoFieldAnnotation(name = "kvo_cartList")
    @NotNull
    private final List<CartItem> cartList;

    @KvoFieldAnnotation(name = "hasUnBuyDress")
    private boolean hasUnBuyDress;

    @KvoFieldAnnotation(name = "kco_reloadCoupons")
    @Nullable
    private Integer reloadCoupons;

    @KvoFieldAnnotation(name = "kvo_selectCartList")
    @NotNull
    private com.yy.base.event.kvo.list.a<CartItem> selectCartList;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.coupons.select.b selectCoupon;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final ShoppingCartData a(@NotNull MallItem r10, @NotNull ItemUiState r11) {
            Intrinsics.checkNotNullParameter(r10, "mallItem");
            Intrinsics.checkNotNullParameter(r11, "itemUiState");
            SelectState r4 = new SelectState();
            r4.setSelected(true);
            CartItem r0 = new CartItem(r10.getKey(), null, r4, r10, r11, 2, null);
            ShoppingCartData r12 = new ShoppingCartData();
            r12.addToCart(r.e(r0));
            return r12;
        }
    }

    static {
        Companion = new a(null);
    }

    public ShoppingCartData() {
        com.yy.base.event.kvo.list.a<CartItem> r0 = new com.yy.base.event.kvo.list.a(this, "kvo_cartList");
        this._cartList = r0;
        this.cartList = r0;
        this.selectCartList = new com.yy.base.event.kvo.list.a(this, "kvo_selectCartList");
    }

    public static final /* synthetic */ com.yy.base.event.kvo.list.a access$get_cartList$p(ShoppingCartData r0) {
        return r0._cartList;
    }

    public final void addToCart(@NotNull final List<CartItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "itemList");
        k.w(this, new AnonymousClass1(r2, this));
    }

    public final void clear() {
        this._cartList.clear();
        this.selectCartList.clear();
        setHasUnBuyDress(false);
    }

    @NotNull
    public final List<CartItem> getCartList() {
        return this.cartList;
    }

    public final boolean getHasUnBuyDress() {
        return this.hasUnBuyDress;
    }

    @Nullable
    public final Integer getReloadCoupons() {
        return this.reloadCoupons;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<CartItem> getSelectCartList() {
        return this.selectCartList;
    }

    @Nullable
    public final com.duowan.hiyo.dress.innner.business.coupons.select.b getSelectCoupon() {
        return this.selectCoupon;
    }

    public final void onSelectChanged(@NotNull CartItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        r3.getSelected().setSelected(!r3.getSelected().getSelected());
        if (r3.getSelected().getSelected() == false) goto L5;
        this.selectCartList.add(r3);
        return;
    L5:
        this.selectCartList.remove(r3);
    }

    public final void removeFromCart(@NotNull final List<c> r3) {
        Intrinsics.checkNotNullParameter(r3, "commodities");
        r.H(this._cartList, new C29261(r3));
        r.H(this.selectCartList, new AnonymousClass2(r3));
        setHasUnBuyDress(!this._cartList.isEmpty());
    }

    public final void setCarts(@NotNull List<CartItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "carts");
        this._cartList.d(r5);
        com.yy.base.event.kvo.list.a<CartItem> r6 = this.selectCartList;
        com.yy.base.event.kvo.list.a<CartItem> r0 = this._cartList;
        ArrayList r1 = new ArrayList();
        Iterator<CartItem> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        CartItem r3 = r2.next();
        if (r3.getSelected().getSelected() == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        r6.d(r1);
        setHasUnBuyDress(!this._cartList.isEmpty());
    }

    public final void setHasUnBuyDress(boolean r2) {
        setValue("hasUnBuyDress", Boolean.valueOf(r2));
    }

    public final void setReloadCoupons(@Nullable Integer r2) {
        setValue("kco_reloadCoupons", r2);
    }

    public final void setSelectCartList(@NotNull com.yy.base.event.kvo.list.a<CartItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.selectCartList = r2;
    }

    public final void setSelectCoupon(@Nullable com.duowan.hiyo.dress.innner.business.coupons.select.b r1) {
        this.selectCoupon = r1;
    }
}
