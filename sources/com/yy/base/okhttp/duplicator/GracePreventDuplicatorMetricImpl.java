package com.yy.base.okhttp.duplicator;

import com.hiyo.grace.Request;
import com.hiyo.grace.exception.CancelException;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GracePreventDuplicatorMetricImpl implements com.hiyo.grace.singlerequest.metric.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public GracePreventDuplicatorMetricImpl() {
        this.a = k.b(GracePreventDuplicatorMetricImpl$needStat$2.INSTANCE);
    }

    private final String g(String r7) {
        int r0 = h.h0(r7, "?", 0, false, 6, null);
        if (r0 <= 0) goto L6;
        String r8 = r7.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String…ing(startIndex, endIndex)");
        return r8;
    L6:
        return r7;
    }

    private final boolean h() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    private final com.yy.base.metric.a i() {
        com.yy.base.metric.a r0 = com.yy.base.metric.a.p.e();
        r0.w("hagoperf");
        r0.B("single_request");
        return r0;
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void a(@NotNull Request<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "request");
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void b(@Nullable Throwable r3) {
        if (h() == true) goto L5;
        return;
    L5:
        com.yy.base.metric.a r0 = i();
        r0.A(1);
        if (r3 == null) goto L9;
        String r1 = r3.getMessage();
        if (r1 == null) goto L9;
    L10:
        r0.F(r1);
        StatReporter.i(r0);
        StringBuilder r2 = new StringBuilder();
        r2.append("copy error error message:");
        if (r3 == null) goto L13;
        String r4 = r3.getMessage();
    L14:
        r2.append(r4);
        m.b("GraceDuplicatorMetric", r2.toString(), new Object[0]);
        return;
    L13:
        r4 = null;
    L9:
        r1 = "";
        goto L10
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void c(@NotNull Request<?> r7, @Nullable Throwable r8) {
        Intrinsics.checkNotNullParameter(r7, "request");
        if (h() == true) goto L6;
        return;
    L6:
        if ((r8 instanceof CancelException) == true) goto L30;
        boolean r0 = true;
        String r1 = null;
        if (r8 == null) goto L14;
        String r3 = r8.getMessage();
        if (r3 == null) goto L14;
        if (h.U(r3, "Canceled", false, 2, null) != true) goto L14;
    L15:
        if (r0 == true) goto L30;
        com.yy.base.metric.a r2 = i();
        r2.y(0);
        r2.A(0);
        Request.c r4 = r7.D();
        if (r4 == null) goto L20;
        r2.z(Integer.valueOf(r4.group()));
    L20:
        r2.G(g(r7.M().toString()));
        if (r8 == null) goto L24;
        String r5 = r8.getMessage();
        if (r5 == null) goto L24;
    L25:
        r2.F(r5);
        StatReporter.i(r2);
        StringBuilder r6 = new StringBuilder();
        r6.append("error url:");
        r6.append(r7.M());
        r6.append("  error message:");
        if (r8 == null) goto L28;
        r1 = r8.getMessage();
    L28:
        r6.append(r1);
        m.b("GraceDuplicatorMetric", r6.toString(), new Object[0]);
        return;
    L24:
        r5 = "";
    L14:
        r0 = false;
    L30:
        if (g.f == false) goto L34;
        r7.M().toString();
        return;
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void d(@NotNull Request<?> r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        if (h() == true) goto L5;
        return;
    L5:
        com.yy.base.metric.a r0 = i();
        r0.y(1);
        r0.A(0);
        Request.c r1 = r3.D();
        if (r1 == null) goto L8;
        r0.z(Integer.valueOf(r1.group()));
    L8:
        StatReporter.i(r0);
        if (g.f == false) goto L12;
        r3.M().toString();
        return;
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void e(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        if (h() == true) goto L5;
        return;
    L5:
        com.yy.base.metric.a r4 = i();
        r4.A(3);
        r4.G(g(r3));
        StatReporter.i(r4);
    }

    @Override // com.hiyo.grace.singlerequest.metric.a
    public void f(@NotNull Request<?> r1, @Nullable Throwable r2) {
        Intrinsics.checkNotNullParameter(r1, "request");
    }
}
