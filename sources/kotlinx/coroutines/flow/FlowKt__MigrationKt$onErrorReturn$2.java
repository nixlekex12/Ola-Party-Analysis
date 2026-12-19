package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__MigrationKt$onErrorReturn$2", f = "Migration.kt", l = {306}, m = "invokeSuspend")
final class FlowKt__MigrationKt$onErrorReturn$2 extends SuspendLambda implements kotlin.jvm.functions.n<e<Object>, Throwable, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Object $fallback;
    final /* synthetic */ Function1<Throwable, Boolean> $predicate;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__MigrationKt$onErrorReturn$2(Function1<? super Throwable, Boolean> r1, Object r2, kotlin.coroutines.c<? super FlowKt__MigrationKt$onErrorReturn$2> r3) {
        this.$predicate = r1;
        this.$fallback = r2;
        super(3, r3);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, Throwable r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<Object> r4, @NotNull Throwable r5, @Nullable kotlin.coroutines.c<? super Unit> r6) {
        FlowKt__MigrationKt$onErrorReturn$2 r0 = new FlowKt__MigrationKt$onErrorReturn$2(this.$predicate, this.$fallback, r6);
        r0.L$0 = r4;
        r0.L$1 = r5;
        return r0.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r5) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r5);
    L14:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r5);
        e r6 = (e) this.L$0;
        Throwable r2 = (Throwable) this.L$1;
        if (this.$predicate.invoke(r2).booleanValue() == false) goto L15;
        Object r3 = this.$fallback;
        this.L$0 = null;
        this.label = 1;
        if (r6.emit(r3, this) != r0) goto L14;
        return r0;
    L15:
        throw r2;
    }
}
