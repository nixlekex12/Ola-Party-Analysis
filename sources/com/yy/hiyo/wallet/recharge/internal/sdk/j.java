package com.yy.hiyo.wallet.recharge.internal.sdk;

import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.mobile.framework.revenuesdk.payapi.IAppPayService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class j {

    @NotNull
    private final IAppPayService a;

    @SourceDebugExtension
    public static final class a implements com.yy.mobile.framework.revenuesdk.baseapi.a<com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f> {
        final /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> a;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.payapi.request.h b;
        final /* synthetic */ j c;

        a(com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r1, com.yy.mobile.framework.revenuesdk.payapi.request.h r2, j r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public /* bridge */ /* synthetic */ void a(com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
            e(r1, r2);
        }

        @Override // com.yy.mobile.framework.revenuesdk.baseapi.a
        public void b(int r3, @Nullable String r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r5) {
            m.d("FTPay.SDK.ProductList", "fetchProductList onFail " + r3 + ", " + r4 + ", " + r5, new Object[0]);
            com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r6 = this.a;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            PayUtils.i(r6, 30002, r4);
        }

        public void e(@Nullable com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f r8, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.c r9) {
            StringBuilder r0 = new StringBuilder();
            r0.append("fetchProductList onSuccess ");
            List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r1 = null;
            if (r8 == null) goto L7;
            List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r2 = r8.a();
            if (r2 == null) goto L7;
            Integer r3 = Integer.valueOf(r2.size());
        L8:
            r0.append(r3);
            r0.append(", ");
            r0.append(r9);
            m.l("FTPay.SDK.ProductList", r0.toString(), new Object[0]);
            if (r8 == null) goto L13;
            List<com.yy.mobile.framework.revenuesdk.payapi.bean.h> r10 = r8.a();
            if (r10 == null) goto L13;
            Boolean r11 = Boolean.valueOf(r10.isEmpty());
        L15:
            if (com.yy.appbase.extension.a.a(r11) == false) goto L17;
            PayUtils.i(this.a, 30002, "product list empty");
            return;
        L17:
            com.yy.hiyo.wallet.pay.monitor.b.n(this.b.l(), "0");
            String r12 = PayUtils.v().getChannel();
            if (r12 != null) goto L20;
            r12 = "";
        L20:
            com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r4 = this.a;
            if (r8 == null) goto L23;
            r1 = r8.a();
        L23:
            if (r1 != null) goto L25;
            r1 = r.m();
        L25:
            ArrayList r13 = new ArrayList();
            Iterator<T> r5 = r1.iterator();
        L26:
            boolean r6 = true;
            if (r5.hasNext() == false) goto L42;
            Object r7 = r5.next();
            com.yy.mobile.framework.revenuesdk.payapi.bean.h r14 = (com.yy.mobile.framework.revenuesdk.payapi.bean.h) r7;
            String r15 = r14.E;
            if (r15 != null) goto L31;
        L34:
            boolean r16 = true;
        L35:
            if (r16 == false) goto L37;
        L40:
            if (r6 == false) goto L26;
            r13.add(r7);
            goto L26
        L37:
            if (kotlin.text.h.z(r12, r14.E, true) == true) goto L40;
            r6 = false;
            goto L40
        L31:
            if (r15.length() == 0) goto L34;
            r16 = false;
            goto L35
        L42:
            j r17 = this.c;
            ArrayList r18 = new ArrayList(r.w(r13, 10));
            Iterator r19 = r13.iterator();
        L44:
            if (r19.hasNext() == false) goto L46;
            com.yy.mobile.framework.revenuesdk.payapi.bean.h r20 = (com.yy.mobile.framework.revenuesdk.payapi.bean.h) r19.next();
            Intrinsics.checkNotNullExpressionValue(r20, "it");
            r18.add(j.a(r17, r20));
            goto L44
        L46:
            ArrayList r21 = new ArrayList();
            Iterator r22 = r18.iterator();
        L48:
            if (r22.hasNext() == false) goto L52;
            Object r23 = r22.next();
            if ((!((ProductItemInfo) r23).isFilter()) == false) goto L48;
            r21.add(r23);
            goto L48
        L52:
            PayUtils.l(r4, r21);
            return;
        L13:
            r11 = null;
        L7:
            r3 = null;
            goto L8
        }
    }

    public j(@NotNull IAppPayService r2) {
        Intrinsics.checkNotNullParameter(r2, "sdkService");
        this.a = r2;
    }

    public static final /* synthetic */ ProductItemInfo a(j r0, com.yy.mobile.framework.revenuesdk.payapi.bean.h r1) {
        return r0.b(r1);
    }

    private final ProductItemInfo b(com.yy.mobile.framework.revenuesdk.payapi.bean.h r9) {
        ProductItemInfo r0 = new ProductItemInfo();
        r0.cid = r9.a;
        r0.offersTips = r9.b;
        r0.name = r9.c;
        r0.level = r9.d;
        Double r1 = r9.e;
        Intrinsics.checkNotNullExpressionValue(r1, "it.srcAmount");
        r0.srcAmount = r1.doubleValue();
        r0.srcCurrencySymbol = r9.f;
        r0.destAmount = r9.g;
        r0.offersType = r9.h;
        r0.offersRate = r9.i;
        r0.mOffersCurrencySame = r9.j;
        r0.mOffersCurrencyType = r9.k;
        r0.mOffersCurrencyName = r9.l;
        r0.hasAct = r9.m;
        r0.hasCurrencyAct = r9.n;
        r0.hasDestCurrencyAct = r9.o;
        r0.spAmount = r9.p;
        r0.spSumAmount = r9.q;
        r0.hasOtherCurrencyAct = r9.r;
        r0.otherCurrenciesSum = r9.s;
        List<com.yy.mobile.framework.revenuesdk.payapi.bean.f> r2 = r9.t;
        Intrinsics.checkNotNullExpressionValue(r2, "it.otherCurrencies");
        ArrayList r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        com.yy.mobile.framework.revenuesdk.payapi.bean.f r5 = (com.yy.mobile.framework.revenuesdk.payapi.bean.f) r4.next();
        ProductItemInfo.a r6 = new ProductItemInfo.a();
        r6.a = r5.a;
        r6.b = r5.b;
        r6.c = r5.c;
        r3.add(r6);
        goto L4
    L6:
        r0.otherCurrencies = r3;
        r0.hasFirstRush = r9.u;
        r0.firstRushAmount = r9.v;
        r0.hasPropsAct = r9.w;
        r0.propsSum = r9.x;
        List<com.yy.mobile.framework.revenuesdk.payapi.bean.i> r7 = r9.y;
        Intrinsics.checkNotNullExpressionValue(r7, "it.props");
        ArrayList r8 = new ArrayList(r.w(r7, 10));
        Iterator<T> r10 = r7.iterator();
    L8:
        if (r10.hasNext() == false) goto L10;
        com.yy.mobile.framework.revenuesdk.payapi.bean.i r11 = (com.yy.mobile.framework.revenuesdk.payapi.bean.i) r10.next();
        ProductItemInfo.b r12 = new ProductItemInfo.b();
        r12.a = r11.a;
        r12.b = r11.b;
        r12.c = r11.c;
        r8.add(r12);
        goto L8
    L10:
        r0.props = r8;
        Double r13 = r9.z;
        Intrinsics.checkNotNullExpressionValue(r13, "it.chargeRate");
        r0.chargeRate = r13.doubleValue();
        String r14 = r9.A;
        String r15 = "";
        if (r14 != null) goto L13;
        r14 = "";
    L13:
        r0.productId = r14;
        String r16 = r9.B;
        if (r16 == null) goto L17;
        r15 = r16;
    L17:
        r0.expand = r15;
        r0.payChannel = r9.E;
        r0.parseProductItemExpand();
        return r0;
    }

    private final int d(Map<String, ? extends Object> r3, int r4) {
        Integer r0 = null;
        if (r3 == null) goto L5;
        Object r5 = r3.get("usedChannel");
    L7:
        if ((r5 instanceof Integer) == false) goto L9;
        r0 = (Integer) r5;
    L9:
        if (r0 == null) goto L15;
        if (r0.intValue() <= 0) goto L15;
        return r0.intValue();
    L15:
        return PayUtils.t(r4);
    L5:
        r5 = null;
        goto L7
    }

    public final void c(int r4, int r5, @Nullable String r6, @Nullable Map<String, ? extends Object> r7, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r8) {
        com.yy.mobile.framework.revenuesdk.payapi.request.h r0 = new com.yy.mobile.framework.revenuesdk.payapi.request.h();
        r0.s(1802);
        if (r5 <= 0) goto L5;
        int r1 = r5;
    L6:
        r0.J(r1);
        r0.H(d(r7, r5));
        r0.G(com.yy.appbase.account.b.n());
        r0.u("0");
        r0.C(com.yy.hiyo.wallet.base.revenue.proto.a.f());
        r0.x(r4);
        if (r7 == null) goto L9;
        String r9 = new JSONObject(r7).toString();
        Intrinsics.checkNotNullExpressionValue(r9, "JSONObject(expand).toString()");
        r0.w(r9);
    L9:
        m.l("FTPay.SDK.ProductList", "fetchProductList", new Object[0]);
        IAppPayService r10 = this.a;
        if (r6 != null) goto L12;
        r6 = "";
    L12:
        r10.queryProductList(r0, r6, new a(r8, r0, this));
        return;
    L5:
        r1 = 1805;
        goto L6
    }
}
