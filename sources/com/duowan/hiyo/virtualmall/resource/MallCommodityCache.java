package com.duowan.hiyo.virtualmall.resource;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.g;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import commodity.CommodityType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityClassifyReference;
import net.ihago.money.api.metadata.BatchGetCommoditiesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class MallCommodityCache {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j a;

    @NotNull
    private final ConcurrentHashMap<com.duowan.hiyo.virtualmall.resource.a, CommodityItem> b;

    @NotNull
    private final BatchGetCommoditiesRes.Builder c;

    @NotNull
    private final j d;
    private long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public MallCommodityCache() {
        this.a = k.b(MallCommodityCache$filePath$2.INSTANCE);
        this.b = new ConcurrentHashMap();
        this.c = new BatchGetCommoditiesRes.Builder();
        this.d = k.b(MallCommodityCache$frequencyLimitExecutor$2.INSTANCE);
        this.e = d1.n("COMMODITY_PRELOAD_VERSION", 0);
    }

    public static /* synthetic */ void a(MallCommodityCache r0) {
        d(r0);
    }

    private final boolean b(List<Commodity> r9) {
        BatchGetCommoditiesRes.Builder r0 = this.c;
        monitor-enter(r0);
        boolean r1 = false;
        Iterator<T> r10 = r9.iterator();     // Catch: Throwable -> L29
    L6:
        if (r10.hasNext() == false) goto L27;
        Commodity r2 = (Commodity) r10.next();     // Catch: Throwable -> L29
        Long r4 = r2.commodity_id;     // Catch: Throwable -> L29
        Intrinsics.checkNotNullExpressionValue(r4, "it.commodity_id");     // Catch: Throwable -> L29
        long r5 = r4.longValue();     // Catch: Throwable -> L29
        CommodityType r6 = r2.commodity_type;     // Catch: Throwable -> L29
        Intrinsics.checkNotNullExpressionValue(r6, "it.commodity_type");     // Catch: Throwable -> L29
        com.duowan.hiyo.virtualmall.resource.a r3 = new com.duowan.hiyo.virtualmall.resource.a(r5, r6);     // Catch: Throwable -> L29
        ConcurrentHashMap<com.duowan.hiyo.virtualmall.resource.a, CommodityItem> r7 = this.b;     // Catch: Throwable -> L29
        CommodityItem r8 = r7.get(r3);     // Catch: Throwable -> L29
        if (r8 != null) goto L14;
        r8 = new CommodityItem(r3);     // Catch: Throwable -> L29
        CommodityItem r11 = r7.putIfAbsent(r3, r8);     // Catch: Throwable -> L29
        if (r11 == null) goto L14;
        r8 = r11;
    L14:
        CommodityItem r12 = r8;     // Catch: Throwable -> L29
        if (r12.getCommodity() != null) goto L18;
        List<Commodity> r13 = this.c.commodities;     // Catch: Throwable -> L29
    L17:
        r13.add(r2);     // Catch: Throwable -> L29
        r1 = true;
    L25:
        r12.update(r2);     // Catch: Throwable -> L29
        goto L6
    L18:
        Commodity r14 = r12.getCommodity();     // Catch: Throwable -> L29
        if (r14 == null) goto L21;
        Long r15 = r14.version;     // Catch: Throwable -> L29
    L23:
        if (Intrinsics.c(r15, r2.version) == true) goto L25;
        this.c.commodities.remove(r12.getCommodity());     // Catch: Throwable -> L29
        r13 = this.c.commodities;     // Catch: Throwable -> L29
        goto L17
    L21:
        r15 = null;
        goto L23
    L27:
        monitor-exit(r0);
        return r1;
    L29:
        th = move-exception;
        throw th;
    }

    private static final void d(MallCommodityCache r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n();
    }

    private final String f() {
        return (String) this.a.getValue();
    }

    private final g g() {
        return (g) this.d.getValue();
    }

    private final void l() {
        byte[] r2 = w1.q0(f() + File.separator + SystemUtils.f() + "_full_commodity.data");     // Catch: Exception -> L7
        if (r2 == null) goto L12;
        BatchGetCommoditiesRes r3 = BatchGetCommoditiesRes.ADAPTER.decode(r2);     // Catch: Exception -> L7
        m.l("DressCommodityCache", "readFromFile " + r3.commodities.size() + ", " + this.c.commodities.size() + ", " + f(), new Object[0]);     // Catch: Exception -> L7
        List<Commodity> r0 = r3.commodities;     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r0, "res.commodities");     // Catch: Exception -> L7
        b(r0);     // Catch: Exception -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        m.e("DressCommodityCache", e);
    }

    private final void n() {
        m.l("DressCommodityCache", "writeToFile " + this.c.commodities.size() + ", " + f(), new Object[0]);     // Catch: Exception -> L5
        w1.F0(this.c.build().encode(), f(), SystemUtils.f() + "_full_commodity.data");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.e("DressCommodityCache", e);
    }

    public final void c(@NotNull List<Commodity> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        boolean r0 = b(r4);
        m.l("DressCommodityCache", "addPbCommodities list: " + r4.size() + ", pbChanged: " + r0 + ", " + this.b.size(), new Object[0]);
        if (r0 == false) goto L6;
        g().a();
        g().execute(new d(this));
        return;
    }

    @Nullable
    public final CommodityItem e(@NotNull com.duowan.hiyo.virtualmall.resource.a r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.b.get(r2);
    }

    @NotNull
    public final List<com.duowan.hiyo.virtualmall.resource.a> h(@NotNull List<? extends com.duowan.hiyo.virtualmall.resource.a> r11) {
        Intrinsics.checkNotNullParameter(r11, "keys");
        long r0 = s1.l() / ((long) 1000);
        ArrayList r2 = new ArrayList(r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        com.duowan.hiyo.virtualmall.resource.a r4 = (com.duowan.hiyo.virtualmall.resource.a) r12.next();
        r2.add(o.a(r4, this.b.get(r4)));
        goto L4
    L6:
        ArrayList r13 = new ArrayList();
        Iterator r3 = r2.iterator();
    L8:
        if (r3.hasNext() == false) goto L39;
        Object r5 = r3.next();
        Pair r6 = (Pair) r5;
        boolean r7 = true;
        if (r6.getSecond() == null) goto L37;
        CommodityItem r8 = (CommodityItem) r6.getSecond();
        if (r8 != null) goto L14;
    L16:
        boolean r9 = false;
    L17:
        if (r9 == true) goto L37;
        CommodityItem r10 = (CommodityItem) r6.getSecond();
        Long r14 = null;
        if (r10 == null) goto L21;
        Commodity r15 = r10.getCommodity();
    L22:
        if (r15 == null) goto L37;
        CommodityItem r16 = (CommodityItem) r6.getSecond();
        if (r16 == null) goto L30;
        Commodity r17 = r16.getCommodity();
        if (r17 == null) goto L30;
        CommodityClassifyReference r18 = r17.classify_reference;
        if (r18 == null) goto L30;
        r14 = r18.expire_time;
    L30:
        if (r14 != null) goto L32;
        long r19 = r0;
    L34:
        if (r19 < r0) goto L37;
        r7 = false;
        goto L37
    L32:
        Intrinsics.checkNotNullExpressionValue(r14, "it.second?.commodity?.cl…rence?.expire_time ?: cur");
        r19 = r14.longValue();
        goto L34
    L21:
        r15 = null;
        goto L22
    L14:
        if (r8.valid() == true) goto L16;
        r9 = true;
    L37:
        if (r7 == false) goto L8;
        r13.add(r5);
        goto L8
    L39:
        ArrayList r1 = new ArrayList(r.w(r13, 10));
        Iterator r110 = r13.iterator();
    L41:
        if (r110.hasNext() == false) goto L43;
        r1.add((com.duowan.hiyo.virtualmall.resource.a) ((Pair) r110.next()).getFirst());
        goto L41
    L43:
        return r1;
    }

    @NotNull
    public final CommodityItem i(@NotNull com.duowan.hiyo.virtualmall.resource.a r3) {
        Intrinsics.checkNotNullParameter(r3, "key");
        ConcurrentHashMap<com.duowan.hiyo.virtualmall.resource.a, CommodityItem> r0 = this.b;
        CommodityItem r1 = r0.get(r3);
        if (r1 != null) goto L8;
        r1 = new CommodityItem(r3);
        CommodityItem r4 = r0.putIfAbsent(r3, r1);
        if (r4 == null) goto L8;
        r1 = r4;
    L8:
        Intrinsics.checkNotNullExpressionValue(r1, "cache.getOrPut(key) {\n  …modityItem(key)\n        }");
        return r1;
    }

    public final long j() {
        return this.e;
    }

    public final void k() {
        l();
    }

    public final void m(long r2) {
        d1.x("COMMODITY_PRELOAD_VERSION", r2);
    }
}
