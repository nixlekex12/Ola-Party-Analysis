package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$requireNoNulls$1", f = "Deprecated.kt", l = {}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$requireNoNulls$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ReceiveChannel $this_requireNoNulls;
    /* synthetic */ Object L$0;
    int label;

    ChannelsKt__DeprecatedKt$requireNoNulls$1(ReceiveChannel r1, kotlin.coroutines.c r2) {
        this.$this_requireNoNulls = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ChannelsKt__DeprecatedKt$requireNoNulls$1 r0 = new ChannelsKt__DeprecatedKt$requireNoNulls$1(this.$this_requireNoNulls, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke(r1, (kotlin.coroutines.c) r2);
    }

    @Nullable
    public final Object invoke(@Nullable Object r1, @Nullable kotlin.coroutines.c r2) {
        return ((ChannelsKt__DeprecatedKt$requireNoNulls$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r3) {
        kotlin.coroutines.intrinsics.a.d();
        if (this.label != 0) goto L10;
        kotlin.n.b(r3);
        Object r4 = this.L$0;
        if (r4 == null) goto L8;
        return r4;
    L8:
        throw new IllegalArgumentException("null element found in " + this.$this_requireNoNulls + '.');
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
