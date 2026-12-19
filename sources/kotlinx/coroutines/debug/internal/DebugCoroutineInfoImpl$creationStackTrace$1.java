package kotlinx.coroutines.debug.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.n;
import kotlin.sequences.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$creationStackTrace$1", f = "DebugCoroutineInfoImpl.kt", l = {158}, m = "invokeSuspend")
final class DebugCoroutineInfoImpl$creationStackTrace$1 extends RestrictedSuspendLambda implements Function2<j<? super StackTraceElement>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ f $bottom;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DebugCoroutineInfoImpl this$0;

    DebugCoroutineInfoImpl$creationStackTrace$1(DebugCoroutineInfoImpl r1, f r2, kotlin.coroutines.c<? super DebugCoroutineInfoImpl$creationStackTrace$1> r3) {
        this.this$0 = r1;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        DebugCoroutineInfoImpl$creationStackTrace$1 r0 = new DebugCoroutineInfoImpl$creationStackTrace$1(this.this$0, null, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(j<? super StackTraceElement> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull j<? super StackTraceElement> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((DebugCoroutineInfoImpl$creationStackTrace$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r3) {
        kotlin.coroutines.intrinsics.a.d();
        int r0 = this.label;
        if (r0 != 0) goto L5;
        n.b(r3);
        j r4 = (j) this.L$0;
        throw null;
    L5:
        if (r0 != 1) goto L9;
        n.b(r3);
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
