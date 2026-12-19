package com.yy.hiyo.wallet.ad.test;

import android.widget.LinearLayout;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$showAdDetails$2", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
final class AdTestWindow$showAdDetails$2 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdTestWindow this$0;

    AdTestWindow$showAdDetails$2(AdTestWindow r1, kotlin.coroutines.c<? super AdTestWindow$showAdDetails$2> r2) {
        this.this$0 = r1;
        super(1, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r3) {
        return new AdTestWindow$showAdDetails$2(this.this$0, r3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdTestWindow$showAdDetails$2) create(r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L7;
        n.b(r2);
        LinearLayout r3 = AdTestWindow.Ec(this.this$0).f;
        Intrinsics.checkNotNullExpressionValue(r3, "bind.adDetailContainer");
        k.E(r3);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
