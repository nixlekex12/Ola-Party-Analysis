package com.duowan.hiyo.virtualmall.resource;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.g;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.r0;
import commodity.CommodityType;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.globalmetadata.BatchGetCommodityTabReq;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityTab;
import net.ihago.money.api.metadata.BatchGetCommoditiesReq;
import net.ihago.money.api.metadata.BatchGetCommoditiesRes;
import net.ihago.money.api.metadata.CommoditySpecified;
import net.ihago.money.api.metadata.ListPreloadCommoditiesReq;
import net.ihago.money.api.metadata.ListPreloadCommoditiesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualMallResourceService implements com.duowan.hiyo.virtualmall.resource.b {

    @NotNull
    private final VirtualMallResourceData a;

    @NotNull
    private final MallCommodityCache b;

    @NotNull
    private final j c;
    private int d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ ListPreloadCommoditiesRes a;
        final /* synthetic */ VirtualMallResourceService b;

        public a(ListPreloadCommoditiesRes r1, VirtualMallResourceService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder r0 = new StringBuilder();
            r0.append("loadMorePreload version: ");
            r0.append(this.a.version);
            r0.append(", ");
            Page r1 = this.a.page;
            Intrinsics.checkNotNullExpressionValue(r1, "lastRes.page");
            r0.append(com.duowan.hiyo.virtualmall.resource.f.a(r1));
            r0.append(", pageCount:");
            r0.append(VirtualMallResourceService.c(this.b));
            m.l("VirtualMallResourceService", r0.toString(), new Object[0]);
            ListPreloadCommoditiesReq r2 = new ListPreloadCommoditiesReq.Builder().version(this.a.version).page(this.a.page).build();
            net.ihago.money.api.metadata.a r3 = VirtualMallResourceService.d(this.b);
            Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
            Object r4 = r3.b(r2).e();
            VirtualMallResourceService r5 = this.b;
            boolean r6 = true;
            VirtualMallResourceService.i(r5, VirtualMallResourceService.c(r5) + 1);
            if ((r4 instanceof r0) == false) goto L16;
            MallCommodityCache r7 = VirtualMallResourceService.b(this.b);
            r0 r8 = (r0) r4;
            Object r9 = r8.f();
            Intrinsics.e(r9);
            List<Commodity> r10 = ((ListPreloadCommoditiesRes) r9).commodities;
            Intrinsics.checkNotNullExpressionValue(r10, "result.res!!.commodities");
            r7.c(r10);
            Object r11 = r8.f();
            Intrinsics.e(r11);
            Long r12 = ((ListPreloadCommoditiesRes) r11).page.offset;
            Intrinsics.checkNotNullExpressionValue(r12, "result.res!!.page.offset");
            long r13 = r12.longValue();
            Object r14 = r8.f();
            Intrinsics.e(r14);
            Long r15 = ((ListPreloadCommoditiesRes) r14).page.total;
            Intrinsics.checkNotNullExpressionValue(r15, "result.res!!.page.total");
            if (r13 >= r15.longValue()) goto L11;
            long r16 = ((long) VirtualMallResourceService.c(this.b)) * 100;
            Object r17 = r8.f();
            Intrinsics.e(r17);
            Long r18 = ((ListPreloadCommoditiesRes) r17).page.total;
            Intrinsics.checkNotNullExpressionValue(r18, "result.res!!.page.total");
            if (r16 >= r18.longValue()) goto L11;
            if (VirtualMallResourceService.c(this.b) >= 10) goto L11;
        L12:
            StringBuilder r19 = new StringBuilder();
            r19.append("loadMorePreload response version ");
            Object r20 = r8.f();
            Intrinsics.e(r20);
            r19.append(com.duowan.hiyo.virtualmall.resource.f.b((ListPreloadCommoditiesRes) r20));
            r19.append(", pageCount: ");
            r19.append(VirtualMallResourceService.c(this.b));
            r19.append(", hasMore ");
            r19.append(r6);
            m.l("VirtualMallResourceService", r19.toString(), new Object[0]);
            if (r6 == false) goto L17;
            VirtualMallResourceService r21 = this.b;
            Object r22 = r8.f();
            Intrinsics.e(r22);
            VirtualMallResourceService.h(r21, (ListPreloadCommoditiesRes) r22);
            return;
        L17:
            return;
        L11:
            r6 = false;
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ VirtualMallResourceService a;

        public b(VirtualMallResourceService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            VirtualMallResourceService.b(this.a).k();
            m.l("VirtualMallResourceService", "preload, version " + VirtualMallResourceService.b(this.a).j(), new Object[0]);
            ListPreloadCommoditiesReq r0 = new ListPreloadCommoditiesReq.Builder().version(Long.valueOf(VirtualMallResourceService.b(this.a).j())).page(new Page.Builder().offset(0L).limit(100L).build()).build();
            net.ihago.money.api.metadata.a r2 = VirtualMallResourceService.d(this.a);
            Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
            Object r1 = r2.b(r0).e();
            if ((r1 instanceof r0) == false) goto L8;
            StringBuilder r3 = new StringBuilder();
            r3.append("preload Success ");
            r0 r4 = (r0) r1;
            Object r5 = r4.f();
            Intrinsics.e(r5);
            r3.append(com.duowan.hiyo.virtualmall.resource.f.b((ListPreloadCommoditiesRes) r5));
            m.l("VirtualMallResourceService", r3.toString(), new Object[0]);
            MallCommodityCache r6 = VirtualMallResourceService.b(this.a);
            Object r7 = r4.f();
            Intrinsics.e(r7);
            Long r8 = ((ListPreloadCommoditiesRes) r7).version;
            Intrinsics.checkNotNullExpressionValue(r8, "res.res!!.version");
            r6.m(r8.longValue());
            MallCommodityCache r9 = VirtualMallResourceService.b(this.a);
            Object r10 = r4.f();
            Intrinsics.e(r10);
            List<Commodity> r11 = ((ListPreloadCommoditiesRes) r10).commodities;
            Intrinsics.checkNotNullExpressionValue(r11, "res.res!!.commodities");
            r9.c(r11);
            Object r12 = r4.f();
            Intrinsics.e(r12);
            Long r13 = ((ListPreloadCommoditiesRes) r12).page.offset;
            Intrinsics.checkNotNullExpressionValue(r13, "res.res!!.page.offset");
            long r14 = r13.longValue();
            Object r15 = r4.f();
            Intrinsics.e(r15);
            Long r16 = ((ListPreloadCommoditiesRes) r15).page.total;
            Intrinsics.checkNotNullExpressionValue(r16, "res.res!!.page.total");
            if (r14 >= r16.longValue()) goto L11;
            VirtualMallResourceService r17 = this.a;
            Intrinsics.e(r1);
            VirtualMallResourceService.h(r17, (ListPreloadCommoditiesRes) r4.f());
            return;
        L11:
            return;
        L8:
            if ((r1 instanceof g) == false) goto L13;
            m.d("VirtualMallResourceService", "preload fail " + r1, new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ VirtualMallResourceService b;
        final /* synthetic */ Function1 c;
        final /* synthetic */ Function2 d;

        public c(List r1, VirtualMallResourceService r2, Function1 r3, Function2 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isEmpty() == false) goto L6;
            Runnable r0 = new d(this.c);
        L5:
            u.X(r0, 0);
            return;
        L6:
            List r1 = this.a;
            ArrayList r3 = new ArrayList(r.w(r1, 10));
            Iterator r2 = r1.iterator();
            int r6 = 0;
        L8:
            if (r2.hasNext() == false) goto L17;
            com.duowan.hiyo.virtualmall.resource.a r7 = (com.duowan.hiyo.virtualmall.resource.a) r2.next();
            CommodityItem r8 = VirtualMallResourceService.b(this.b).e(r7);
            if (r8 == null) goto L12;
            long r9 = r8.getVersion();
        L14:
            if (r9 == 0) goto L16;
            r6 = r6 + 1;
        L16:
            r3.add(new CommoditySpecified.Builder().commodity_id(Long.valueOf(r7.b())).commodity_type(CommodityType.fromValue(r7.a())).version(Long.valueOf(r9)).build());
            goto L8
        L12:
            r9 = 0;
            goto L14
        L17:
            net.ihago.money.api.metadata.a r4 = VirtualMallResourceService.d(this.b);
            BatchGetCommoditiesReq r10 = new BatchGetCommoditiesReq.Builder().commodities(r3).build();
            Intrinsics.checkNotNullExpressionValue(r10, "Builder()\n              …\n                .build()");
            i0<RES> r5 = r4.a(r10).e();
            if ((r5 instanceof r0) == false) goto L25;
            BatchGetCommoditiesRes r11 = (BatchGetCommoditiesRes) ((r0) r5).f();
            StringBuilder r12 = new StringBuilder();
            r12.append("requestResource Success ids: ");
            r12.append(r3.size());
            r12.append(", cacheSize: ");
            r12.append(r6);
            r12.append(", ");
            Intrinsics.e(r11);
            r12.append(r11.commodities.size());
            r12.append(", ");
            r12.append(r11.cached_commodities.size());
            m.l("VirtualMallResourceService", r12.toString(), new Object[0]);
            MallCommodityCache r13 = VirtualMallResourceService.b(this.b);
            List<Commodity> r14 = r11.commodities;
            Intrinsics.checkNotNullExpressionValue(r14, "res.commodities");
            r13.c(r14);
            List r15 = this.a;
            ArrayList r16 = new ArrayList(r.w(r15, 10));
            Iterator r17 = r15.iterator();
        L21:
            if (r17.hasNext() == false) goto L23;
            r16.add(VirtualMallResourceService.b(this.b).i((com.duowan.hiyo.virtualmall.resource.a) r17.next()));
            goto L21
        L23:
            r0 = new e(this.c, r16);
            goto L5
        L25:
            if ((r5 instanceof g) == false) goto L33;
            StringBuilder r18 = new StringBuilder();
            r18.append("requestResource onFail ");
            r18.append(r3.size());
            r18.append(' ');
            g r19 = (g) r5;
            r18.append(r19.a());
            r18.append(", ");
            r18.append(r19.b());
            m.d("VirtualMallResourceService", r18.toString(), new Object[0]);
            u.X(new f(this.d, r5), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ Function1 a;

        public d(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(r.m());
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ List b;

        public e(Function1 r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Function2 a;
        final /* synthetic */ i0 b;

        public f(Function2 r1, i0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(Long.valueOf(((g) this.b).a()), ((g) this.b).b());
        }
    }

    public VirtualMallResourceService() {
        this.a = new VirtualMallResourceData();
        this.b = new MallCommodityCache();
        this.c = k.b(VirtualMallResourceService$tabCache$2.INSTANCE);
        this.f = k.b(VirtualMallResourceService$rpcService$2.INSTANCE);
        this.g = k.b(VirtualMallResourceService$tabRpcService$2.INSTANCE);
        this.h = k.b(new VirtualMallResourceService$pbNotify$2(this));
    }

    public static final /* synthetic */ MallCommodityCache b(VirtualMallResourceService r0) {
        return r0.b;
    }

    public static final /* synthetic */ int c(VirtualMallResourceService r0) {
        return r0.d;
    }

    public static final /* synthetic */ net.ihago.money.api.metadata.a d(VirtualMallResourceService r0) {
        return r0.n();
    }

    public static final /* synthetic */ ConcurrentHashMap e(VirtualMallResourceService r0) {
        return r0.p();
    }

    public static final /* synthetic */ Collection f(VirtualMallResourceService r0, List r1) {
        return r0.q(r1);
    }

    public static final /* synthetic */ void h(VirtualMallResourceService r0, ListPreloadCommoditiesRes r1) {
        r0.t(r1);
    }

    public static final /* synthetic */ void i(VirtualMallResourceService r0, int r1) {
        r0.d = r1;
    }

    private final VirtualMallResourceService$pbNotify$2.a l() {
        return (VirtualMallResourceService$pbNotify$2.a) this.h.getValue();
    }

    private final net.ihago.money.api.metadata.a n() {
        return (net.ihago.money.api.metadata.a) this.f.getValue();
    }

    private final ConcurrentHashMap<Long, CommodityTab> p() {
        return (ConcurrentHashMap) this.c.getValue();
    }

    private final Collection<CommodityTab> q(List<Long> r6) {
        ConcurrentHashMap<Long, CommodityTab> r0 = p();
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<Long, CommodityTab>> r2 = r0.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        Map.Entry<Long, CommodityTab> r3 = r2.next();
        if (r6.contains(Long.valueOf(r3.getKey().longValue())) == false) goto L4;
        r1.put(r3.getKey(), r3.getValue());
        goto L4
    L9:
        return r1.values();
    }

    private final net.ihago.money.api.globalmetadata.a s() {
        return (net.ihago.money.api.globalmetadata.a) this.g.getValue();
    }

    private final void t(ListPreloadCommoditiesRes r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r5, this), 0, r0.a());
    }

    private final void u(List<? extends com.duowan.hiyo.virtualmall.resource.a> r3, Function1<? super List<CommodityItem>, Unit> r4, Function2<? super Long, ? super String, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new c(r3, this, r4, r5), 0, r0.a());
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    @NotNull
    public List<CommodityItem> Ey(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        if (r5 == false) goto L5;
        final List<? extends com.duowan.hiyo.virtualmall.resource.a> r0 = r4;
    L6:
        m.l("VirtualMallResourceService", "getResource forceReq: " + r5 + ", reqIds: " + r0.size(), new Object[0]);
        if ((!r0.isEmpty()) == false) goto L9;
        u(r0, new VirtualMallResourceService$getResource$1(r0), VirtualMallResourceService$getResource$2.INSTANCE);
    L9:
        ArrayList r6 = new ArrayList(r.w(r4, 10));
        Iterator<T> r7 = r4.iterator();
    L11:
        if (r7.hasNext() == false) goto L13;
        r6.add(this.b.i((com.duowan.hiyo.virtualmall.resource.a) r7.next()));
        goto L11
    L13:
        return r6;
    L5:
        r0 = this.b.h(r4);
        goto L6
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    public void GM(@NotNull final List<? extends com.duowan.hiyo.virtualmall.resource.a> r5, boolean r6, @Nullable final Function1<? super List<CommodityItem>, Unit> r7, @Nullable final n<? super Long, ? super String, ? super List<CommodityItem>, Unit> r8) {
        Intrinsics.checkNotNullParameter(r5, "id");
        if (r6 == false) goto L5;
        final List<? extends com.duowan.hiyo.virtualmall.resource.a> r0 = r5;
    L6:
        m.l("VirtualMallResourceService", "getResource forceReq: " + r6 + ", reqIds: " + r0.size(), new Object[0]);
        if ((!r0.isEmpty()) == false) goto L9;
        u(r0, new VirtualMallResourceService$getResource$3(this, r5, r0, r7), new VirtualMallResourceService$getResource$4(this, r5, r0, r8));
        return;
    L9:
        List<CommodityItem> r9 = Uv(r5);
        m.l("VirtualMallResourceService", "getResource reqIds: " + r0.size() + ", resultList: " + r9.size(), new Object[0]);
        if (r7 == null) goto L14;
        r7.invoke(r9);
        return;
    L14:
        return;
    L5:
        r0 = this.b.h(r5);
        goto L6
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    @NotNull
    public CommodityLabel MA(long r5) {
        com.duowan.hiyo.virtualmall.resource.a r0 = new com.duowan.hiyo.virtualmall.resource.a(r5, CommodityType.CommodityTypeLabel);
        CommodityItem r1 = this.b.i(r0);
        if (r1.valid() == true) goto L6;
        u(r.e(r0), VirtualMallResourceService$getLabel$1.INSTANCE, VirtualMallResourceService$getLabel$2.INSTANCE);
    L6:
        if (r1.getLabel() != null) goto L8;
        r1.setLabel(new CommodityLabel(r5));
    L8:
        CommodityLabel r6 = r1.getLabel();
        Intrinsics.e(r6);
        return r6;
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    @NotNull
    public List<CommodityItem> Uv(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        com.duowan.hiyo.virtualmall.resource.a r1 = (com.duowan.hiyo.virtualmall.resource.a) r5.next();
        r0.add(this.b.i(r1));
        goto L4
    L6:
        ArrayList r6 = new ArrayList();
        Iterator r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L15;
        Object r3 = r2.next();
        if (((CommodityItem) r3).getCommodity() == null) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == false) goto L8;
        r6.add(r3);
        goto L8
    L12:
        r7 = false;
        goto L13
    L15:
        return r6;
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    public void preload() {
        com.yy.hiyo.proto.r.o().B(l());
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r0.a());
    }

    @Override // com.duowan.hiyo.virtualmall.resource.b
    public void zM(@NotNull Collection<Long> r6, boolean r7, @Nullable final Function1<? super Collection<CommodityTab>, Unit> r8) {
        Intrinsics.checkNotNullParameter(r6, "tabIds");
        if ((r6 instanceof Set) == false) goto L5;
        final List<Long> r0 = r.U0(r6);
    L6:
        m.l("VirtualMallResourceService", "getCommodityTab tabIds: " + r6.size() + ", set: " + r0.size() + ", forceReq: " + r7, new Object[0]);
        if (r7 == false) goto L9;
    L16:
        BatchGetCommodityTabReq r9 = new BatchGetCommodityTabReq.Builder().tab_ids(r0).build();
        net.ihago.money.api.globalmetadata.a r10 = s();
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        r10.a(r9).a().a(new VirtualMallResourceService$getCommodityTab$1(this, r0, r8)).a(VirtualMallResourceService$getCommodityTab$2.INSTANCE);
        return;
    L9:
        if (p().size() < r6.size()) goto L16;
        Collection<CommodityTab> r11 = q(r0);
        if (r11.size() != r0.size()) goto L16;
        m.l("VirtualMallResourceService", "getCommodityTab cache result.size: " + r11 + ".size", new Object[0]);
        if (r8 == null) goto L18;
        r8.invoke(r11);
        return;
    L18:
        return;
    L5:
        r0 = r.U0(r.Z0(r6));
        goto L6
    }
}
