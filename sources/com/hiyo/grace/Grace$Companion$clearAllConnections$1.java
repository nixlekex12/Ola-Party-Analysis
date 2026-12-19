package com.hiyo.grace;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class Grace$Companion$clearAllConnections$1 extends Lambda implements Function0<Unit> {
    public static final Grace$Companion$clearAllConnections$1 INSTANCE = null;

    static {
        INSTANCE = new Grace$Companion$clearAllConnections$1();
    }

    Grace$Companion$clearAllConnections$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Iterator r0 = Grace.c().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Grace r1 = (Grace) ((com.hago.kmmbase.p) r0.next()).a();
        if (r1 == null) goto L4;
        r1.i(null);
        goto L4
    }
}
