package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2", f = "BroadcastChannel.kt", l = {291}, m = "invokeSuspend")
@SourceDebugExtension
final class BroadcastChannelImpl$registerSelectForSend$2 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ kotlinx.coroutines.selects.k<?> $select;
    int label;
    final /* synthetic */ BroadcastChannelImpl<E> this$0;

    BroadcastChannelImpl$registerSelectForSend$2(BroadcastChannelImpl<E> r1, Object r2, kotlinx.coroutines.selects.k<?> r3, kotlin.coroutines.c<? super BroadcastChannelImpl$registerSelectForSend$2> r4) {
        this.this$0 = r1;
        this.$element = r2;
        this.$select = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        return new BroadcastChannelImpl$registerSelectForSend$2(this.this$0, this.$element, this.$select, r5);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((BroadcastChannelImpl$registerSelectForSend$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to kotlinx.coroutines.channels.BroadcastChannelImpl$registerSelectForSend$2 for r5v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = r5.label;
        boolean r2 = true;
        if (r1 == 0) goto L11;
        if (r1 != 1) goto L9;
        kotlin.n.b(r6);     // Catch: java.lang.Throwable -> L7
    L38:
    L22:
        kotlinx.coroutines.channels.BroadcastChannelImpl<E> r6 = r5.this$0;
        java.util.concurrent.locks.ReentrantLock r6 = kotlinx.coroutines.channels.BroadcastChannelImpl.c1(r6);
        kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0;
        kotlinx.coroutines.selects.k<?> r1 = r5.$select;
        r6.lock();
        java.util.HashMap r3 = kotlinx.coroutines.channels.BroadcastChannelImpl.d1(r0);     // Catch: java.lang.Throwable -> L32
        if (r2 == false) goto L26;
        java.lang.Object r2 = kotlin.Unit.a;     // Catch: java.lang.Throwable -> L32
        goto L58;
    L27:
        r3.put(r1, r2);     // Catch: java.lang.Throwable -> L32
        kotlin.jvm.internal.Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");     // Catch: java.lang.Throwable -> L32
        kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r1;     // Catch: java.lang.Throwable -> L32
        kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r1;     // Catch: java.lang.Throwable -> L32
        kotlin.Unit r3 = kotlin.Unit.a;     // Catch: java.lang.Throwable -> L32
        kotlinx.coroutines.selects.TrySelectDetailedResult r2 = r2.y(r0, r3);     // Catch: java.lang.Throwable -> L32
        kotlinx.coroutines.selects.TrySelectDetailedResult r4 = kotlinx.coroutines.selects.TrySelectDetailedResult.REREGISTER;     // Catch: java.lang.Throwable -> L32
        if (r2 == r4) goto L30;
        java.util.HashMap r0 = kotlinx.coroutines.channels.BroadcastChannelImpl.d1(r0);     // Catch: java.lang.Throwable -> L32
        r0.remove(r1);     // Catch: java.lang.Throwable -> L32
    L30:
        r6.unlock();
        return r3;
    L26:
        r2 = kotlinx.coroutines.channels.BufferedChannelKt.z();     // Catch: java.lang.Throwable -> L32
    L32:
        r0 = move-exception;
        r6.unlock();
        throw r0;
    L9:
        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw r6;
    L11:
        kotlin.n.b(r6);
        kotlinx.coroutines.channels.BroadcastChannelImpl<E> r6 = r5.this$0;     // Catch: java.lang.Throwable -> L7
        java.lang.Object r1 = r5.$element;     // Catch: java.lang.Throwable -> L7
        r5.label = 1;     // Catch: java.lang.Throwable -> L7
        E r1 = (E) r1;
        kotlin.coroutines.c r5 = (kotlin.coroutines.c<? super kotlin.Unit>) r5;
        java.lang.Object r6 = r6.G(r1, r5);     // Catch: java.lang.Throwable -> L7
        if (r6 != r0) goto L38;
        return r0;
    L7:
        r6 = move-exception;
        kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0;
        boolean r0 = r0.g0();
        if (r0 == false) goto L35;
        boolean r0 = r6 instanceof kotlinx.coroutines.channels.ClosedSendChannelException;
        if (r0 == true) goto L21;
        kotlinx.coroutines.channels.BroadcastChannelImpl<E> r0 = r5.this$0;
        java.lang.Throwable r0 = r0.W();
        if (r0 != r6) goto L35;
    L21:
        r2 = false;
    L35:
        throw r6;
    }
}
