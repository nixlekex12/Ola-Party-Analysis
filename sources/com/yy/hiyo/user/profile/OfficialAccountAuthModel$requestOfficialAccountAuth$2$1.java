package com.yy.hiyo.user.profile;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class OfficialAccountAuthModel$requestOfficialAccountAuth$2$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ com.yy.appbase.service.callback.d $callback;
    final /* synthetic */ long $uid;
    final /* synthetic */ OfficialAccountAuthModel this$0;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.service.callback.d a;
        final /* synthetic */ boolean b;

        public a(com.yy.appbase.service.callback.d r1, boolean r2) {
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
        final /* synthetic */ com.yy.appbase.service.callback.d a;

        public b(com.yy.appbase.service.callback.d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.onFailed();
        }
    }

    OfficialAccountAuthModel$requestOfficialAccountAuth$2$1(com.yy.appbase.service.callback.d r1, OfficialAccountAuthModel r2, long r3) {
        this.$callback = r1;
        this.this$0 = r2;
        this.$uid = r3;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        com.yy.appbase.service.callback.d r0 = this.$callback;
        if (r0 == null) goto L22;
        OfficialAccountAuthModel r1 = this.this$0;
        long r2 = this.$uid;
        if (r5 == false) goto L19;
        Object r6 = OfficialAccountAuthModel.c(r1);
        monitor-enter(r6);
        boolean r3 = OfficialAccountAuthModel.b(r1).contains(Long.valueOf(r2));     // Catch: Throwable -> L15
        monitor-exit(r6);
        if (com.yy.base.taskexecutor.u.O() == false) goto L13;
        r0.a(r3);
        return;
    L13:
        Runnable r7 = new a(r0, r3);
    L14:
        com.yy.base.taskexecutor.u.W(r7);
        return;
    L15:
        th = move-exception;
        throw th;
    L19:
        if (com.yy.base.taskexecutor.u.O() == false) goto L21;
        r0.onFailed();
        return;
    L21:
        r7 = new b(r0);
        goto L14
    }
}
