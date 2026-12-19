package com.yy.hiyo.module.networkdiagnose;

import androidx.annotation.WorkerThread;
import com.hiyo.netquality.diagno.model.CheckNetworkType;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final com.hiyo.netquality.detect.c a;

    /* JADX INFO: renamed from: com.yy.hiyo.module.networkdiagnose.a$a, reason: collision with other inner class name */
    public static final class C2122a {
        private final boolean a;

        @Nullable
        private final com.yy.hiyo.module.networkdiagnose.Act.b b;

        public C2122a(boolean r1, @Nullable com.yy.hiyo.module.networkdiagnose.Act.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Nullable
        public final com.yy.hiyo.module.networkdiagnose.Act.b a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C2122a) == true) goto L8;
            return false;
        L8:
            C2122a r6 = (C2122a) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L5;
            r1 = 1;
        L5:
            int r2 = r1 * 31;
            com.yy.hiyo.module.networkdiagnose.Act.b r3 = this.b;
            if (r3 != null) goto L8;
            int r4 = 0;
        L10:
            return r2 + r4;
        L8:
            r4 = r3.hashCode();
            goto L10
        }

        @NotNull
        public String toString() {
            return "DiagnoseResult(isSuccess=" + this.a + ", act=" + this.b + ')';
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;

        public b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
            com.yy.base.metric.a r1 = com.yy.base.metric.a.p.e();     // Catch: Throwable -> L4
            r1.w("hagoperf");     // Catch: Throwable -> L4
            r1.B("network_diagnose");     // Catch: Throwable -> L4
            r1.E(this.a);     // Catch: Throwable -> L4
            StatReporter.i(r1);     // Catch: Throwable -> L4
            Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            Result.a r2 = Result.Companion;
            Result.m826constructorimpl(n.a(th));
        }
    }

    public a() {
        this.a = new com.hiyo.netquality.detect.c();
    }

    private final void b(boolean r3, Map<String, ? extends BaseTestResult> r4) {
        String r5 = tv.athena.util.e.b(r4);
        m.l("network_diagnose", r5, new Object[0]);
        if (r3 == false) goto L5;
        return;
    L5:
        if (u.O() == false) goto L12;
        u.S(new b(r5));
        return;
    L12:
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L9
        com.yy.base.metric.a r7 = com.yy.base.metric.a.p.e();     // Catch: Throwable -> L9
        r7.w("hagoperf");     // Catch: Throwable -> L9
        r7.B("network_diagnose");     // Catch: Throwable -> L9
        r7.E(r5);     // Catch: Throwable -> L9
        StatReporter.i(r7);     // Catch: Throwable -> L9
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        Result.a r8 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    @NotNull
    public final C2122a a(@NotNull Map<String, ? extends BaseTestResult> r6) {
        Intrinsics.checkNotNullParameter(r6, "result");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r6.entrySet().iterator();
        boolean r2 = true;
    L4:
        if (r1.hasNext() == false) goto L20;
        Map.Entry r3 = (Map.Entry) r1.next();
        if (((BaseTestResult) r3.getValue()).getResult() == true) goto L4;
        r2 = false;
        String r4 = (String) r3.getKey();
        if (Intrinsics.c(r4, CheckNetworkType.NS_LOOKUP.name) == true) goto L9;
        if (Intrinsics.c(r4, CheckNetworkType.PING.name) == true) goto L13;
        if (Intrinsics.c(r4, CheckNetworkType.WIFI_AUTH.name) == true) goto L16;
        if (Intrinsics.c(r4, CheckNetworkType.WIFI_MOBILE_SWITCH.name) == false) goto L4;
        com.yy.hiyo.module.networkdiagnose.Act.b r5 = new com.yy.hiyo.module.networkdiagnose.Act.c();
    L10:
        r0.add(r5);
        goto L4
    L16:
        r5 = new com.yy.hiyo.module.networkdiagnose.Act.e();
        goto L10
    L13:
        r5 = new com.yy.hiyo.module.networkdiagnose.Act.d();
        goto L10
    L9:
        r5 = new com.yy.hiyo.module.networkdiagnose.Act.a();
        goto L10
    L20:
        b(r2, r6);
        return new C2122a(r2, (com.yy.hiyo.module.networkdiagnose.Act.b) r.j0(r0));
    }

    @WorkerThread
    @NotNull
    public final Map<String, BaseTestResult> c(@NotNull com.hiyo.netquality.detect.c.a r7) {
        Intrinsics.checkNotNullParameter(r7, "listener");
        this.a.setProcessListener(r7);
        String r8 = UriProvider.n();
        Map<String, BaseTestResult> r9 = this.a.startDiagnose(r.g(new CheckNetworkType[]{CheckNetworkType.LOCAL_PROXY, CheckNetworkType.WIFI_AUTH, CheckNetworkType.NS_LOOKUP, CheckNetworkType.PING, CheckNetworkType.WIFI_MOBILE_SWITCH}), r.g(new String[]{r8}), g.b).get(r8);
        if (r9 == null) goto L5;
        return r9;
    L5:
        return new HashMap();
    }
}
