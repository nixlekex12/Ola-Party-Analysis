package com.yy.hiyo.wallet.ad.test;

import android.widget.FrameLayout;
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
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$loadAndShowAd$3", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
final class AdTestWindow$loadAndShowAd$3 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ int $adId;
    int label;
    final /* synthetic */ AdTestWindow this$0;

    AdTestWindow$loadAndShowAd$3(AdTestWindow r1, int r2, kotlin.coroutines.c<? super AdTestWindow$loadAndShowAd$3> r3) {
        this.this$0 = r1;
        this.$adId = r2;
        super(1, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r4) {
        return new AdTestWindow$loadAndShowAd$3(this.this$0, this.$adId, r4);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdTestWindow$loadAndShowAd$3) create(r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r2) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L7;
        n.b(r2);
        AdTestWindow.Ec(this.this$0).d.removeAllViews();
        FrameLayout r3 = AdTestWindow.Ec(this.this$0).l;
        Intrinsics.checkNotNullExpressionValue(r3, "bind.containerOverlay");
        k.E(r3);
        f.c(this.this$0, this.$adId);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
