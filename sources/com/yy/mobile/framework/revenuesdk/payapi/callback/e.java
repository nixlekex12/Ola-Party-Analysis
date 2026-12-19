package com.yy.mobile.framework.revenuesdk.payapi.callback;

import android.os.Looper;
import com.yy.mobile.framework.revenuesdk.baseapi.PurchaseStatus;
import com.yy.mobile.framework.revenuesdk.baseapi.utils.f;
import com.yy.mobile.framework.revenuesdk.payapi.payservice.IPayMethod;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final ConcurrentHashMap<String, a> b = null;

    @NotNull
    private static final ConcurrentHashMap<String, b> c = null;

    @Metadata
    public static final class a {

        @NotNull
        private final com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> a;

        @NotNull
        private final com.yy.mobile.framework.revenuesdk.baseapi.c b;

        @NotNull
        private final Runnable c;

        public a(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> r2, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.c r3, @NotNull Runnable r4) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            Intrinsics.checkNotNullParameter(r3, "bean");
            Intrinsics.checkNotNullParameter(r4, "timeoutRunnable");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @NotNull
        public final com.yy.mobile.framework.revenuesdk.baseapi.c a() {
            return this.b;
        }

        @NotNull
        public final com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> b() {
            return this.a;
        }

        @NotNull
        public final Runnable c() {
            return this.c;
        }
    }

    @Metadata
    public static final class b {
        private final boolean a;
        private final int b;

        @Nullable
        private final com.yy.mobile.framework.revenuesdk.baseapi.deliver.a c;

        public b(boolean r1, int r2, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Nullable
        public final com.yy.mobile.framework.revenuesdk.baseapi.deliver.a a() {
            return this.c;
        }

        public final int b() {
            return this.b;
        }

        public final boolean c() {
            return this.a;
        }
    }

    static {
        a = new e();
        b = new ConcurrentHashMap();
        c = new ConcurrentHashMap();
    }

    private e() {
    }

    public static /* synthetic */ void a(String r0) {
        e(r0);
    }

    public static /* synthetic */ void b(com.yy.mobile.framework.revenuesdk.baseapi.a r0, int r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        h(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(com.yy.mobile.framework.revenuesdk.baseapi.a r0, String r1, com.yy.mobile.framework.revenuesdk.baseapi.c r2) {
        j(r0, r1, r2);
    }

    @JvmStatic
    public static final void d(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> r4, @Nullable String r5, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.c r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r6, "bean");
        Intrinsics.checkNotNullParameter(r7, "result");
        if ((r4 instanceof com.yy.mobile.framework.revenuesdk.payapi.callback.a) == true) goto L7;
        String r8 = "callback not is DeliverCallback";
    L5:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", r8);
        a.i(r4, r6, r7);
        return;
    L7:
        boolean r0 = false;
        if (r5 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == false) goto L16;
        r8 = "payload is empty or null";
        goto L5
    L16:
        final String r9 = com.yy.mobile.framework.revenuesdk.baseapi.utils.c.a(r5);
        if (r9 != null) goto L19;
    L20:
        r0 = true;
    L21:
        if (r0 == false) goto L23;
        r8 = "chOrderId is empty or null";
        goto L5
    L23:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", "save deliver callback success: chOrderId = " + r9);
        Runnable r10 = new com.yy.mobile.framework.revenuesdk.payapi.callback.b(r9);
        ConcurrentHashMap<String, a> r1 = b;
        Intrinsics.checkNotNullExpressionValue(r9, "chOrderId");
        r1.put(r9, new a(r4, r6, r10));
        f.b().c().u(r10, 15000);
        b r11 = c.remove(r9);
        if (r11 == null) goto L27;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", "already call onDeliverResult");
        f(r11.c(), r11.b(), r11.a());
        return;
    L27:
        return;
    L19:
        if (r9.length() != 0) goto L21;
    L10:
        if (r5.length() == 0) goto L13;
        r3 = false;
        goto L14
    }

    private static final void e(String r2) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayCallbackHelper", "call callback timeout");
        e r0 = a;
        Intrinsics.checkNotNullExpressionValue(r2, "chOrderId");
        r0.k(r2);
    }

    @JvmStatic
    public static final void f(boolean r3, int r4, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.deliver.a r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayCallbackHelper", "onDeliverResult: isSuccess = " + r3 + ", resCode = " + r4 + ", info = " + r5);
        if (r5 != null) goto L7;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayCallbackHelper", "onDeliverResult fail: info is null");
        return;
    L7:
        if (r5.a().length() != 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L13;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayCallbackHelper", "onDeliverResult fail: chOrderId is empty");
        return;
    L13:
        a r1 = b.remove(r5.a());
        if (r1 != null) goto L17;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.PayCallbackHelper", "onDeliverResult fail: callback not found");
        c.put(r5.a(), new b(r3, r4, r5));
        return;
    L17:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", "onDeliverResult success");
        f.b().c().W(r1.c());
        com.yy.mobile.framework.revenuesdk.baseapi.c r6 = r1.a().b();
        if (r3 == false) goto L23;
        PurchaseStatus r7 = PurchaseStatus.DELIVER_SUCCESS;
        r6.w(r7);
        if ((r1.b() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L22;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r1.b()).d(r7, r6);
    L22:
        a.i(r1.b(), r6, "Deliver fail");
        return;
    L23:
        PurchaseStatus r8 = PurchaseStatus.DELIVER_FAIL;
        r6.w(r8);
        if ((r1.b() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L26;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r1.b()).d(r8, r6);
    L26:
        a.g(r1.b(), r6, r4, "Deliver success");
        return;
    L9:
        r0 = false;
        goto L10
    }

    private final void g(final com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> r3, final com.yy.mobile.framework.revenuesdk.baseapi.c r4, final int r5, final String r6) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", "call readCallOnFail");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        r3.b(r5, r6, r4);
        return;
    L5:
        f.b().c().execute(new d(r3, r5, r6, r4));
    }

    private static final void h(com.yy.mobile.framework.revenuesdk.baseapi.a r1, int r2, String r3, com.yy.mobile.framework.revenuesdk.baseapi.c r4) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r3, "$result");
        Intrinsics.checkNotNullParameter(r4, "$bean");
        r1.b(r2, r3, r4);
    }

    private final void i(final com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> r3, final com.yy.mobile.framework.revenuesdk.baseapi.c r4, final String r5) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.PayCallbackHelper", "call readCallOnSuccess");
        if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == false) goto L5;
        r3.a(r5, r4);
        return;
    L5:
        f.b().c().execute(new c(r3, r5, r4));
    }

    private static final void j(com.yy.mobile.framework.revenuesdk.baseapi.a r1, String r2, com.yy.mobile.framework.revenuesdk.baseapi.c r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "$result");
        Intrinsics.checkNotNullParameter(r3, "$bean");
        r1.a(r2, r3);
    }

    private final void k(String r4) {
        a r5 = b.remove(r4);
        if (r5 != null) goto L6;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.PayCallbackHelper", "timeout fail: callback not found");
        return;
    L6:
        com.yy.mobile.framework.revenuesdk.baseapi.c r0 = r5.a().b();
        PurchaseStatus r1 = PurchaseStatus.DELIVER_FAIL;
        r0.w(r1);
        if ((r5.b() instanceof com.yy.mobile.framework.revenuesdk.payapi.c) == false) goto L9;
        ((com.yy.mobile.framework.revenuesdk.payapi.c) r5.b()).d(r1, r0);
    L9:
        com.yy.mobile.framework.revenuesdk.baseapi.a<? super Object> r6 = r5.b();
        IPayMethod.Status r2 = IPayMethod.Status.CALLBACK_TIMEOUT;
        r6.b(r2.getCode(), r2.getMessage(), r0);
    }
}
