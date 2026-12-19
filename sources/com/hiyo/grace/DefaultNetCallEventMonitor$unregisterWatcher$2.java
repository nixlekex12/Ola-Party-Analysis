package com.hiyo.grace;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class DefaultNetCallEventMonitor$unregisterWatcher$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ a0 $context;
    final /* synthetic */ n0.b $watcher;
    final /* synthetic */ DefaultNetCallEventMonitor this$0;

    DefaultNetCallEventMonitor$unregisterWatcher$2(DefaultNetCallEventMonitor r1, n0.b r2, a0 r3) {
        this.this$0 = r1;
        this.$watcher = r2;
        this.$context = r3;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        List r0 = DefaultNetCallEventMonitor.o(this.this$0);
        n0.b r1 = this.$watcher;
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (Intrinsics.c(((com.hago.kmmbase.p) r3).a(), r1) == false) goto L4;
    L9:
        com.hago.kmmbase.p r4 = (com.hago.kmmbase.p) r3;
        if (r4 == null) goto L20;
        DefaultNetCallEventMonitor r5 = this.this$0;
        a0 r6 = this.$context;
        n0.b r7 = this.$watcher;
        DefaultNetCallEventMonitor.o(r5).remove(r4);
        if (r6.isDebuggable() == false) goto L21;
        com.hago.kmmbase.g r8 = r6.logger();
        if (r8 == null) goto L22;
        r8.d("DefaultNetCallMonitor", "unregister watcher: " + r7);
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    L8:
        r3 = null;
        goto L9
    }
}
