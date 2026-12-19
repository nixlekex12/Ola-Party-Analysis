package com.yy.appbase.unifyconfig;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class BssConfigStatistic implements t {

    @NotNull
    public static final BssConfigStatistic a = null;

    @NotNull
    private static final j b = null;

    @Nullable
    private static JSONObject c;

    @NotNull
    private static final j d = null;

    static {
        BssConfigStatistic r0 = new BssConfigStatistic();
        a = r0;
        b = k.b(BssConfigStatistic$mInitLatch$2.INSTANCE);
        d = k.b(BssConfigStatistic$mMatchSample$2.INSTANCE);
        if (r0.g() == false) goto L6;
        z.i().p(com.yy.framework.core.e.e, r0);
        u.q(new a());
        return;
    }

    private BssConfigStatistic() {
    }

    public static /* synthetic */ void a() {
        d();
    }

    public static /* synthetic */ void b(BssConfigStatistic r0, String r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(BssConfigStatistic r0) {
        m(r0);
    }

    private static final void d() {
        BssConfigStatistic r0 = a;     // Catch: Throwable -> L22 Exception -> L24
        monitor-enter(r0);     // Catch: Throwable -> L22 Exception -> L24
        String r1 = r0.e();     // Catch: Throwable -> L19
        JSONObject r3 = null;
        if (w1.l0(r1) == false) goto L7;
        JSONObject r2 = com.yy.base.utils.json.a.f(p1.a(w1.q0(r1)));     // Catch: Throwable -> L19
    L8:
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L19
        if (r2 != null) goto L11;
    L13:
        r3 = r2;
    L14:
        if (r3 != null) goto L16;
        r3 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L19
        r3.put("save_time", r4);     // Catch: Throwable -> L19
    L16:
        r0.h(r3);     // Catch: Throwable -> L19
        c = r3;     // Catch: Throwable -> L19
        Unit r5 = Unit.a;     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L22 Exception -> L24
    L27:
        r0.f().countDown();
        return;
    L11:
        if (s1.r(r4, r2.optLong("save_time")) == true) goto L13;
        r0.i(r2);     // Catch: Throwable -> L19
        goto L14
    L7:
        r2 = null;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22 Exception -> L24
    L24:
        e = move-exception;
        m.c("BssConfigStatistic", "init error", e, new Object[0]);     // Catch: Throwable -> L22
        r0 = a;
    L22:
        th = move-exception;
        a.f().countDown();
        throw th;
    }

    private final String e() {
        return com.yy.base.utils.filestorage.b.l().h() + "/config/stat/use_record";
    }

    private final CountDownLatch f() {
        return (CountDownLatch) b.getValue();
    }

    private final boolean g() {
        return ((Boolean) d.getValue()).booleanValue();
    }

    private final void h(JSONObject r5) {
        Collection<BssCode> r0 = UnifyConfig.INSTANCE.getRegisterCodeList();
        if (r0 != null) goto L6;
        m.d("BssConfigStatistic", "initBssUnusedJson fail, get registerCodeList null", new Object[0]);
        return;
    L6:
        Iterator<T> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        BssCode r2 = (BssCode) r1.next();
        if (r5.has(r2.code()) == true) goto L8;
        r5.put(r2.code(), false);
        goto L8
    }

    private final void i(JSONObject r3) {
        m.l("BssConfigStatistic", "report last time record bss configs: " + r3, new Object[0]);
    }

    private static final void k(BssConfigStatistic r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$key");
        a.f().await();     // Catch: Exception -> L13
        monitor-enter(r2);     // Catch: Exception -> L13
        JSONObject r0 = c;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.put(r3, true);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r2);     // Catch: Exception -> L13
        return;
    L10:
        th = move-exception;
        throw th;     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.c("BssConfigStatistic", "reportGet error", e, new Object[0]);
    }

    private final void l() {
        u.q(new b(this));
    }

    private static final void m(BssConfigStatistic r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        monitor-enter(r4);     // Catch: Exception -> L15
        JSONObject r1 = c;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        String r2 = r1.toString();     // Catch: Throwable -> L12
        if (r2 == null) goto L8;
    L9:
        Intrinsics.checkNotNullExpressionValue(r2, "mBssRecordJson?.toString() ?: \"\"");     // Catch: Throwable -> L12
        File r3 = w1.z(a.e(), false);     // Catch: Throwable -> L12
        byte[] r5 = r2.getBytes(kotlin.text.b.b);     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).getBytes(charset)");     // Catch: Throwable -> L12
        w1.R0(r3, r5, false);     // Catch: Throwable -> L12
        Unit r6 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Exception -> L15
        return;
    L8:
        r2 = "";
    L12:
        th = move-exception;
        throw th;     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.c("BssConfigStatistic", "saveRecordJson fail", e, new Object[0]);
    }

    public final void j(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (g() == false) goto L6;
        u.q(new c(this, r2));
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        Object r5 = r4.b;
        if ((r5 instanceof Boolean) == true) goto L11;
        return;
    L11:
        if (((Boolean) r5).booleanValue() == true) goto L16;
        l();
        return;
    L16:
        return;
    L14:
        return;
    L5:
        if (r4.a != com.yy.framework.core.e.e) goto L7;
        r0 = true;
        goto L7
    }
}
