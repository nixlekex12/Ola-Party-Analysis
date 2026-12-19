package com.duowan.hiyo.dress.innner.business.coupons;

import android.content.Context;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.detail.DressCouponDetailDialog;
import com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectData;
import com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectDialog;
import com.duowan.hiyo.dress.innner.business.coupons.select.d;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.dress.innner.service.g;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.globalmetadata.MallCouponType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponService implements b {

    @Nullable
    private h a;

    @NotNull
    private final j b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MallCouponType.values().length];
            r0[MallCouponType.MallCouponTypeDiscount.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[MallCouponType.MallCouponTypeDeduct.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public DressCouponService() {
        this.b = k.b(DressCouponService$comparator$2.INSTANCE);
    }

    public static final /* synthetic */ void b(DressCouponService r0, h r1) {
        r0.a = r1;
    }

    private final boolean c(g r4, List<c> r5) {
        Iterator<c> r0 = r5.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (d(r0.next(), r4.getKey()) == false) goto L4;
        return true;
    L9:
        TopMallTab r1 = null;
        if ((r4 instanceof SubMallTab) == false) goto L12;
        SubMallTab r2 = (SubMallTab) r4;
    L13:
        if (r2 == null) goto L15;
        r1 = r2.getTopTab();
    L15:
        if (r1 == null) goto L18;
        TopMallTab r6 = ((SubMallTab) r4).getTopTab();
        Intrinsics.e(r6);
        return c(r6, r5);
    L18:
        return false;
    L12:
        r2 = null;
        goto L13
    }

    private final boolean d(c r8, c r9) {
        if (r8.a() == r9.a()) goto L6;
        return false;
    L6:
        if (r8.b() != 0) goto L9;
        return true;
    L9:
        if (r8.b() != r9.b()) goto L12;
        return true;
    L12:
        return false;
    }

    private final Comparator<d> e() {
        return (Comparator) this.b.getValue();
    }

    private final List<CartItem> f(List<CartItem> r5, DressCouponItem r6) {
        if (r6.getLimitCommodityIds().isEmpty() == true) goto L5;
    L7:
        ArrayList r0 = new ArrayList();
        Iterator<CartItem> r7 = r5.iterator();
    L9:
        if (r7.hasNext() == false) goto L18;
        CartItem r1 = r7.next();
        if (r6.getLimitCommodityIds().contains(r1.getId()) == true) goto L12;
        SubMallTab r2 = r1.getMallItem().getParentTab();
        if (r2 == null) goto L9;
        if (c(r2, r6.getLimitCategoryIds()) == false) goto L9;
    L12:
        r0.add(r1);
        goto L9
    L18:
        return r0;
    L5:
        if (r6.getLimitCategoryIds().isEmpty() == false) goto L7;
        return r5;
    }

    private final void h(Context r4, DressCouponItem r5, CharSequence r6) {
        m.l("FTDressCouponService", "showDetailDialog  " + r5.getKey() + ", " + r5.getDetailId(), new Object[0]);
        if (this.a != null) goto L5;
        this.a = new h(r4);
    L5:
        DressCouponDetailDialog r7 = new DressCouponDetailDialog(r5, r6);
        r7.d(new DressCouponService$showDetailDialog$1(this));
        h r8 = this.a;
        if (r8 == null) goto L9;
        r8.x(r7);
        return;
    }

    private final void i(Context r4, DressCouponSelectData r5, int r6, final Function1<? super d, Unit> r7) {
        m.l("FTDressCouponService", "showSelectDialog size: " + r5.getCoupons().size(), new Object[0]);
        if (this.a != null) goto L5;
        this.a = new h(r4);
    L5:
        DressCouponSelectDialog r8 = new DressCouponSelectDialog(r5, r6);
        r8.i(new DressCouponService$showSelectDialog$1(this, r7));
        h r9 = this.a;
        if (r9 == null) goto L9;
        r9.A(r8);
        return;
    }

    private final long l(List<CartItem> r5) {
        Iterator<T> r6 = r5.iterator();
        long r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L10;
        CartItem r2 = (CartItem) r6.next();
        if (r2.getItemUiState().getOpenAutoRenewal() == false) goto L8;
        long r3 = r2.discountPrice();
    L9:
        r0 = r0 + r3;
        goto L4
    L8:
        r3 = r2.originPrice();
        goto L9
    L10:
        return r0;
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void Mx() {
        v.r().a(com.yy.appbase.a.U);
        com.duowan.hiyo.dress.innner.business.hiido.c.a.b();
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void Td(@NotNull Context r2, @NotNull DressCouponSelectData r3, int r4, @NotNull Function1<? super d, Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "cartData");
        Intrinsics.checkNotNullParameter(r5, "callback");
        i(r2, r3, r4, r5);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void Z3(@NotNull DressCouponSelectData r19, @Nullable com.duowan.hiyo.dress.innner.business.coupons.select.b r20) {
        Intrinsics.checkNotNullParameter(r19, "couponData");
        StringBuilder r2 = new StringBuilder();
        r2.append("computeCoupons size: ");
        r2.append(r19.getCoupons().size());
        r2.append(", cart size: ");
        r2.append(r19.getCartData().getSelectCartList().size());
        r2.append(", useSelect: ");
        if (r20 == null) goto L7;
        DressCouponItem r4 = r20.b();
        if (r4 == null) goto L7;
        com.duowan.hiyo.virtualmall.resource.a r5 = r4.getKey();
    L8:
        r2.append(r5);
        r2.append(", ");
        if (r20 == null) goto L13;
        DressCouponItem r6 = r20.b();
        if (r6 == null) goto L13;
        String r7 = r6.getDetailId();
    L14:
        r2.append(r7);
        int r8 = 0;
        m.l("FTDressCouponService", r2.toString(), new Object[0]);
        if (r19.getCartData().getSelectCartList().isEmpty() == false) goto L28;
        Iterator<T> r3 = r19.getShowItems().iterator();
    L18:
        if (r3.hasNext() == false) goto L26;
        d r9 = (d) r3.next();
        if ((r9 instanceof com.duowan.hiyo.dress.innner.business.coupons.select.b) == false) goto L22;
        com.duowan.hiyo.dress.innner.business.coupons.select.b r10 = (com.duowan.hiyo.dress.innner.business.coupons.select.b) r9;
    L23:
        if (r10 == null) goto L25;
        r10.e(0);
        r10.f(false);
    L25:
        r9.a().setSelected(false);
        goto L18
    L22:
        r10 = null;
        goto L23
    L26:
        r19.setSelectItem(null);
        return;
    L28:
        Iterator<com.duowan.hiyo.dress.innner.business.coupons.select.b> r11 = r19.getCoupons().iterator();
    L29:
        boolean r12 = true;
        if (r11.hasNext() == false) goto L63;
        com.duowan.hiyo.dress.innner.business.coupons.select.b r13 = r11.next();
        DressCouponItem r14 = r13.b();
        List<CartItem> r15 = f(r19.getCartData().getSelectCartList(), r14);
        if (r15.isEmpty() == false) goto L34;
    L61:
        r13.e(0);
        r13.f(false);
    L62:
        r8 = 0;
        goto L29
    L34:
        if (r13.b().isExpire() == true) goto L61;
        long r16 = l(r15);
        int r17 = a.a[r14.getCouponType().ordinal()];
        if (r17 == 1) goto L49;
        if (r17 == 2) goto L42;
        m.d("FTDressCouponService", "computeCoupons no known type: " + r14.getCouponType() + ", coupon: " + r14, new Object[r8]);
    L55:
        long r18 = 0;
    L56:
        r13.e(Math.min(r16, r18));
        if (r18 > 0) goto L60;
        r12 = false;
    L60:
        r13.f(r12);
        goto L62
    L42:
        if (r14.getHasUsageLimit() == true) goto L44;
    L45:
        r18 = r14.getAmount();
        if (r18 <= 0) goto L55;
    L44:
        if (r16 < r14.getUsageLimitAmount()) goto L55;
    L49:
        if (r14.getHasUsageLimit() == true) goto L51;
    L52:
        double r110 = r16 * ((((long) 100) - r14.getDiscount()) / 100.0d);
        if (r110 <= 0) goto L55;
        r18 = (long) Math.floor(r110);
        goto L56
    L51:
        if (r16 < r14.getUsageLimitAmount()) goto L55;
    L63:
        r.z(r19.getShowItems(), e());
        if (r20 != null) goto L66;
    L67:
        Iterator<T> r21 = r19.getShowItems().iterator();
    L69:
        if (r21.hasNext() == false) goto L71;
        ((d) r21.next()).a().setSelected(false);
        goto L69
    L71:
        Iterator<T> r22 = r19.getShowItems().iterator();
    L73:
        if (r22.hasNext() == false) goto L82;
        Object r23 = r22.next();
        d r24 = (d) r23;
        if ((r24 instanceof com.duowan.hiyo.dress.innner.business.coupons.select.b) == true) goto L77;
    L79:
        boolean r25 = false;
    L80:
        if (r25 == false) goto L73;
    L83:
        r19.setSelectItem((d) r23);
        d r1 = r19.getSelectItem();
        if (r1 == null) goto L86;
        SelectState r26 = r1.a();
    L87:
        if (r26 == null) goto L104;
        r26.setSelected(true);
        return;
    L104:
        return;
    L86:
        r26 = null;
        goto L87
    L77:
        if (((com.duowan.hiyo.dress.innner.business.coupons.select.b) r24).d() == false) goto L79;
        r25 = true;
        goto L80
    L82:
        r23 = null;
        goto L83
    L66:
        if (r20.d() == false) goto L67;
        return;
    L13:
        r7 = null;
    L7:
        r5 = null;
        goto L8
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void Zd(@NotNull final ShoppingCartData r11, @NotNull final Function1<? super DressCouponSelectData, Unit> r12) {
        Intrinsics.checkNotNullParameter(r11, "shoppingCartData");
        Intrinsics.checkNotNullParameter(r12, "callback");
        m.l("FTDressCouponService", "getSelectCoupons " + r11.getSelectCartList().size(), new Object[0]);
        com.duowan.hiyo.dress.innner.business.coupons.data.d.a.c((com.duowan.hiyo.dress.innner.business.coupons.data.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.coupons.data.d.class), false, 0, null, null, new DressCouponService$getSelectCoupons$1(r11, this, r12), 14, null);
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void eL() {
        v.r().a(com.yy.appbase.a.V);
        com.duowan.hiyo.dress.innner.business.hiido.c.a.g();
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.b
    public void g4(@NotNull Context r2, @NotNull DressCouponItem r3, @NotNull CharSequence r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r4, "desc");
        h(r2, r3, r4);
    }
}
