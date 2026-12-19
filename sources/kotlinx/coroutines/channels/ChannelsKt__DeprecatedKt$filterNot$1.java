package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNot$1", f = "Deprecated.kt", l = {222}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterNot$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $predicate;
    /* synthetic */ Object L$0;
    int label;

    ChannelsKt__DeprecatedKt$filterNot$1(Function2 r1, kotlin.coroutines.c r2) {
        this.$predicate = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ChannelsKt__DeprecatedKt$filterNot$1 r0 = new ChannelsKt__DeprecatedKt$filterNot$1(this.$predicate, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke(r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(Object r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$filterNot$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r4) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r4);
    L12:
        return kotlin.coroutines.jvm.internal.a.a(!((Boolean) r4).booleanValue());
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r4);
        Object r5 = this.L$0;
        Function2 r2 = this.$predicate;
        this.label = 1;
        r4 = r2.invoke(r5, this);
        if (r4 != r0) goto L12;
        return r0;
    }
}
