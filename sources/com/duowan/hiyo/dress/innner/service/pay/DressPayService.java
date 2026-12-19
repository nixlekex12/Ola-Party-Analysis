package com.duowan.hiyo.dress.innner.service.pay;

import android.content.Context;
import com.duowan.hiyo.dress.innner.business.shopcart.CartBuyErrorDialog;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import com.duowan.hiyo.dress.innner.business.shopcart.i;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.c;
import com.duowan.hiyo.dress.innner.service.o;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.duowan.hiyo.virtualmall.resource.b;
import com.live.party.R;
import com.squareup.wire.internal.Internal;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.hiyo.proto.RPCManagerWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.dressup.BatchGiftReq;
import net.ihago.money.api.dressup.BatchPurchaseReq;
import net.ihago.money.api.dressup.DataReport;
import net.ihago.money.api.dressup.ERetCode;
import net.ihago.money.api.dressup.GiftDataReport;
import net.ihago.money.api.dressup.PurchaseReqInfo;
import net.ihago.money.api.dressup.PurchaseResInfo;
import net.ihago.money.api.dressup.RenewReq;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressPayService implements a {

    @NotNull
    private final m a;

    @NotNull
    private final j b;

    public DressPayService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = k.b(DressPayService$rpcService$2.INSTANCE);
    }

    public static final /* synthetic */ void b(DressPayService r0, ShoppingCartData r1, boolean r2, List r3, long r4, String r6, Function2 r7, Function1 r8) {
        r0.f(r1, r2, r3, r4, r6, r7, r8);
    }

    public static final /* synthetic */ void c(DressPayService r0, ShoppingCartData r1, boolean r2, List r3, List r4, List r5, long r6, String r8, Function1 r9, Function2 r10, Function1 r11) {
        r0.h(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11);
    }

    public static final /* synthetic */ void d(DressPayService r0, ShoppingCartData r1) {
        r0.i(r1);
    }

    private final net.ihago.money.api.dressup.a e() {
        return (net.ihago.money.api.dressup.a) this.b.getValue();
    }

    private final void f(ShoppingCartData r8, boolean r9, List<PurchaseResInfo> r10, long r11, String r13, Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r14, Function1<? super List<c>, Unit> r15) {
        if (r8.getSelectCoupon() == null) goto L5;
        l(r8);
    L5:
        int r0 = (int) r11;
        if (r0 != ERetCode.RET_FREQUENT_OPERATION_ERR.getValue()) goto L10;
        int r12 = R.string.toast_operation_frequent;
    L8:
        p(r12);
    L25:
        r14.invoke(r10, Long.valueOf(r11));
        return;
    L10:
        if (r0 != ERetCode.RET_COUPON_NOT_OWN_ERR.getValue()) goto L12;
    L24:
        r12 = R.string.dress_coupon_use_fail;
        goto L8
    L12:
        if (r0 == ERetCode.RET_COUPON_WRONG_DISCOUNT.getValue()) goto L24;
        if (r0 == ERetCode.RET_COUPON_NOT_MEET_ERR.getValue()) goto L24;
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
        if ((!r10.isEmpty()) == false) goto L23;
        n(r8, r9, r11, r13, r10);
        ArrayList r16 = new ArrayList(r.w(r10, 10));
        Iterator<T> r17 = r10.iterator();
    L20:
        if (r17.hasNext() == false) goto L22;
        PurchaseResInfo r18 = (PurchaseResInfo) r17.next();
        Long r1 = r18.id;
        Intrinsics.checkNotNullExpressionValue(r1, "it.id");
        long r2 = r1.longValue();
        Integer r19 = r18.category;
        Intrinsics.checkNotNullExpressionValue(r19, "it.category");
        r16.add(new c(r2, r19.intValue()));
        goto L20
    L22:
        r15.invoke(r16);
        goto L25
    L23:
        q(this, 0, 1, null);
        goto L25
    }

    private final void h(ShoppingCartData r25, boolean r26, List<MallItem> r27, List<PurchaseResInfo> r28, List<PurchaseResInfo> r29, long r30, String r32, Function1<? super List<PurchaseResInfo>, Unit> r33, Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r34, Function1<? super List<c>, Unit> r35) {
        if (r25.getSelectCoupon() == null) goto L5;
        l(r25);
    L5:
        LinkedHashSet r10 = new LinkedHashSet();
        o r11 = (o) ServiceManagerProxy.getService(o.class);
        com.duowan.hiyo.dress.innner.business.page.service.c r0 = (com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class);
        String r13 = "it.id";
        if ((!r28.isEmpty()) == false) goto L97;
        Iterator<T> r1 = r28.iterator();
    L9:
        if (r1.hasNext() == false) goto L38;
        PurchaseResInfo r2 = (PurchaseResInfo) r1.next();
        Iterator<T> r16 = r27.iterator();
    L12:
        if (r16.hasNext() == false) goto L27;
        Object r17 = r16.next();
        MallItem r18 = (MallItem) r17;
        long r19 = r18.getKey().b();
        Long r5 = r2.id;
        if (r5 != null) goto L17;
    L24:
        boolean r6 = false;
    L25:
        if (r6 == false) goto L12;
    L28:
        MallItem r7 = (MallItem) r17;
        if (r7 == null) goto L31;
        Long r8 = Long.valueOf(r7.getStock());
    L32:
        long r110 = CommonExtensionsKt.p(r8);
        if (r110 <= 0) goto L37;
        if (r7 == null) goto L37;
        r7.setStock(r110 - 1);
    L37:
        Integer r3 = r2.category;
        Intrinsics.checkNotNullExpressionValue(r3, "resInfo.category");
        r10.add(r3);
        goto L9
    L31:
        r8 = null;
        goto L32
    L17:
        if (r19 != r5.longValue()) goto L24;
        int r9 = r18.getKey().a();
        Integer r12 = r2.category;
        if (r12 == null) goto L24;
        if (r9 != r12.intValue()) goto L24;
        r6 = true;
        goto L25
    L27:
        r17 = null;
        goto L28
    L38:
        ArrayList r4 = new ArrayList();
        Iterator<T> r14 = r29.iterator();
    L40:
        if (r14.hasNext() == false) goto L48;
        Object r15 = r14.next();
        if (((int) ((PurchaseResInfo) r15).code.longValue()) != ERetCode.RET_INVALID_STOCK_ERR.getValue()) goto L44;
        boolean r20 = true;
    L45:
        if (r20 == false) goto L40;
        r4.add(r15);
        goto L40
    L44:
        r20 = false;
        goto L45
    L48:
        ArrayList r21 = new ArrayList(r.w(r4, 10));
        Iterator r22 = r4.iterator();
    L50:
        if (r22.hasNext() == false) goto L52;
        PurchaseResInfo r23 = (PurchaseResInfo) r22.next();
        Integer r24 = r23.category;
        Intrinsics.checkNotNullExpressionValue(r24, "it.category");
        r10.add(r24);
        Long r31 = r23.id;
        Intrinsics.checkNotNullExpressionValue(r31, "it.id");
        long r36 = r31.longValue();
        Integer r37 = r23.category;
        Intrinsics.checkNotNullExpressionValue(r37, "it.category");
        r21.add(new c(r36, r37.intValue()));
        goto L50
    L52:
        r35.invoke(r21);
        Iterator r38 = r21.iterator();
    L54:
        if (r38.hasNext() == false) goto L71;
        c r39 = (c) r38.next();
        Iterator<T> r40 = r27.iterator();
    L57:
        if (r40.hasNext() == false) goto L66;
        Object r41 = r40.next();
        MallItem r42 = (MallItem) r41;
        if (r42.getKey().b() == r39.b()) goto L61;
    L63:
        boolean r43 = false;
    L64:
        if (r43 == false) goto L57;
    L67:
        MallItem r44 = (MallItem) r41;
        if (r44 == null) goto L54;
        r44.setStock(0);
        goto L54
    L61:
        if (r42.getKey().a() != r39.a()) goto L63;
        r43 = true;
        goto L64
    L66:
        r41 = null;
        goto L67
    L71:
        List r45 = Internal.copyOf(r28);
        ArrayList r46 = new ArrayList(r.w(r28, 10));
        Iterator<T> r47 = r28.iterator();
    L73:
        if (r47.hasNext() == false) goto L75;
        PurchaseResInfo r48 = (PurchaseResInfo) r47.next();
        Long r49 = r48.id;
        Intrinsics.checkNotNullExpressionValue(r49, r13);
        long r111 = r49.longValue();
        Integer r50 = r48.category;
        Intrinsics.checkNotNullExpressionValue(r50, "it.category");
        r46.add(new c(r111, r50.intValue()));
        r13 = r13;
        goto L73
    L75:
        String r112 = r13;
        r35.invoke(r46);
        Iterator r51 = r46.iterator();
    L77:
        if (r51.hasNext() == false) goto L96;
        c r52 = (c) r51.next();
        if (r26 == true) goto L77;
        Iterator<T> r53 = r27.iterator();
    L82:
        if (r53.hasNext() == false) goto L91;
        Object r54 = r53.next();
        MallItem r55 = (MallItem) r54;
        if (r55.getKey().b() == r52.b()) goto L86;
    L88:
        boolean r56 = false;
    L89:
        if (r56 == false) goto L82;
    L92:
        MallItem r57 = (MallItem) r54;
        if (r57 == null) goto L77;
        r57.setBuyed(true);
        goto L77
    L86:
        if (r55.getKey().a() != r52.a()) goto L88;
        r56 = true;
        goto L89
    L91:
        r54 = null;
        goto L92
    L96:
        r0.kG();
        i r58 = (i) ServiceManagerProxy.getService(i.class);
        String r59 = x0.k(R.string.dress_buy_success);
        Intrinsics.checkNotNullExpressionValue(r59, "getString(R.string.dress_buy_success)");
        r58.Cz(true, r59);
        List r60 = r45;
        List r113 = null;
    L98:
        if (r29 != null) goto L100;
        List<PurchaseResInfo> r61 = r.m();
    L101:
        ArrayList r62 = new ArrayList();
        Iterator<T> r63 = r61.iterator();
    L103:
        if (r63.hasNext() == false) goto L112;
        Object r64 = r63.next();
        if (((int) ((PurchaseResInfo) r64).code.longValue()) == ERetCode.RET_NOT_ENOUGH_DIAMOND_ERR.getValue()) goto L107;
        boolean r65 = true;
    L108:
        if (r65 == false) goto L103;
        r62.add(r64);
        goto L103
    L107:
        r65 = false;
        goto L108
    L112:
        if ((!r62.isEmpty()) == false) goto L118;
        com.yy.base.logger.m.l("FTDress.DressPayService", "batchPurchase doOnSuccess, uiFailList " + DressPayServiceKt.a(r62), new Object[0]);
        Object r114 = null;
        n(r25, r26, r30, r32, r62);
        ArrayList r66 = new ArrayList(r.w(r62, 10));
        Iterator r67 = r62.iterator();
    L115:
        if (r67.hasNext() == false) goto L117;
        PurchaseResInfo r68 = (PurchaseResInfo) r67.next();
        Integer r69 = r68.category;
        Intrinsics.checkNotNullExpressionValue(r69, "it.category");
        r10.add(r69);
        Long r70 = r68.id;
        Intrinsics.checkNotNullExpressionValue(r70, r112);
        long r71 = r70.longValue();
        Integer r72 = r68.category;
        Intrinsics.checkNotNullExpressionValue(r72, "it.category");
        r66.add(new c(r71, r72.intValue()));
        goto L115
    L117:
        r35.invoke(r66);
    L119:
        if (r29 != null) goto L121;
        List<PurchaseResInfo> r73 = r.m();
    L122:
        Iterator<T> r74 = r73.iterator();
    L124:
        if (r74.hasNext() == false) goto L134;
        Object r75 = r74.next();
        Long r76 = ((PurchaseResInfo) r75).code;
        long r77 = ERetCode.RET_NOT_ENOUGH_DIAMOND_ERR.getValue();
        if (r76 != null) goto L129;
    L131:
        boolean r78 = false;
    L132:
        if (r78 == false) goto L124;
    L136:
        if (((PurchaseResInfo) r75) == null) goto L138;
        com.yy.base.logger.m.w("FTDress.DressPayService", "batchPurchase doOnSuccess, showRecharge", new Object[0]);
        boolean r79 = r26;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).S4(r79);
    L139:
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
        if (r79 == false) goto L142;
    L147:
        List r80 = r60;
        if (r80 == null) goto L150;
        r33.invoke(r80);
    L150:
        if (r113 == null) goto L199;
        r34.invoke(r113, Long.valueOf(r30));
        return;
    L199:
        return;
    L142:
        if ((!r10.isEmpty()) == false) goto L147;
        Iterator r81 = r10.iterator();
    L145:
        if (r81.hasNext() == false) goto L147;
        o.a.c(r11, ((Number) r81.next()).intValue(), false, null, 4, null);
        goto L145
    L138:
        r79 = r26;
        goto L139
    L129:
        if (r76.longValue() != r77) goto L131;
        r78 = true;
        goto L132
    L134:
        r75 = r114;
        goto L136
    L121:
        r73 = r29;
        goto L122
    L118:
        r114 = null;
        goto L119
    L100:
        r61 = r29;
        goto L101
    L97:
        r112 = "it.id";
        q(this, 0, 1, null);
        r113 = Internal.copyOf(r29);
        r60 = null;
        goto L98
    }

    private final void i(ShoppingCartData r8) {
        List<CartItem> r9 = r8.getCartList();
        ArrayList r0 = new ArrayList(r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        r0.add(Integer.valueOf(((CartItem) r10.next()).getMallItem().getKey().a()));
        goto L4
    L6:
        Iterator r11 = r.Z0(r0).iterator();
    L8:
        if (r11.hasNext() == false) goto L10;
        int r2 = ((Number) r11.next()).intValue();
        o.a.c((o) ServiceManagerProxy.getService(o.class), r2, true, null, 4, null);
        goto L8
    }

    private final void l(ShoppingCartData r4) {
        com.yy.base.logger.m.l("FTDress.DressPayService", "reloadCoupons selectCoupon: " + r4.getSelectCoupon() + ", reloadCoupons: " + r4.getReloadCoupons(), new Object[0]);
        int r0 = r4.getReloadCoupons();
        if (r0 != null) goto L5;
        r0 = 1;
    L5:
        r4.setReloadCoupons(r0);
    }

    private final void n(ShoppingCartData r7, boolean r8, long r9, String r11, List<PurchaseResInfo> r12) {
        boolean r10 = false;
        com.yy.base.logger.m.d("FTDress.DressPayService", "showErrorDialog " + r9 + ", " + r11 + ", " + DressPayServiceKt.a(r12), new Object[0]);
        b r13 = (b) ServiceManagerProxy.getService(b.class);
        ArrayList r14 = new ArrayList(r.w(r12, 10));
        Iterator<T> r0 = r12.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        PurchaseResInfo r1 = (PurchaseResInfo) r0.next();
        Long r3 = r1.id;
        Intrinsics.checkNotNullExpressionValue(r3, "it.id");
        long r4 = r3.longValue();
        Integer r2 = r1.category;
        Intrinsics.checkNotNullExpressionValue(r2, "it.category");
        r14.add(new c(r4, r2.intValue()));
        goto L4
    L6:
        List r15 = b.a.b(r13, r14, false, 2, null);
        ArrayList r16 = new ArrayList(r.w(r15, 10));
        Iterator r17 = r15.iterator();
    L8:
        if (r17.hasNext() == false) goto L10;
        r16.add(((CommodityItem) r17.next()).getIcon());
        goto L8
    L10:
        String r18 = x0.k(R.string.dress_buy_fail_dialog_tips);
        Long r19 = r12.get(0).code;
        Iterator<PurchaseResInfo> r5 = r12.iterator();
    L12:
        if (r5.hasNext() == false) goto L16;
        if (Intrinsics.c(r19, r5.next().code) == true) goto L12;
        r19 = -1L;
    L16:
        int r110 = (int) r19.longValue();
        if (r110 != ERetCode.RET_INVALID_USER_ERR.getValue()) goto L20;
    L18:
        boolean r6 = true;
    L23:
        if (r6 == false) goto L27;
        int r20 = R.string.dress_buy_fail_dialog_tips_config_limit;
    L25:
        r18 = x0.k(r20);
    L52:
        Context r21 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r21, "env.context");
        CartBuyErrorDialog r22 = new CartBuyErrorDialog(r21, r8, null, 4, null);
        StringBuilder r23 = new StringBuilder();
        Iterator<T> r111 = r12.iterator();
    L54:
        if (r111.hasNext() == false) goto L56;
        PurchaseResInfo r112 = (PurchaseResInfo) r111.next();
        StringBuilder r24 = new StringBuilder();
        r24.append(r112.code);
        r24.append(',');
        r23.append(r24.toString());
        goto L54
    L56:
        Intrinsics.checkNotNullExpressionValue(r18, "showTips");
        r22.uc(r16, r18);
        String r25 = r23.toString();
        Intrinsics.checkNotNullExpressionValue(r25, "failReason.toString()");
        r22.xc(r25);
        return;
    L27:
        if (r110 != ERetCode.RET_DUPLICATE_PURCHASE_ERR.getValue()) goto L30;
        r20 = R.string.dress_buy_fail_dialog_tips_owner_limit;
        goto L25
    L30:
        if (r110 != ERetCode.RET_INVALID_PURCHASE_TIME_ERR.getValue()) goto L33;
        r20 = R.string.dress_buy_fail_dialog_tips_time_limit;
        goto L25
    L33:
        if (r110 != ERetCode.RET_INVALID_STOCK_ERR.getValue()) goto L36;
        r20 = R.string.dress_buy_fail_dialog_tips_count_limit;
        goto L25
    L36:
        if (r110 != ERetCode.RET_NOT_ENOUGH_DIAMOND_ERR.getValue()) goto L39;
        r20 = R.string.dress_buy_fail_dialog_tips_balance_limit;
        goto L25
    L39:
        if (r110 != ERetCode.RET_COUPON_NOT_OWN_ERR.getValue()) goto L42;
    L40:
        boolean r26 = true;
    L45:
        if (r26 == false) goto L48;
    L46:
        r10 = true;
    L50:
        if (r10 == false) goto L52;
        r20 = R.string.dress_coupon_use_fail;
        goto L25
    L48:
        if (r110 != ERetCode.RET_COUPON_NOT_MEET_ERR.getValue()) goto L50;
    L42:
        if (r110 == ERetCode.RET_COUPON_WRONG_DISCOUNT.getValue()) goto L40;
        r26 = false;
        goto L45
    L20:
        if (r110 == ERetCode.RET_ONLY_FOR_WHITE_ERR.getValue()) goto L18;
        r6 = false;
        goto L23
    }

    private final void p(int r5) {
        com.yy.base.logger.m.w("FTDress.DressPayService", "toastFail", new Object[0]);
        i r1 = (i) ServiceManagerProxy.getService(i.class);
        String r6 = x0.k(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(msg)");
        r1.Cz(false, r6);
    }

    static /* synthetic */ void q(DressPayService r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = R.string.dress_buy_fail;
    L5:
        r0.p(r1);
    }

    @Override // com.duowan.hiyo.dress.innner.service.pay.a
    public void eu(long r17, @NotNull GiftDataReport r19, @NotNull DataReport r20, @NotNull final ShoppingCartData r21, @NotNull final Function1<? super List<PurchaseResInfo>, Unit> r22, @NotNull final Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r23, @NotNull final Function1<? super List<c>, Unit> r24) {
        Intrinsics.checkNotNullParameter(r19, "report");
        Intrinsics.checkNotNullParameter(r20, "dataReport");
        Intrinsics.checkNotNullParameter(r21, "shoppingData");
        Intrinsics.checkNotNullParameter(r22, "onSuccess");
        Intrinsics.checkNotNullParameter(r23, "onFail");
        Intrinsics.checkNotNullParameter(r24, "onClearCart");
        long r2 = RPCManagerWrapper.d0();
        com.yy.base.event.kvo.list.a<CartItem> r5 = r21.getSelectCartList();
        final ArrayList r6 = new ArrayList(r.w(r5, 10));
        Iterator<CartItem> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r6.add(r7.next().getMallItem());
        goto L4
    L6:
        com.yy.base.event.kvo.list.a<CartItem> r8 = r21.getSelectCartList();
        ArrayList r11 = new ArrayList(r.w(r8, 10));
        Iterator<CartItem> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        CartItem r12 = r9.next();
        r11.add(new PurchaseReqInfo.Builder().id(Long.valueOf(r12.getMallItem().getKey().b())).category(Integer.valueOf(r12.getMallItem().getKey().a())).seq_id(Long.valueOf(r2)).ver(Long.valueOf(r12.getMallItem().getVersion())).price_id(Long.valueOf(r12.getItemUiState().getSelectPrice())).build());
        goto L8
    L10:
        List<Long> r3 = r.e(Long.valueOf(r17));
        BatchGiftReq.Builder r0 = new BatchGiftReq.Builder().recv_uids(r3).gift_list(r11).data_report(r19).report(r20);
        com.duowan.hiyo.dress.innner.business.coupons.select.b r1 = r21.getSelectCoupon();
        if (r1 == null) goto L13;
        r0.coupon(r1.g());
    L13:
        StringBuilder r4 = new StringBuilder();
        r4.append("reqBatchGift 购买商品 ");
        ArrayList r10 = new ArrayList(r.w(r11, 10));
        Iterator r13 = r11.iterator();
    L15:
        if (r13.hasNext() == false) goto L17;
        r10.add(((PurchaseReqInfo) r13.next()).id);
        goto L15
    L17:
        r4.append(r10);
        r4.append(", coupon: ");
        r4.append(r21.getSelectCoupon());
        com.yy.base.logger.m.l("FTDress.DressPayService", r4.toString(), new Object[0]);
        net.ihago.money.api.dressup.a r14 = e();
        BatchGiftReq r15 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r15, "req.build()");
        r14.d(r15).a().a(new DressPayService$batchGift$3(this, r21, r6, r22, r23, r24)).a(new DressPayService$batchGift$4(this, r21, r23, r24));
    }

    @Override // com.duowan.hiyo.dress.innner.service.pay.a
    public void r7(@NotNull final ShoppingCartData r19, @NotNull DataReport r20, @NotNull final Function1<? super List<PurchaseResInfo>, Unit> r21, @NotNull final Function2<? super List<PurchaseResInfo>, ? super Long, Unit> r22, @NotNull final Function1<? super List<c>, Unit> r23) {
        Intrinsics.checkNotNullParameter(r19, "shoppingData");
        Intrinsics.checkNotNullParameter(r20, "dataReport");
        Intrinsics.checkNotNullParameter(r21, "onSuccess");
        Intrinsics.checkNotNullParameter(r22, "onFail");
        Intrinsics.checkNotNullParameter(r23, "onClearCart");
        final Ref$BooleanRef r1 = new Ref$BooleanRef();
        long r2 = System.currentTimeMillis();
        com.yy.base.event.kvo.list.a<CartItem> r4 = r19.getSelectCartList();
        ArrayList r6 = new ArrayList(r.w(r4, 10));
        Iterator<CartItem> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L20;
        CartItem r8 = r5.next();
        PurchaseReqInfo.Builder r12 = new PurchaseReqInfo.Builder().id(Long.valueOf(r8.getMallItem().getKey().b())).category(Integer.valueOf(r8.getMallItem().getKey().a())).seq_id(Long.valueOf(r2)).ver(Long.valueOf(r8.getMallItem().getVersion())).price_id(Long.valueOf(r8.getItemUiState().getSelectPrice()));
        Long r13 = r8.getMallItem().getRenewalInfo().renew_id;
        Intrinsics.checkNotNullExpressionValue(r13, "it.mallItem.renewalInfo.renew_id");
        if (r13.longValue() <= 0) goto L19;
        if (r8.getItemUiState().getOpenAutoRenewal() == false) goto L14;
        RenewReq.Builder r14 = new RenewReq.Builder();
        Boolean r15 = Boolean.TRUE;
        RenewReq.Builder r16 = r14.renew(r15).valid(r15).renew_id(r8.getMallItem().getRenewalInfo().renew_id);
        Boolean r17 = r8.getMallItem().getRenewalInfo().first_renew;
        Intrinsics.checkNotNullExpressionValue(r17, "it.mallItem.renewalInfo.first_renew");
        if (r17.booleanValue() == false) goto L12;
        r16.discount(Long.valueOf(r8.reduceCount()));
    L12:
        RenewReq r7 = r16.build();
    L13:
        r12.renew(r7);
        r1.element = true;
        goto L19
    L14:
        Boolean r9 = r8.getMallItem().getRenewalInfo().open;
        Intrinsics.checkNotNullExpressionValue(r9, "it.mallItem.renewalInfo.open");
        if (r9.booleanValue() == false) goto L19;
        if (r8.getItemUiState().getOpenAutoRenewal() == true) goto L19;
        r7 = new RenewReq.Builder().renew(Boolean.FALSE).valid(Boolean.TRUE).renew_id(r8.getMallItem().getRenewalInfo().renew_id).build();
    L19:
        r6.add(r12.build());
        goto L4
    L20:
        BatchPurchaseReq.Builder r0 = new BatchPurchaseReq.Builder().purchase_list(r6).report(r20);
        com.duowan.hiyo.dress.innner.business.coupons.select.b r3 = r19.getSelectCoupon();
        if (r3 == null) goto L23;
        r0.coupon(r3.g());
    L23:
        StringBuilder r10 = new StringBuilder();
        r10.append("batchPurchase 购买商品 ");
        ArrayList r11 = new ArrayList(r.w(r6, 10));
        Iterator r18 = r6.iterator();
    L25:
        if (r18.hasNext() == false) goto L27;
        PurchaseReqInfo r24 = (PurchaseReqInfo) r18.next();
        Long r25 = r24.id;
        Intrinsics.checkNotNullExpressionValue(r25, "it.id");
        long r110 = r25.longValue();
        Integer r26 = r24.category;
        Intrinsics.checkNotNullExpressionValue(r26, "it.category");
        r11.add(new c(r110, r26.intValue()));
        goto L25
    L27:
        r10.append(r11);
        r10.append(", coupon: ");
        r10.append(r19.getSelectCoupon());
        com.yy.base.logger.m.l("FTDress.DressPayService", r10.toString(), new Object[0]);
        net.ihago.money.api.dressup.a r27 = e();
        BatchPurchaseReq r28 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r28, "req.build()");
        r27.e(r28).a().a(new DressPayService$batchPurchase$3(r19, this, r21, r22, r23, r1)).a(new DressPayService$batchPurchase$4(this, r19, r22, r23, r1));
    }
}
