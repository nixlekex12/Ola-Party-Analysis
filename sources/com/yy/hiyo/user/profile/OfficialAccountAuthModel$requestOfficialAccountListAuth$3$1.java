package com.yy.hiyo.user.profile;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class OfficialAccountAuthModel$requestOfficialAccountListAuth$3$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ com.yy.appbase.service.callback.e $callback;
    final /* synthetic */ List<Long> $uids;
    final /* synthetic */ OfficialAccountAuthModel this$0;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.e a;
        final /* synthetic */ Map b;

        public a(com.yy.appbase.service.callback.e r1, Map r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a(this.b);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.e a;

        public b(com.yy.appbase.service.callback.e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onFailed();
        }
    }

    OfficialAccountAuthModel$requestOfficialAccountListAuth$3$1(com.yy.appbase.service.callback.e r1, OfficialAccountAuthModel r2, List<Long> r3) {
        this.$callback = r1;
        this.this$0 = r2;
        this.$uids = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r9) {
        com.yy.appbase.service.callback.e r0 = this.$callback;
        if (r0 == null) goto L26;
        OfficialAccountAuthModel r1 = this.this$0;
        List<Long> r2 = this.$uids;
        if (r9 == false) goto L23;
        Object r10 = OfficialAccountAuthModel.c(r1);
        monitor-enter(r10);
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));     // Catch: Throwable -> L19
        Iterator<T> r4 = r2.iterator();     // Catch: Throwable -> L19
    L10:
        if (r4.hasNext() == false) goto L12;
        long r5 = ((Number) r4.next()).longValue();     // Catch: Throwable -> L19
        r3.add(kotlin.o.a(Long.valueOf(r5), Boolean.valueOf(OfficialAccountAuthModel.b(r1).contains(Long.valueOf(r5)))));     // Catch: Throwable -> L19
        goto L10
    L12:
        Map<Long, Boolean> r6 = kotlin.collections.j0.t(r3);     // Catch: Throwable -> L19
        monitor-exit(r10);
        if (com.yy.base.taskexecutor.u.O() == false) goto L17;
        r0.a(r6);
        return;
    L17:
        Runnable r11 = new a(r0, r6);
    L18:
        com.yy.base.taskexecutor.u.W(r11);
        return;
    L19:
        th = move-exception;
        throw th;
    L23:
        if (com.yy.base.taskexecutor.u.O() == false) goto L25;
        r0.onFailed();
        return;
    L25:
        r11 = new b(r0);
        goto L18
    }
}
