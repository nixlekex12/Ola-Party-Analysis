package com.yy.hiyo.wallet.ad.test;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.wallet.base.i;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$fixAdOpenTypeError$1", f = "AdTestWindow.kt", l = {242}, m = "invokeSuspend")
@SourceDebugExtension
final class AdTestWindow$fixAdOpenTypeError$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    int label;

    AdTestWindow$fixAdOpenTypeError$1(kotlin.coroutines.c<? super AdTestWindow$fixAdOpenTypeError$1> r2) {
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r1, @NotNull kotlin.coroutines.c<?> r2) {
        return new AdTestWindow$fixAdOpenTypeError$1(r2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdTestWindow$fixAdOpenTypeError$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r6);
    L11:
        ((i) ServiceManagerProxy.getService(i.class)).M().setWaitToShow(false);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r6);
        this.label = 1;
        if (DelayKt.b(5000, this) != r0) goto L11;
        return r0;
    }
}
