package com.yy.hiyo.wallet.pay.sku.strategy;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class ISkuStrategy {

    @NotNull
    public static final b e = null;
    private final int a;

    @NotNull
    private final com.yy.hiyo.wallet.pay.sku.strategy.b b;

    @NotNull
    private final ConcurrentHashMap<String, com.yy.billing.base.c> c;

    @NotNull
    private final j d;

    protected final class a implements Runnable {

        @NotNull
        private final n a;

        @NotNull
        private final ProductType b;

        @NotNull
        private final String c;

        @Nullable
        private final com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> d;
        final /* synthetic */ ISkuStrategy f;

        public a(@NotNull ISkuStrategy r2, @NotNull n r3, @NotNull ProductType r4, @Nullable String r5, com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> r6) {
            Intrinsics.checkNotNullParameter(r3, "pay");
            Intrinsics.checkNotNullParameter(r4, "type");
            Intrinsics.checkNotNullParameter(r5, "sku");
            this.f = r2;
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        @Nullable
        public final com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> a() {
            return this.d;
        }

        @NotNull
        public final n b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @NotNull
        public final ProductType d() {
            return this.b;
        }

        public final void e() {
            u.X(this, 5000);
            ISkuStrategy.a(this.f, this);
        }

        public final void f() {
            u.Y(this);
            ISkuStrategy.e(this.f, this);
        }

        @Override // java.lang.Runnable
        public void run() {
            ISkuStrategy.d(this.f, this);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.pay.callback.a<List<? extends com.yy.billing.base.c>> {
        final /* synthetic */ ISkuStrategy a;
        final /* synthetic */ List<String> b;
        final /* synthetic */ long c;

        c(ISkuStrategy r1, List<String> r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(List<? extends com.yy.billing.base.c> r1) {
            d(r1);
        }

        public void d(@Nullable List<com.yy.billing.base.c> r6) {
            m.l("FTPayStrategy", "query onSucceed data.size: %d", new Object[]{Integer.valueOf(r.t(r6))});
            if (r6 == null) goto L5;
            long r0 = this.c;
            ISkuStrategy r2 = this.a;
            r2.j().a(r2.l(), r6, System.currentTimeMillis() - r0);
            ISkuStrategy.c(r2, r6);
            Unit r7 = Unit.a;
        L6:
            if (r7 != null) goto L9;
            ISkuStrategy.b(this.a, this.b);
            return;
        L9:
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, @Nullable String r4) {
            m.d("FTPayStrategy", "query onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
            ISkuStrategy.b(this.a, this.b);
        }
    }

    static {
        e = new b(null);
    }

    public ISkuStrategy(int r2, @NotNull com.yy.hiyo.wallet.pay.sku.strategy.b r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r2;
        this.b = r3;
        this.c = new ConcurrentHashMap();
        this.d = k.b(ISkuStrategy$callbackMap$2.INSTANCE);
    }

    public static final /* synthetic */ void a(ISkuStrategy r0, a r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ void b(ISkuStrategy r0, List r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void c(ISkuStrategy r0, List r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ void d(ISkuStrategy r0, a r1) {
        r0.p(r1);
    }

    public static final /* synthetic */ List e(ISkuStrategy r0, a r1) {
        return r0.s(r1);
    }

    private final void f(a r4) {
        CopyOnWriteArrayList<a> r0 = h().get(r4.c());
        if (r0 != null) goto L6;
        r0 = new CopyOnWriteArrayList();
        h().put(r4.c(), r0);
    L6:
        if (r0.contains(r4) == true) goto L9;
        r0.add(r4);
        return;
    }

    private final void n(List<String> r5) {
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        String r0 = (String) r6.next();
        CopyOnWriteArrayList<a> r1 = h().remove(r0);
        if (r1 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r1, "remove(it)");
        Iterator<T> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        a r3 = (a) r2.next();
        r3.f();
        PayUtils.i(r3.a(), 60002, "从gp查询商品详情返回失败");
        goto L9
    }

    private final void o(List<com.yy.billing.base.c> r4) {
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        com.yy.billing.base.c r0 = (com.yy.billing.base.c) r5.next();
        CopyOnWriteArrayList<a> r1 = h().remove(r0.c());
        if (r1 == null) goto L4;
        Intrinsics.checkNotNullExpressionValue(r1, "remove(it.productId)");
        Iterator<T> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L4;
        a r3 = (a) r2.next();
        r3.f();
        PayUtils.l(r3.a(), r0);
        goto L9
    }

    private final void p(a r5) {
        List<a> r0 = s(r5);
        PayUtils.i(r5.a(), 60001, "查询商品详情超时");
        if (r0 == null) goto L8;
        a r1 = r0.get(0);
        if (r1 == null) goto L9;
        q(r1.b(), r1.d(), kotlin.collections.r.r(new String[]{r1.c()}));
        return;
    L9:
        return;
    }

    private final void q(n r4, ProductType r5, List<String> r6) {
        r4.b(r5, r6, new c(this, r6, System.currentTimeMillis()));
    }

    private final List<a> s(a r5) {
        Iterator<Map.Entry<String, CopyOnWriteArrayList<a>>> r0 = h().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        Map.Entry<String, CopyOnWriteArrayList<a>> r1 = r0.next();
        if (r1.getValue().remove(r5) == false) goto L4;
        if (r1.getValue().isEmpty() == false) goto L11;
        h().remove(r1.getKey(), r1.getValue());
        return null;
    L11:
        return r1.getValue();
    L16:
        return null;
    }

    @NotNull
    protected final ConcurrentHashMap<String, com.yy.billing.base.c> g() {
        return this.c;
    }

    @NotNull
    protected final ConcurrentHashMap<String, CopyOnWriteArrayList<a>> h() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    @Nullable
    public com.yy.billing.base.c i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        return this.c.get(r2);
    }

    @NotNull
    public final com.yy.hiyo.wallet.pay.sku.strategy.b j() {
        return this.b;
    }

    @Nullable
    public com.yy.billing.base.c k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        return this.c.get(r2);
    }

    public final int l() {
        return this.a;
    }

    public final boolean m(int r2) {
        int r0 = this.a;
        if ((r2 & r0) != r0) goto L5;
        return true;
    L5:
        return false;
    }

    public void r(@NotNull n r10, @NotNull ProductType r11, @NotNull String r12, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> r13) {
        Intrinsics.checkNotNullParameter(r10, "pay");
        Intrinsics.checkNotNullParameter(r11, "type");
        Intrinsics.checkNotNullParameter(r12, "sku");
        boolean r0 = !h().containsKey(r12);
        a r8 = new a(this, r10, r11, r12, r13);
        f(r8);
        r8.e();
        if (r0 == false) goto L6;
        q(r10, r11, kotlin.collections.r.r(new String[]{r12}));
        return;
    }

    public void t(@NotNull List<com.yy.billing.base.c> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        com.yy.billing.base.c r0 = (com.yy.billing.base.c) r5.next();
        this.c.put(r0.c(), r0);
        goto L4
    }
}
