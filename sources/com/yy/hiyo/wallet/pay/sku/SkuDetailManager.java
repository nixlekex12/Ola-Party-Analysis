package com.yy.hiyo.wallet.pay.sku;

import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.billing.base.c;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.base.pay.bean.d;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy;
import com.yy.hiyo.wallet.pay.sku.strategy.b;
import com.yy.hiyo.wallet.pay.sku.strategy.f;
import com.yy.socialplatformbase.platform.google.billing.IGooglePay$VERSION;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SkuDetailManager implements b {

    @NotNull
    public static final a g = null;
    private volatile boolean a;

    @NotNull
    private final j b;

    @NotNull
    private final Map<Integer, ISkuStrategy> c;

    @NotNull
    private final j d;

    @NotNull
    private final j e;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public SkuDetailManager() {
        this.b = k.b(SkuDetailManager$pay$2.INSTANCE);
        this.c = new LinkedHashMap();
        this.d = k.b(SkuDetailManager$isOpen$2.INSTANCE);
        this.e = k.b(SkuDetailManager$queryStrategy$2.INSTANCE);
        this.f = k.b(SkuDetailManager$reportStrategy$2.INSTANCE);
    }

    private final n b() {
        return (n) this.b.getValue();
    }

    private final int c() {
        return ((Number) this.e.getValue()).intValue();
    }

    private final int d() {
        return ((Number) this.f.getValue()).intValue();
    }

    private final boolean f() {
        if (PayUtils.o() != IGooglePay$VERSION.V2_0_3) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean g() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    private final boolean h(int r2) {
        if ((d() & r2) != r2) goto L5;
    L8:
        return true;
    L5:
        if ((c() & r2) == r2) goto L8;
        return false;
    }

    private final String i() {
        return Locale.getDefault().getCountry() + '_' + SystemUtils.f();
    }

    private final void k(c r8, long r9) {
        String r10 = r8.c();
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "pay");
        ISkuStrategy r1 = this.c.get(1);
        if (r1 == null) goto L7;
        c r2 = r1.k(r10);
        if (r2 == null) goto L7;
        r0.h("sfield", r2.b());
        r0.f("ifield", (int) (r2.d() / ((long) 1000)));
    L7:
        ISkuStrategy r3 = this.c.get(2);
        if (r3 == null) goto L12;
        c r4 = r3.k(r10);
        if (r4 == null) goto L12;
        r0.h("sfieldtwo", r4.b());
        r0.f("ifieldtwo", (int) (r4.d() / ((long) 1000)));
    L12:
        ISkuStrategy r5 = this.c.get(4);
        if (r5 == null) goto L17;
        c r6 = r5.k(r10);
        if (r6 == null) goto L17;
        r0.h("sfieldthree", r6.b());
        r0.f("ifieldthree", (int) (r6.d() / ((long) 1000)));
    L17:
        r0.h("sfieldfour", r10);
        r0.f("ifieldfour", (int) r9);
        r0.h("sfieldfive", "bizhong-" + i());
        i.M(r0);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.b
    public void a(int r3, @NotNull List<c> r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "list");
        ISkuStrategy r0 = this.c.get(Integer.valueOf(r3));
        if (r0 == null) goto L6;
        r0.t(r4);
    L6:
        if ((d() & r3) != r3) goto L11;
        Iterator<T> r1 = r4.iterator();
    L9:
        if (r1.hasNext() == false) goto L11;
        k((c) r1.next(), r5);
    L11:
        Map<Integer, ISkuStrategy> r6 = this.c;
        LinkedHashMap r7 = new LinkedHashMap();
        Iterator<Map.Entry<Integer, ISkuStrategy>> r8 = r6.entrySet().iterator();
    L13:
        if (r8.hasNext() == false) goto L20;
        Map.Entry<Integer, ISkuStrategy> r2 = r8.next();
        if (r2.getKey().intValue() == r3) goto L17;
        boolean r9 = true;
    L18:
        if (r9 == false) goto L13;
        r7.put(r2.getKey(), r2.getValue());
        goto L13
    L17:
        r9 = false;
        goto L18
    L20:
        Iterator r10 = r7.entrySet().iterator();
    L22:
        if (r10.hasNext() == false) goto L24;
        ((ISkuStrategy) ((Map.Entry) r10.next()).getValue()).t(r4);
        goto L22
    }

    @Nullable
    public final c e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "productId");
        l();
        ISkuStrategy r0 = this.c.get(1);
        c r1 = null;
        if (r0 == null) goto L5;
        c r2 = r0.i(r4);
    L6:
        if (r2 != null) goto L11;
        ISkuStrategy r3 = this.c.get(2);
        if (r3 == null) goto L10;
        r2 = r3.i(r4);
        goto L11
    L10:
        r2 = null;
    L11:
        if (r2 != null) goto L17;
        ISkuStrategy r5 = this.c.get(4);
        if (r5 == null) goto L16;
        r1 = r5.i(r4);
    L16:
        return r1;
    L17:
        return r2;
    L5:
        r2 = null;
        goto L6
    }

    public final void j(@NotNull d r10, @NotNull com.yy.hiyo.wallet.base.pay.callback.a<c> r11) {
        Intrinsics.checkNotNullParameter(r10, "info");
        Intrinsics.checkNotNullParameter(r11, "callback");
        l();
        ProductType r0 = PayUtils.x(r10.n());
        String r1 = r10.m();
        ArrayList r2 = new ArrayList();
        r2.add(1);
        r2.add(2);
        r2.add(4);
        if (r10.w() == false) goto L5;
    L8:
        Iterator r12 = r2.iterator();
    L10:
        if (r12.hasNext() == false) goto L20;
        ISkuStrategy r7 = this.c.get(Integer.valueOf(((Number) r12.next()).intValue()));
        if (r7 == null) goto L10;
        if (r7.m(c()) == true) goto L17;
        r7 = null;
    L17:
        if (r7 == null) goto L10;
        n r13 = b();
        Intrinsics.checkNotNullExpressionValue(r13, "pay");
        Intrinsics.checkNotNullExpressionValue(r1, "sku");
        r7.r(r13, r0, r1, r11);
        return;
    L20:
        String r14 = "boss查询开关为关闭，即不需要查询";
    L7:
        PayUtils.i(r11, 60003, r14);
        if (d() <= 0) goto L47;
        Iterator r15 = r2.iterator();
    L25:
        if (r15.hasNext() == false) goto L48;
        ISkuStrategy r16 = this.c.get(Integer.valueOf(((Number) r15.next()).intValue()));
        if (r16 == null) goto L25;
        if (r16.m(d()) == true) goto L32;
        r16 = null;
    L32:
        if (r16 == null) goto L25;
        n r17 = b();
        Intrinsics.checkNotNullExpressionValue(r17, "pay");
        Intrinsics.checkNotNullExpressionValue(r1, "sku");
        r16.r(r17, r0, r1, null);
        return;
    L48:
        return;
    L47:
        return;
    L5:
        if (f() == true) goto L8;
        r14 = "充值列表查询开关为关闭，即不需要查询";
        goto L7
    }

    public final void l() {
        if (this.a == false) goto L5;
        return;
    L5:
        m.l("FTPaySkuDetail", "startup isOpen: %b, queryStrategy: 0b%s, reportStrategy: 0b%s", new Object[]{Boolean.valueOf(g()), Integer.toBinaryString(c()), Integer.toBinaryString(d())});
        if (h(1) == false) goto L9;
        this.c.put(1, new com.yy.hiyo.wallet.pay.sku.strategy.c(1, this));
    L9:
        if (h(2) == false) goto L12;
        this.c.put(2, new com.yy.hiyo.wallet.pay.sku.strategy.a(2, this));
    L12:
        if (h(4) == false) goto L14;
        this.c.put(4, new f(4, this));
    L14:
        this.a = true;
    }
}
