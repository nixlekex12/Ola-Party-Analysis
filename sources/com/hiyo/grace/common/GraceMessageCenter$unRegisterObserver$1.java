package com.hiyo.grace.common;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
final class GraceMessageCenter$unRegisterObserver$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ h $observer;
    final /* synthetic */ int $what;

    GraceMessageCenter$unRegisterObserver$1(int r1, h r2) {
        this.$what = r1;
        this.$observer = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CopyOnWriteArrayList r0 = (CopyOnWriteArrayList) GraceMessageCenter.c().get(Integer.valueOf(this.$what));
        if (r0 == null) goto L6;
        r0.remove(this.$observer);
        return;
    }
}
