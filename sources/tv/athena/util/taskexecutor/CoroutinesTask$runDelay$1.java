package tv.athena.util.taskexecutor;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
@DebugMetadata(c = "tv.athena.util.taskexecutor.CoroutinesTask$runDelay$1", f = "CoroutinesTask.kt", l = {74}, m = "invokeSuspend")
final class CoroutinesTask$runDelay$1 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
    final /* synthetic */ long $time;
    Object L$0;
    int label;
    private g0 p$;
    final /* synthetic */ CoroutinesTask this$0;

    /* JADX INFO: renamed from: tv.athena.util.taskexecutor.CoroutinesTask$runDelay$1$3, reason: invalid class name */
    @Metadata
    @DebugMetadata(c = "tv.athena.util.taskexecutor.CoroutinesTask$runDelay$1$3", f = "CoroutinesTask.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass3 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
        final /* synthetic */ Exception $e;
        int label;
        private g0 p$;

        AnonymousClass3(Exception r1, c r2) {
            this.$e = r1;
            super(2, r2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final c<Unit> create(@Nullable Object r3, @NotNull c<?> r4) {
            Intrinsics.g(r4, "completion");
            AnonymousClass3 r0 = new AnonymousClass3(this.$e, r4);
            r0.p$ = (g0) r3;
            return r0;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(g0 r1, c<? super Unit> r2) {
            return ((AnonymousClass3) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r2) {
            kotlin.coroutines.intrinsics.a.d();
            if (this.label != 0) goto L5;
            n.b(r2);
            throw this.$e;
        L5:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    CoroutinesTask$runDelay$1(CoroutinesTask r1, long r2, c r4) {
        this.this$0 = r1;
        this.$time = r2;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final c<Unit> create(@Nullable Object r5, @NotNull c<?> r6) {
        Intrinsics.g(r6, "completion");
        CoroutinesTask$runDelay$1 r0 = new CoroutinesTask$runDelay$1(this.this$0, this.$time, r6);
        r0.p$ = (g0) r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(g0 r1, c<? super Unit> r2) {
        return ((CoroutinesTask$runDelay$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        g0 r2 = (g0) this.L$0;
        n.b(r11);
        g0 r12 = r2;
    L26:
        Object r7 = CoroutinesTask.b(this.this$0).invoke(r12);     // Catch: Exception -> L17
        Function1 r3 = CoroutinesTask.d(this.this$0);     // Catch: Exception -> L17
        if (r3 == null) goto L25;
        g0 r4 = r12;
        g.d(r4, CoroutinesTask.e(this.this$0), null, new CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$1(r3, null, this, r12, r7), 2, null);     // Catch: Exception -> L17
    L25:
        return Unit.a;
    L17:
        e = move-exception;
        Function1 r5 = CoroutinesTask.c(this.this$0);
        if (r5 == null) goto L23;
        g0 r6 = r12;
        if (g.d(r6, CoroutinesTask.a(this.this$0), null, new CoroutinesTask$runDelay$1$invokeSuspend$$inlined$run$lambda$2(r5, null, this, r12, e), 2, null) != null) goto L25;
    L23:
        g0 r8 = r12;
        g.d(r8, CoroutinesTask.g, null, new AnonymousClass3(e, null), 2, null);
        goto L25
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r11);
        r12 = this.p$;
        if (h0.h(r12) == false) goto L25;
        long r9 = this.$time;
        this.L$0 = r12;
        this.label = 1;
        if (DelayKt.b(r9, this) != r0) goto L26;
        return r0;
    }
}
