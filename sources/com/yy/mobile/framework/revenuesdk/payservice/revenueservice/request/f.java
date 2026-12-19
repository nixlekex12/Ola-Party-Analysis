package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request;

import android.os.Looper;
import com.yy.mobile.framework.revenuesdk.baseapi.RetryPolicy;
import com.yy.mobile.framework.revenuesdk.payapi.request.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f extends com.yy.mobile.framework.revenuesdk.payservice.revenueservice.e implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a {

    @NotNull
    public static final a u = null;
    private final int h;
    private final int i;

    @NotNull
    private final l j;

    @Nullable
    private final c k;

    @Nullable
    private final com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f l;
    private int m;
    private int n;
    private int o;
    private int p;

    @Nullable
    private com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a q;
    private boolean r;

    @Nullable
    private Object s;

    @NotNull
    private String t;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final f a(int r13, int r14, @NotNull l r15, @NotNull c r16, @NotNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r17, int r18, int r19, int r20, int r21) {
            Intrinsics.checkNotNullParameter(r15, "params");
            Intrinsics.checkNotNullParameter(r16, "encoder");
            Intrinsics.checkNotNullParameter(r17, "iDataSender");
            r15.C(com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a());
            f r11 = new f(r13, r14, r15, r16, r17, r18, r19, r20, r21);
            String r0 = r15.l();
            Intrinsics.e(r0);
            r11.u(r0);
            d0 r1 = d0.a;
            String r2 = String.format("obtain seq = %s", Arrays.copyOf(new Object[]{r11.s()}, 1));
            Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(format, *args)");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RetryRequestJob", r2);
            return r11;
        }
    }

    static {
        u = new a(null);
    }

    public f(int r9, int r10, @NotNull l r11, @Nullable c r12, @Nullable com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r13, int r14, int r15, int r16, int r17) {
        Intrinsics.checkNotNullParameter(r11, "params");
        Looper r0 = Looper.getMainLooper();
        Intrinsics.checkNotNullExpressionValue(r0, "getMainLooper()");
        super(d.a(r0), r16, r14, r15, r17);
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.t = "";
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public void a(@Nullable Object r1) {
        this.s = r1;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public int b() {
        return this.h;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    @Nullable
    public Object c() {
        return this.s;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.RetryPolicy
    public void d() {
        d0 r0 = d0.a;
        String r1 = String.format("retryCountExhaust command = %d, appId = %d, seq = %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.h), Integer.valueOf(this.i), this.t}, 3));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("RetryRequestJob", r1, new Object[0]);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r3 = this.l;
        if (r3 == null) goto L6;
        int r4 = this.h;
        String r5 = this.t;
        RetryPolicy.Status r2 = RetryPolicy.Status.RETRY_COUNT_EXHAUST;
        r3.a(r4, r5, r2.getCode(), r2.getMessage(), true);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    @NotNull
    public String e() {
        return this.t;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.e
    public void q() {
        d0 r0 = d0.a;
        String r1 = String.format("onRetry command = %d, appId = %d, seq = %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.h), Integer.valueOf(this.i), this.t}, 3));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RetryRequestJob", r1);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r2 = this.l;
        Intrinsics.e(r2);
        String r3 = this.t;
        String r4 = this.j.p();
        com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a r5 = this.q;
        Intrinsics.e(r5);
        byte[] r6 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r6, "req!!.marshall()");
        r2.c(r3, r4, r6);
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public boolean run() {
        if (this.l == null) goto L18;
        c r0 = this.k;
        if (r0 == null) goto L18;
        if (this.r == false) goto L10;
        return true;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a r1 = r0.a(this.h, this.i, this.j);
        this.q = r1;
        if (r1 != null) goto L13;
        boolean r2 = true;
    L14:
        if (r2 != true) goto L16;
        return false;
    L16:
        this.r = true;
        j();
        return this.r;
    L13:
        r2 = false;
    L18:
        return false;
    }

    @NotNull
    public final String s() {
        return this.t;
    }

    public final void t(int r7, @Nullable String r8) {
        switch(r7) {
            case 408: goto L6;
            case 504: goto L6;
            case 110001: goto L6;
            case 110003: goto L6;
            case 200408: goto L6;
            case 200504: goto L6;
            default: goto L3;
        };
    L3:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r0 = this.l;
        if (r0 == null) goto L7;
        r0.a(this.h, this.t, r7, r8, true);
    L7:
        k();
        return;
    L6:
        r();
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.t = r2;
    }
}
