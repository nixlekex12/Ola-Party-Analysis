package com.yy.mobile.framework.revenue.gppay;

import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.android.billingclient.api.BillingClient;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class BillingErrorHandler {

    @NotNull
    public static final a e = null;

    @NotNull
    private final BillingClient a;

    @NotNull
    private final Runnable b;
    private int c;

    @NotNull
    private final List<Integer> d;

    @Metadata
    @VisibleForTesting
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements com.android.billingclient.api.f {
        final /* synthetic */ BillingErrorHandler a;
        final /* synthetic */ Function0<Unit> b;

        b(BillingErrorHandler r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.android.billingclient.api.f
        public void a(@NotNull com.android.billingclient.api.g r3) {
            Intrinsics.checkNotNullParameter(r3, "result");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingErrorHandler", "onBillingSetupFinished: result = " + r3.b());
            if (r3.b() == 0) goto L10;
        L8:
            this.b.invoke();
            return;
        L10:
            BillingErrorHandler.a(this.a).run();     // Catch: Exception -> L6
            return;
        L6:
            e = move-exception;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.BillingErrorHandler", "retryAfterReconnection error", e);
            goto L8
        }

        @Override // com.android.billingclient.api.f
        public void d() {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.BillingErrorHandler", "onBillingServiceDisconnected");
        }
    }

    static {
        e = new a(null);
    }

    public BillingErrorHandler(@NotNull BillingClient r2, @NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, "billingClient");
        Intrinsics.checkNotNullParameter(r3, "onRetryCallback");
        this.a = r2;
        this.b = r3;
        this.d = new ArrayList();
    }

    public static final /* synthetic */ Runnable a(BillingErrorHandler r0) {
        return r0.b;
    }

    public static final /* synthetic */ void b(BillingErrorHandler r0, com.android.billingclient.api.g r1, com.yy.mobile.framework.revenue.gppay.b r2) {
        r0.e(r1, r2);
    }

    private final void e(com.android.billingclient.api.g r2, com.yy.mobile.framework.revenue.gppay.b r3) {
        r3.a(r2, this.c);
        this.c = 3;
    }

    private final boolean f(Function0<Unit> r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingErrorHandler", "retryAfterReconnection: isReady = " + this.a.d() + ", tries = " + this.c);
        this.c = this.c + 1;
        this.a.j(new b(this, r4));
        return true;
    }

    private final boolean h() {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingErrorHandler", "simpleRetry: tries = " + this.c);
        this.c = this.c + 1;
        this.b.run();     // Catch: Exception -> L5
        return true;
    L5:
        e = move-exception;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.BillingErrorHandler", "simpleRetry error", e);
        return false;
    }

    public final int c() {
        return this.c;
    }

    @MainThread
    public final void d(@NotNull final com.android.billingclient.api.g r5, @NotNull final com.yy.mobile.framework.revenue.gppay.b r6) {
        Intrinsics.checkNotNullParameter(r5, "result");
        Intrinsics.checkNotNullParameter(r6, "onFailureCallback");
        if (r5.b() != 0) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.BillingErrorHandler", "handle result is ok, ignore");
        return;
    L6:
        boolean r3 = false;
        if (this.c >= 3) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L23;
        int r1 = r5.b();
        if (r1 != (-3)) goto L14;
    L21:
        r3 = h();
    L22:
        r0 = r3;
        goto L23
    L14:
        if (r1 != (-1)) goto L16;
        r3 = f(new BillingErrorHandler$handle$1(this, r5, r6));
        goto L22
    L16:
        if (r1 == 2) goto L21;
        if (r1 == 6) goto L21;
    L23:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.BillingErrorHandler", "handle result: code = " + r5.b() + ", retry = " + r0);
        if (r0 == true) goto L26;
        e(r5, r6);
        return;
    L26:
        this.d.add(Integer.valueOf(r5.b()));
        return;
    L9:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.BillingErrorHandler", "the maximum number of retries has been reached, no more retries");
        r0 = false;
        goto L10
    }

    @NotNull
    public final String g() {
        return r.r0(this.d, "->", null, null, 0, null, null, 62, null);
    }
}
