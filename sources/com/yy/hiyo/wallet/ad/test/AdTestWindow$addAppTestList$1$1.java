package com.yy.hiyo.wallet.ad.test;

import com.yy.socialplatformbase.data.AdvertiseType;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$addAppTestList$1$1", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
final class AdTestWindow$addAppTestList$1$1 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Pair<AdvertiseType, Integer> $ad;
    int label;
    final /* synthetic */ AdTestWindow this$0;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$addAppTestList$1$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$addAppTestList$1$1$1", f = "AdTestWindow.kt", l = {157}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ Pair<AdvertiseType, Integer> $ad;
        int label;
        final /* synthetic */ AdTestWindow this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(AdTestWindow r1, Pair<? extends AdvertiseType, Integer> r2, kotlin.coroutines.c<? super AnonymousClass1> r3) {
            this.this$0 = r1;
            this.$ad = r2;
            super(2, r3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
            return new AnonymousClass1(this.this$0, this.$ad, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass1) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r5) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            n.b(r5);
        L12:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            n.b(r5);
            AdTestWindow r6 = this.this$0;
            int r2 = this.$ad.getSecond().intValue();
            AdvertiseType r3 = this.$ad.getFirst();
            this.label = 1;
            if (AdTestWindow.Jc(r6, r2, r3, this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    AdTestWindow$addAppTestList$1$1(AdTestWindow r1, Pair<? extends AdvertiseType, Integer> r2, kotlin.coroutines.c<? super AdTestWindow$addAppTestList$1$1> r3) {
        this.this$0 = r1;
        this.$ad = r2;
        super(1, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r4) {
        return new AdTestWindow$addAppTestList$1$1(this.this$0, this.$ad, r4);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
        return invoke2(r1);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdTestWindow$addAppTestList$1$1) create(r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L7;
        n.b(r7);
        kotlinx.coroutines.g.d(AdTestWindow.Fc(this.this$0), null, null, new AnonymousClass1(this.this$0, this.$ad, null), 3, null);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
