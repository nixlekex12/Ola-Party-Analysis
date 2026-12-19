package com.duowan.hiyo.dress.innner.business.coupons.data;

import com.duowan.hiyo.dress.innner.service.f;
import com.duowan.hiyo.dress.innner.service.g;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.logger.m;
import commodity.CommodityType;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.ranges.l;
import net.ihago.money.api.dressup.CouponItem;
import net.ihago.money.api.dressup.GetMyCouponsReq;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponDataService implements d {

    @NotNull
    private final j a;

    @NotNull
    private final DressCouponsData b;
    private boolean c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DressCouponState.values().length];
            r0[DressCouponState.USED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[DressCouponState.EXPIRED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public DressCouponDataService() {
        this.a = k.b(DressCouponDataService$rpcService$2.INSTANCE);
        this.b = new DressCouponsData();
        this.c = true;
    }

    private final boolean A(DressCouponItem r5) {
        boolean r1 = true;
        if (r5.getHasLimitCommodity() == true) goto L5;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L18;
        m.d("FTDressCouponDataS", "isLimitGoodsIllegal " + r5.getKey(), new Object[0]);
    L18:
        return r1;
    L5:
        if ((!r5.getLimitCommodityIds().isEmpty()) == false) goto L15;
        List<CommodityItem> r0 = r5.getLimitGoods();
        if (r0 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
    L9:
        if (r0.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    }

    private final void C(com.yy.base.event.kvo.list.a<DressCouponItem> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<DressCouponItem> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        DressCouponItem r2 = r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        if (z(r2) == true) goto L9;
        if (A(r2) == false) goto L4;
    L9:
        r0.add(r2);
        goto L4
    L10:
        r5.removeAll(r0);
    }

    private final void D(com.yy.base.event.kvo.list.a<DressCouponItem> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<DressCouponItem> r1 = r5.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        DressCouponItem r2 = r1.next();
        if (r2.getCommodity() != null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r0.add(r2);
        goto L4
    L8:
        r5.removeAll(r0);
    }

    public static final /* synthetic */ void b(DressCouponDataService r0, List r1, Function1 r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ DressCouponsData c(DressCouponDataService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(DressCouponDataService r0, DressCouponsData r1, Function1 r2, Function1 r3) {
        r0.u(r1, r2, r3);
    }

    public static final /* synthetic */ List e(DressCouponDataService r0, List r1, List r2) {
        return r0.v(r1, r2);
    }

    public static final /* synthetic */ List f(DressCouponDataService r0, List r1, List r2) {
        return r0.x(r1, r2);
    }

    public static final /* synthetic */ List h(DressCouponDataService r0, List r1, Collection r2) {
        return r0.y(r1, r2);
    }

    public static final /* synthetic */ void i(DressCouponDataService r0, com.yy.base.event.kvo.list.a r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void l(DressCouponDataService r0, com.yy.base.event.kvo.list.a r1) {
        r0.D(r1);
    }

    public static final /* synthetic */ void n(DressCouponDataService r0, boolean r1) {
        r0.c = r1;
    }

    private final Page p(KvoPageList<DressCouponItem> r4) {
        Page.Builder r0 = new Page.Builder();
        if (r4 == null) goto L5;
        r0.snap(Long.valueOf(r4.snapshot));
        r0.limit(Long.valueOf(r4.limit));
        r0.offset(Long.valueOf(r4.offset));
    L5:
        Page r5 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r5, "page.build()");
        return r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q(List<? extends DressCouponItem> r12, final Function1<? super List<? extends DressCouponItem>, Unit> r13) {
        LinkedHashSet r1 = new LinkedHashSet();
        LinkedHashSet r2 = new LinkedHashSet();
        Iterator r3 = r12.iterator();
    L3:
        boolean r5 = false;
        if (r3.hasNext() == false) goto L25;
        DressCouponItem r4 = (DressCouponItem) r3.next();
        if (r4.getHasLimitCategory() == false) goto L17;
        List<com.duowan.hiyo.dress.innner.service.c> r6 = r4.getLimitCategoryIds();
        if (r6 != null) goto L10;
    L13:
        boolean r7 = true;
    L14:
        if (r7 == true) goto L17;
        r2.addAll(r4.getLimitCategoryIds());
        goto L17
    L10:
        if (r6.isEmpty() == true) goto L13;
        r7 = false;
    L17:
        if (r4.getHasLimitCommodity() == false) goto L3;
        List<com.duowan.hiyo.dress.innner.service.c> r8 = r4.getLimitCommodityIds();
        if (r8 != null) goto L21;
    L22:
        r5 = true;
    L23:
        if (r5 == true) goto L3;
        r1.addAll(r4.getLimitCommodityIds());
        goto L3
    L21:
        if (r8.isEmpty() == false) goto L23;
    L25:
        m.l("FTDressCouponDataS", "checkReqLimit ids: " + r1.size() + ", tabIds: " + r2.size(), new Object[0]);
        if (r1.isEmpty() == true) goto L28;
    L32:
        final Ref$ObjectRef r9 = new Ref$ObjectRef();
        r9.element = r12;
        final Ref$IntRef r14 = new Ref$IntRef();
        r14.element = 2;
        com.duowan.hiyo.virtualmall.resource.b r10 = (com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class);
        ArrayList r11 = new ArrayList(r.w(r2, 10));
        Iterator r15 = r2.iterator();
    L34:
        if (r15.hasNext() == false) goto L36;
        r11.add(Long.valueOf(((com.duowan.hiyo.dress.innner.service.c) r15.next()).b()));
        goto L34
    L36:
        com.duowan.hiyo.virtualmall.resource.b.a.a(r10, r11, false, new DressCouponDataService$fetchSpecifyLimit$3(r9, this, r14, r13), 2, null);
        com.duowan.hiyo.virtualmall.resource.b.a.c((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class), r.U0(r1), false, new DressCouponDataService$fetchSpecifyLimit$4(r9, this, r14, r13), new DressCouponDataService$fetchSpecifyLimit$5(r9, r14, r13, this), 2, null);
        return;
    L28:
        if (r2.isEmpty() == false) goto L32;
        if (r13 == null) goto L46;
        r13.invoke(r12);
        return;
    }

    private final void s(final List<? extends DressCouponItem> r6, final Function1<? super List<? extends DressCouponItem>, Unit> r7, final Function1<? super List<? extends DressCouponItem>, Unit> r8) {
        ArrayList r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(((DressCouponItem) r1.next()).getKey());
        goto L4
    L6:
        m.l("FTDressCouponDataS", "getCouponsList forceReqCommodity: " + this.c + ", size: " + r0.size(), new Object[0]);
        StringBuilder r2 = new StringBuilder();
        r2.append("getCouponsList ids: ");
        r2.append(r0);
        m.l("FTDressCouponDataS", r2.toString(), new Object[0]);
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r0, this.c, new DressCouponDataService$getCouponsList$1(this, r6, r7, r8), new DressCouponDataService$getCouponsList$2(r6, r7, this, r8));
    }

    private final net.ihago.money.api.dressup.a t() {
        return (net.ihago.money.api.dressup.a) this.a.getValue();
    }

    private final void u(final DressCouponsData r3, final Function1<? super DressCouponsData, Unit> r4, final Function1<? super DressCouponsData, Unit> r5) {
        if (r3.getCoupons().isEmpty() == false) goto L8;
        this.b.setStage(DressCouponsData.Stage.COMPLETE);
        if (r5 == null) goto L10;
        r5.invoke(r3);
        return;
    L10:
        return;
    L8:
        r3.setStage(DressCouponsData.Stage.META_START);
        s(r3.getCoupons(), new DressCouponDataService$handleDressRes$1(r3, r4), new DressCouponDataService$handleDressRes$2(r3, r5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<DressCouponItem> v(List<? extends DressCouponItem> r8, List<CommodityItem> r9) {
        LinkedHashMap r1 = new LinkedHashMap(l.c(j0.d(r.w(r9, 10)), 16));
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Object r0 = r10.next();
        r1.put(((CommodityItem) r0).getIdKey(), r0);
        goto L4
    L6:
        ArrayList r11 = new ArrayList();
        Iterator r2 = r8.iterator();
    L7:
        boolean r3 = false;
        if (r2.hasNext() == false) goto L16;
        Object r4 = r2.next();
        DressCouponItem r5 = (DressCouponItem) r4;
        if (r5.getHasLimitCommodity() == true) goto L12;
    L14:
        if (r3 == false) goto L7;
        r11.add(r4);
        goto L7
    L12:
        if ((!r5.getLimitCommodityIds().isEmpty()) == false) goto L14;
        r3 = true;
        goto L14
    L16:
        Iterator r12 = r11.iterator();
    L18:
        if (r12.hasNext() == false) goto L29;
        DressCouponItem r6 = (DressCouponItem) r12.next();
        ArrayList r7 = new ArrayList();
        Iterator<T> r13 = r6.getLimitCommodityIds().iterator();
    L21:
        if (r13.hasNext() == false) goto L26;
        CommodityItem r14 = (CommodityItem) r1.get((com.duowan.hiyo.dress.innner.service.c) r13.next());
        if (r14 == null) goto L21;
        r7.add(r14);
        goto L21
    L26:
        if (r7.isEmpty() == false) goto L28;
        r3 = true;
    L28:
        r6.setLimitGoods(r7);
        goto L18
    L29:
        if (r3 == false) goto L37;
        ArrayList r15 = new ArrayList();
        Iterator r16 = r8.iterator();
    L32:
        if (r16.hasNext() == false) goto L36;
        Object r17 = r16.next();
        if ((!A((DressCouponItem) r17)) == false) goto L32;
        r15.add(r17);
        goto L32
    L36:
        return r15;
    L37:
        return r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<DressCouponItem> x(List<? extends DressCouponItem> r8, List<CommodityItem> r9) {
        LinkedHashMap r1 = new LinkedHashMap(l.c(j0.d(r.w(r9, 10)), 16));
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Object r0 = r10.next();
        r1.put(((CommodityItem) r0).getIdKey(), r0);
        goto L4
    L6:
        Iterator r11 = r8.iterator();
        boolean r2 = false;
    L8:
        if (r11.hasNext() == false) goto L16;
        DressCouponItem r3 = (DressCouponItem) r11.next();
        CommodityItem r5 = (CommodityItem) r1.get(r3.getKey());
        if (r5 == null) goto L12;
        Commodity r6 = r5.getCommodity();
    L13:
        if (r6 != null) goto L14;
        m.d("FTDressCouponDataS", "handleMetaRes " + r3.getKey() + ", can not found meta commodity", new Object[0]);
        r2 = true;
        goto L8
    L14:
        r3.setCommodity(r5.getCommodity());
        goto L8
    L12:
        r6 = null;
        goto L13
    L16:
        if (r2 == false) goto L27;
        ArrayList r12 = new ArrayList();
        Iterator r13 = r8.iterator();
    L19:
        if (r13.hasNext() == false) goto L26;
        Object r4 = r13.next();
        if (((DressCouponItem) r4).getCommodity() == null) goto L23;
        boolean r7 = true;
    L24:
        if (r7 == false) goto L19;
        r12.add(r4);
        goto L19
    L23:
        r7 = false;
        goto L24
    L26:
        return r12;
    L27:
        return r8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<DressCouponItem> y(List<? extends DressCouponItem> r13, Collection<CommodityTab> r14) {
        LinkedHashMap r1 = new LinkedHashMap(l.c(j0.d(r.w(r14, 10)), 16));
        Iterator<T> r15 = r14.iterator();
    L4:
        if (r15.hasNext() == false) goto L6;
        Object r0 = r15.next();
        CommodityTab r2 = (CommodityTab) r0;
        Long r4 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r4, "it.id");
        long r5 = r4.longValue();
        CommodityType r3 = r2.commodity_type;
        Intrinsics.checkNotNullExpressionValue(r3, "it.commodity_type");
        r1.put(new com.duowan.hiyo.dress.innner.service.c(r5, r3), r0);
        goto L4
    L6:
        ArrayList r16 = new ArrayList();
        Iterator r6 = r13.iterator();
    L7:
        boolean r7 = false;
        if (r6.hasNext() == false) goto L16;
        Object r8 = r6.next();
        DressCouponItem r9 = (DressCouponItem) r8;
        if (r9.getHasLimitCategory() == true) goto L12;
    L14:
        if (r7 == false) goto L7;
        r16.add(r8);
        goto L7
    L12:
        if ((!r9.getLimitCategoryIds().isEmpty()) == false) goto L14;
        r7 = true;
        goto L14
    L16:
        Iterator r17 = r16.iterator();
    L18:
        if (r17.hasNext() == false) goto L32;
        DressCouponItem r10 = (DressCouponItem) r17.next();
        ArrayList r11 = new ArrayList();
        Iterator<T> r12 = r10.getLimitCategoryIds().iterator();
    L21:
        if (r12.hasNext() == false) goto L29;
        com.duowan.hiyo.dress.innner.service.c r18 = (com.duowan.hiyo.dress.innner.service.c) r12.next();
        if (r18.b() == 0) goto L24;
        CommodityTab r19 = (CommodityTab) r1.get(r18);
        if (r19 == null) goto L21;
        r11.add(f.c.a(r19));
        goto L21
    L24:
        r11.add(new com.duowan.hiyo.dress.innner.service.b(r18));
        goto L21
    L29:
        if (r11.isEmpty() == false) goto L31;
        r7 = true;
    L31:
        r10.setLimitCategories(r11);
        goto L18
    L32:
        if (r7 == false) goto L40;
        ArrayList r110 = new ArrayList();
        Iterator r111 = r13.iterator();
    L35:
        if (r111.hasNext() == false) goto L39;
        Object r20 = r111.next();
        if ((!z((DressCouponItem) r20)) == false) goto L35;
        r110.add(r20);
        goto L35
    L39:
        return r110;
    L40:
        return r13;
    }

    private final boolean z(DressCouponItem r5) {
        boolean r1 = true;
        if (r5.getHasLimitCategory() == true) goto L5;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L18;
        m.d("FTDressCouponDataS", "isLimitCategoryIllegal " + r5.getKey(), new Object[0]);
    L18:
        return r1;
    L5:
        if ((!r5.getLimitCategoryIds().isEmpty()) == false) goto L15;
        List<g> r0 = r5.getLimitCategories();
        if (r0 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
    L9:
        if (r0.isEmpty() == true) goto L12;
        r2 = false;
        goto L13
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.d
    @NotNull
    public KvoPageList<DressCouponItem> BB(@NotNull final DressCouponState r12, @Nullable KvoPageList<DressCouponItem> r13, @Nullable final Function1<? super DressCouponsData, Unit> r14, @Nullable final Function1<? super DressCouponsData, Unit> r15) {
        Intrinsics.checkNotNullParameter(r12, "state");
        if (r13 != null) goto L5;
        KvoPageList<DressCouponItem> r0 = new KvoPageList();
    L6:
        final DressCouponsData r9 = new DressCouponsData();
        final Page r5 = p(r13);
        GetMyCouponsReq.Builder r16 = new GetMyCouponsReq.Builder().page(r5);
        int r1 = a.a[r12.ordinal()];
        if (r1 != 1) goto L9;
        r16.used(Boolean.TRUE);
    L14:
        r9.setStage(DressCouponsData.Stage.DRESS_START);
        net.ihago.money.api.dressup.a r2 = t();
        GetMyCouponsReq r17 = r16.build();
        Intrinsics.checkNotNullExpressionValue(r17, "req.build()");
        final KvoPageList<DressCouponItem> r4 = r0;
        r2.k(r17).a().a(new DressCouponDataService$reqCouponsWithState$1(r12, r9, r4, r5, this, r14, r15)).a(new DressCouponDataService$reqCouponsWithState$2(r9, r14, r15));
        return r0;
    L9:
        if (r1 != 2) goto L12;
        r16.expired(Boolean.TRUE);
        goto L14
    L12:
        throw new IllegalArgumentException("仅支持 state=DressCouponState.USED 或 DressCouponState.USED");
    L5:
        r0 = r13;
        goto L6
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.d
    @NotNull
    public DressCouponsData Yu(boolean r4, long r5, @Nullable final Function1<? super DressCouponsData, Unit> r7, @Nullable final Function1<? super DressCouponsData, Unit> r8, @Nullable final Function1<? super DressCouponsData, Unit> r9) {
        m.l("FTDressCouponDataS", "reqMyCoupons force: " + r4 + ", lastTls: " + r5 + ", stage: " + this.b.getStage(), new Object[0]);
        this.b.setStage(DressCouponsData.Stage.DRESS_START);
        GetMyCouponsReq.Builder r6 = new GetMyCouponsReq.Builder().valid(Boolean.TRUE);
        if (r5 < 0) goto L5;
        r6.check_cursor(Long.valueOf(r5));
    L5:
        net.ihago.money.api.dressup.a r10 = t();
        GetMyCouponsReq r11 = r6.build();
        Intrinsics.checkNotNullExpressionValue(r11, "req.build()");
        r10.k(r11).a().a(new DressCouponDataService$reqMyCoupons$1(this, r7, r8, r9)).a(new DressCouponDataService$reqMyCoupons$2(this, r7));
        return this.b;
    }

    @Override // com.duowan.hiyo.dress.innner.business.coupons.data.d
    @NotNull
    public List<DressCouponItem> wz(@NotNull List<CouponItem> r3, @NotNull DressCouponState r4, @Nullable Function1<? super List<? extends DressCouponItem>, Unit> r5, @Nullable Function1<? super List<? extends DressCouponItem>, Unit> r6) {
        Intrinsics.checkNotNullParameter(r3, "items");
        Intrinsics.checkNotNullParameter(r4, "couponState");
        ArrayList r0 = new ArrayList(r.w(r3, 10));
        Iterator<T> r7 = r3.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r0.add(c.a((CouponItem) r7.next(), r4));
        goto L4
    L6:
        s(r0, r5, r6);
        return r0;
    }
}
