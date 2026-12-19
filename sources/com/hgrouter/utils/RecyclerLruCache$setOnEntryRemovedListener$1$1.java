package com.hgrouter.utils;

import kotlin.Unit;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class RecyclerLruCache$setOnEntryRemovedListener$1$1 extends FunctionReferenceImpl implements n<Object, Object, Object, Unit> {
    RecyclerLruCache$setOnEntryRemovedListener$1$1(Object r8) {
        super(3, r8, RecyclerLruCache.a.class, "entryRemoved", "entryRemoved(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Unit invoke(Object r1, Object r2, Object r3) {
        invoke2(r1, r2, r3);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Object r2, Object r3, Object r4) {
        ((RecyclerLruCache.a) this.receiver).a(r2, r3, r4);
    }
}
