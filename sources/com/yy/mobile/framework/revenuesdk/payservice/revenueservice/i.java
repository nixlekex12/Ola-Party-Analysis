package com.yy.mobile.framework.revenuesdk.payservice.revenueservice;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.mobile.framework.revenuesdk.baseapi.data.j;
import com.yy.mobile.framework.revenuesdk.payapi.request.l;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.RequestState;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i implements f, com.yy.mobile.framework.revenuesdk.baseapi.data.b {

    @NotNull
    public static final a g = null;
    private static boolean h;
    private final int a;

    @Nullable
    private final com.yy.mobile.framework.revenuesdk.baseapi.data.c b;

    @Nullable
    private final g c;

    @NotNull
    private com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.c d;

    @NotNull
    private com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.b e;

    @NotNull
    private volatile Map<String, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a> f;

    @Metadata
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

    public i(int r1, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.data.c r2, @Nullable g r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.c();
        this.e = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.b();
        this.f = new ConcurrentHashMap();
    }

    public static /* synthetic */ void e(i r0, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r1) {
        h(r0, r1);
    }

    private static final void h(i r4, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$req");
        if (h == false) goto L6;
        r4.f.put(r5.e(), r5);
    L6:
        if (r5.run() == false) goto L9;
        d0 r0 = d0.a;
        String r1 = String.format("sendRequest Seq = %s", Arrays.copyOf(new Object[]{r5.e()}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RevenueService", r1);
        r4.f.put(r5.e(), r5);
        return;
    L9:
        if (h == false) goto L13;
        r4.f.remove(r5.e());
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f
    public void a(int r11, @Nullable String r12, int r13, @Nullable String r14, boolean r15) {
        d0 r0 = d0.a;
        String r1 = String.format("cancel command = " + r11, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RevenueService", r1);
        if (r15 == false) goto L5;
        RequestState r16 = RequestState.NetError;
    L6:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.c r2 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.c(r11, r12, r13, r14, r16);
        String r17 = String.format("cancel seq = %s", Arrays.copyOf(new Object[]{r12}, 1));
        Intrinsics.checkNotNullExpressionValue(r17, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("RevenueService", r17, new Object[0]);
        Map<String, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a> r18 = this.f;
        if (r18 == null) goto L13;
        r2.f((com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a) e0.d(r18).remove(r12));
        g r19 = this.c;
        if (r19 == null) goto L14;
        r19.a(r11, r2);
        return;
    L14:
        return;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    L5:
        r16 = RequestState.Cancel;
        goto L6
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void b(int r7, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r8) {
        d0 r0 = d0.a;
        boolean r1 = false;
        String r9 = String.format("onResponseData appId = " + r7, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r9, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RevenueService", r9);
        if (r8 == null) goto L21;
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.b r10 = this.e;
        int r3 = r8.d;
        String r11 = r8.g;
        Intrinsics.checkNotNullExpressionValue(r11, "responseData.jsonMsg");
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response.c r12 = r10.a(r3, r11);
        if (r12 == null) goto L22;
        int r13 = r12.c();
        String r4 = String.format("onResponseData it.getSeq() = %s", Arrays.copyOf(new Object[]{r12.d()}, 1));
        Intrinsics.checkNotNullExpressionValue(r4, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RevenueService", r4);
        String r2 = r12.d();
        if (r2 != null) goto L9;
    L10:
        r1 = true;
    L11:
        if (r1 == true) goto L17;
        r12.f(this.f.get(r12.d()));
        Map<String, com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a> r5 = this.f;
        String r6 = r12.d();
        if (r5 == null) goto L16;
        e0.d(r5).remove(r6);
        goto L17
    L16:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    L17:
        g r14 = this.c;
        if (r14 == null) goto L23;
        r14.a(r13, r12);
        return;
    L23:
        return;
    L9:
        if (r2.length() != 0) goto L11;
    L22:
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.payservice.revenueservice.f
    public void c(@Nullable String r9, @Nullable String r10, @NotNull byte[] r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        d0 r0 = d0.a;
        String r1 = String.format("sendData seq = " + r9, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r1, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("RevenueService", r1);
        HashMap r6 = new HashMap();
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        r6.put("traceid", r10);
        r6.put("pageid", com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.d());
        com.yy.mobile.framework.revenuesdk.baseapi.data.c r2 = this.b;
        if (r2 == null) goto L9;
        r2.e(this.a, r9, null, r6, r11);
        return;
    }

    @Override // com.yy.mobile.framework.revenuesdk.baseapi.data.b
    public void d(int r7, @Nullable String r8, int r9, @NotNull j r10) {
        Intrinsics.checkNotNullParameter(r10, "error");
        d0 r11 = d0.a;
        String r12 = String.format("onRequestError appId = %d, seq = %s, error = %s", Arrays.copyOf(new Object[]{Integer.valueOf(r7), r8, r10.toString()}, 3));
        Intrinsics.checkNotNullExpressionValue(r12, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("RevenueService", r12, new Object[0]);
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r13 = this.f.get(r8);
        if (r13 != null) goto L5;
        return;
    L5:
        if ((r13 instanceof com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.f) == false) goto L7;
        ((com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.f) r13).t(r10.a(), r10.b());
        return;
    L7:
        a(r13.b(), r8, r10.a(), r10.b(), true);
    }

    @NotNull
    public <T extends l> com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a f(int r12, @NotNull T r13) {
        Intrinsics.checkNotNullParameter(r13, "params");
        if (r13.j() <= 0) goto L7;
        return com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.f.u.a(r12, this.a, r13, this.d, this, r13.j(), r13.h(), r13.m(), r13.k());
    L7:
        return com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.e.i.a(r12, this.a, r13, this.d, this);
    }

    public void g(@NotNull final com.yy.mobile.framework.revenuesdk.payservice.revenueservice.request.a r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().d().execute(new h(this, r3));
    }
}
