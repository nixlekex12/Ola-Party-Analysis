package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request;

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
public final class e implements com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a {

    @NotNull
    public static final a i = null;
    private final int a;
    private final int b;

    @NotNull
    private final l c;

    @Nullable
    private final c d;

    @Nullable
    private final com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f e;
    private boolean f;

    @Nullable
    private Object g;

    @NotNull
    private String h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final e a(int r8, int r9, @NotNull l r10, @NotNull c r11, @NotNull com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r12) {
            Intrinsics.checkNotNullParameter(r10, "params");
            Intrinsics.checkNotNullParameter(r11, "encoder");
            Intrinsics.checkNotNullParameter(r12, "iDataSender");
            r10.C(com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a());
            e r0 = new e(r8, r9, r10, r11, r12);
            String r13 = r10.l();
            Intrinsics.e(r13);
            r0.f(r13);
            d0 r14 = d0.a;
            String r15 = String.format("obtain seq = %s", Arrays.copyOf(new Object[]{r0.d()}, 1));
            Intrinsics.checkNotNullExpressionValue(r15, "java.lang.String.format(format, *args)");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RetryRequestJob", r15);
            return r0;
        }
    }

    static {
        i = new a(null);
    }

    public e(int r2, int r3, @NotNull l r4, @Nullable c r5, @Nullable com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r6) {
        Intrinsics.checkNotNullParameter(r4, "params");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.h = "";
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public void a(@Nullable Object r1) {
        this.g = r1;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public int b() {
        return this.a;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    @Nullable
    public Object c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.h;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    @NotNull
    public String e() {
        return this.h;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a
    public boolean run() {
        if (this.e == null) goto L18;
        c r0 = this.d;
        if (r0 == null) goto L18;
        if (this.f == false) goto L10;
        return true;
    L10:
        com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a r1 = r0.a(this.a, this.b, this.c);
        if (r1 != null) goto L13;
        boolean r2 = true;
    L14:
        if (r2 != true) goto L16;
        return false;
    L16:
        this.f = true;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f r3 = this.e;
        String r4 = this.h;
        String r5 = this.c.p();
        Intrinsics.e(r1);
        byte[] r6 = r1.b();
        Intrinsics.checkNotNullExpressionValue(r6, "req!!.marshall()");
        r3.c(r4, r5, r6);
        return true;
    L13:
        r2 = false;
    L18:
        return false;
    }
}
