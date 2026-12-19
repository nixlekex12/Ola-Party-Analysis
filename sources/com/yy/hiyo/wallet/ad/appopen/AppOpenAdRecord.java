package com.yy.hiyo.wallet.ad.appopen;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.base.utils.w1;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AppOpenAdRecord {

    @NotNull
    private final Object a;
    private AllRecord b;

    @NotNull
    private final j c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ AppOpenAdRecord a;
        final /* synthetic */ int b;

        public a(AppOpenAdRecord r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AllRecord r0 = AppOpenAdRecord.a(this.a);
            AllRecord r1 = null;
            if (r0 != null) goto L5;
            Intrinsics.x("allRecord");
            r0 = null;
        L5:
            Record r4 = r0.getRecord(this.b);
            Record r2 = Record.copy$default(r4, r4.getCount() + 1, 0, System.currentTimeMillis(), 2, null);
            AllRecord r3 = AppOpenAdRecord.a(this.a);
            if (r3 != null) goto L8;
            Intrinsics.x("allRecord");
            r3 = null;
        L8:
            r3.updateRecord(r2);
            AllRecord r5 = AppOpenAdRecord.a(this.a);
            if (r5 != null) goto L11;
            Intrinsics.x("allRecord");
            r5 = null;
        L11:
            AllRecord r6 = AppOpenAdRecord.a(this.a);
            if (r6 != null) goto L14;
            Intrinsics.x("allRecord");
            r6 = null;
        L14:
            r5.setTotalCount(r6.getTotalCount() + 1);
            AllRecord r7 = AppOpenAdRecord.a(this.a);
            if (r7 != null) goto L17;
            Intrinsics.x("allRecord");
            r7 = null;
        L17:
            r7.setShowAt(System.currentTimeMillis());
            StringBuilder r8 = new StringBuilder();
            r8.append("saveAsync, adId = ");
            r8.append(this.b);
            r8.append(", update = ");
            r8.append(r2);
            r8.append(", allRecord = ");
            AllRecord r9 = AppOpenAdRecord.a(this.a);
            if (r9 != null) goto L20;
            Intrinsics.x("allRecord");
            r9 = null;
        L20:
            r8.append(r9);
            m.l("FTAdv.AppOpenAdRecord", r8.toString(), new Object[0]);
            AllRecord r10 = AppOpenAdRecord.a(this.a);     // Catch: Exception -> L27
            if (r10 != null) goto L24;
            Intrinsics.x("allRecord");     // Catch: Exception -> L27
        L25:
            w1.D0(com.yy.base.utils.json.a.o(r1), AppOpenAdRecord.b(this.a));     // Catch: Exception -> L27
            return;
        L24:
            r1 = r10;
        L27:
            e = move-exception;
            m.d("FTAdv.AppOpenAdRecord", "save error, " + e.getMessage(), new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ AppOpenAdRecord a;

        public b(AppOpenAdRecord r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppOpenAdRecord.c(this.a);
        }
    }

    public AppOpenAdRecord() {
        this.a = new Object();
        this.c = k.b(AppOpenAdRecord$filePath$2.INSTANCE);
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 0, r0.a());
    }

    public static final /* synthetic */ AllRecord a(AppOpenAdRecord r0) {
        return r0.b;
    }

    public static final /* synthetic */ String b(AppOpenAdRecord r0) {
        return r0.e();
    }

    public static final /* synthetic */ void c(AppOpenAdRecord r0) {
        r0.f();
    }

    private final String e() {
        return (String) this.c.getValue();
    }

    private final void f() {
        if (this.b != null) goto L19;
        Object r0 = this.a;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L7:
        if (this.b != null) goto L13;
        AllRecord r1 = g();     // Catch: Throwable -> L16
        if (s1.r(r1.getShowAt(), System.currentTimeMillis()) == true) goto L12;
        r1 = new AllRecord();     // Catch: Throwable -> L16
    L12:
        this.b = r1;     // Catch: Throwable -> L16
    L13:
        Unit r2 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(r0);
        return;
    }

    private final AllRecord g() {
        String r0 = w1.s0(e());
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L24;
        AllRecord r1 = (AllRecord) com.yy.base.utils.json.a.b(r0, AllRecord.class);     // Catch: Exception -> L21
        if (r1 != null) goto L17;
        return new AllRecord();
    L17:
        if (s1.r(r1.getShowAt(), System.currentTimeMillis()) == false) goto L19;
        m.l("FTAdv.AppOpenAdRecord", "readInternal, record = " + r1 + ", same day", new Object[0]);     // Catch: Exception -> L21
        return r1;
    L19:
        m.l("FTAdv.AppOpenAdRecord", "readInternal, record = " + r1 + ", not same day", new Object[0]);     // Catch: Exception -> L21
        return new AllRecord();
    L22:
        return new AllRecord();
    L24:
        return new AllRecord();
    L5:
        if (h.C(r0) == true) goto L8;
        r2 = false;
        goto L9
    }

    @NotNull
    public final AllRecord d() {
        f();
        AllRecord r0 = this.b;
        if (r0 != null) goto L6;
        Intrinsics.x("allRecord");
        return null;
    L6:
        return r0;
    }

    public final void h(int r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(this, r5), 0, r0.a());
    }
}
