package com.duowan.hiyo.dress.innner.business.coupons.select;

import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressCouponSelectData extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final ShoppingCartData cartData;

    @NotNull
    private final List<b> coupons;

    @KvoFieldAnnotation(name = "kco_selectItem")
    @Nullable
    private d selectItem;

    @NotNull
    private final j showItems$delegate;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public DressCouponSelectData(@NotNull ShoppingCartData r2, @NotNull List<b> r3) {
        Intrinsics.checkNotNullParameter(r2, "cartData");
        Intrinsics.checkNotNullParameter(r3, "coupons");
        this.cartData = r2;
        this.coupons = r3;
        this.showItems$delegate = k.b(new DressCouponSelectData$showItems$2(this));
    }

    @NotNull
    public final ShoppingCartData getCartData() {
        return this.cartData;
    }

    @NotNull
    public final List<b> getCoupons() {
        return this.coupons;
    }

    @Nullable
    public final d getSelectItem() {
        return this.selectItem;
    }

    @NotNull
    public final List<d> getShowItems() {
        return (List) this.showItems$delegate.getValue();
    }

    public final void setSelectItem(@Nullable d r3) {
        setValue("kco_selectItem", r3);
        ShoppingCartData r0 = this.cartData;
        if ((r3 instanceof b) == false) goto L5;
        b r4 = (b) r3;
    L6:
        r0.setSelectCoupon(r4);
        return;
    L5:
        r4 = null;
        goto L6
    }
}
