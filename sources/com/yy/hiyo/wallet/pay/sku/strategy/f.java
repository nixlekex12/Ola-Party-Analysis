package com.yy.hiyo.wallet.pay.sku.strategy;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import com.yy.hiyo.wallet.base.ProductType;
import com.yy.hiyo.wallet.base.n;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.io.File;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f extends ISkuStrategy {

    @NotNull
    private final String f;
    private final Type g;

    @NotNull
    private final ConcurrentHashMap<String, com.yy.billing.base.c> h;

    public static final class a extends com.google.gson.reflect.a<Map<String, ? extends com.yy.billing.base.c>> {
        a() {
        }
    }

    public f(int r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r3, r4);
        this.f = com.yy.base.utils.filestorage.b.l().c(true, "wallet").getAbsolutePath() + File.separator + "sku_details.txt";
        this.g = new a().getType();
        this.h = new ConcurrentHashMap();
        u.q(new d(this));
    }

    public static /* synthetic */ void u(f r0) {
        y(r0);
    }

    public static /* synthetic */ void v(f r0) {
        w(r0);
    }

    private static final void w(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.x();
    }

    private final void x() {
        ConcurrentHashMap<String, com.yy.billing.base.c> r0 = g();
        monitor-enter(r0);
        Boolean r1 = Boolean.valueOf(w1.j0(this.f));     // Catch: Throwable -> L15
        if (com.yy.appbase.extension.a.a(Boolean.valueOf(r1.booleanValue())) == true) goto L8;
        r1 = null;
    L8:
        if (r1 == null) goto L13;
        r1.booleanValue();     // Catch: Throwable -> L15
        Map<? extends String, ? extends com.yy.billing.base.c> r2 = (Map) com.yy.base.utils.json.a.h(this.f, this.g);     // Catch: Throwable -> L15
        if (r2 == null) goto L12;
        this.h.putAll(r2);     // Catch: Throwable -> L15
        g().putAll(r2);     // Catch: Throwable -> L15
    L12:
        Unit r3 = Unit.a;     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private static final void y(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z();
    }

    private final void z() {
        ConcurrentHashMap<String, com.yy.billing.base.c> r0 = g();
        monitor-enter(r0);
        com.yy.base.utils.json.a.q(this.f, g(), this.g);     // Catch: Throwable -> L7
        Unit r1 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(r0);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    @Nullable
    public com.yy.billing.base.c i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        com.yy.billing.base.c r0 = g().get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return k(r2);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    @Nullable
    public com.yy.billing.base.c k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sku");
        return this.h.get(r2);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void r(@NotNull n r2, @NotNull ProductType r3, @NotNull String r4, @Nullable com.yy.hiyo.wallet.base.pay.callback.a<com.yy.billing.base.c> r5) {
        Intrinsics.checkNotNullParameter(r2, "pay");
        Intrinsics.checkNotNullParameter(r3, "type");
        Intrinsics.checkNotNullParameter(r4, "sku");
        com.yy.billing.base.c r0 = i(r4);
        if (r0 != null) goto L5;
        super.r(r2, r3, r4, r5);
        return;
    L5:
        PayUtils.l(r5, r0);
    }

    @Override // com.yy.hiyo.wallet.pay.sku.strategy.ISkuStrategy
    public void t(@NotNull List<com.yy.billing.base.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        super.t(r2);
        u.q(new e(this));
    }
}
