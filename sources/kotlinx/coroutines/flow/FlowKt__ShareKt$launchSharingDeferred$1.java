package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharingDeferred$1", f = "Share.kt", l = {340}, m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharingDeferred$1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.u<q1<Object>> $result;
    final /* synthetic */ d<Object> $upstream;
    private /* synthetic */ Object L$0;
    int label;

    @SourceDebugExtension
    static final class a<T> implements e {
        final /* synthetic */ Ref$ObjectRef<h1<T>> a;
        final /* synthetic */ kotlinx.coroutines.g0 b;
        final /* synthetic */ kotlinx.coroutines.u<q1<T>> c;

        a(Ref$ObjectRef<h1<T>> r1, kotlinx.coroutines.g0 r2, kotlinx.coroutines.u<q1<T>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, kotlinx.coroutines.flow.h1, kotlinx.coroutines.flow.q1] */
        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
            h1<T> r6 = this.a.element;
            if (r6 == null) goto L5;
            r6.setValue(r4);
            Unit r7 = Unit.a;
        L6:
            if (r7 != null) goto L9;
            kotlinx.coroutines.g0 r8 = this.b;
            Ref$ObjectRef<h1<T>> r0 = this.a;
            kotlinx.coroutines.u<q1<T>> r1 = this.c;
            ?? r9 = (T) r1.a(r4);
            r1.p(new i1(r9, kotlinx.coroutines.o1.h(r8.F())));
            r0.element = r9;
        L9:
            return Unit.a;
        L5:
            r7 = null;
            goto L6
        }
    }

    FlowKt__ShareKt$launchSharingDeferred$1(d<Object> r1, kotlinx.coroutines.u<q1<Object>> r2, kotlin.coroutines.c<? super FlowKt__ShareKt$launchSharingDeferred$1> r3) {
        this.$upstream = r1;
        this.$result = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__ShareKt$launchSharingDeferred$1 r0 = new FlowKt__ShareKt$launchSharingDeferred$1(this.$upstream, this.$result, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__ShareKt$launchSharingDeferred$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L11;
        if (r1 != 1) goto L10;
        kotlin.n.b(r7);     // Catch: Throwable -> L7
    L15:
        return Unit.a;
    L10:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        kotlin.n.b(r7);
        kotlinx.coroutines.g0 r8 = (kotlinx.coroutines.g0) this.L$0;
        Ref$ObjectRef r2 = new Ref$ObjectRef();     // Catch: Throwable -> L7
        d<Object> r3 = this.$upstream;     // Catch: Throwable -> L7
        a r4 = new a(r2, r8, this.$result);     // Catch: Throwable -> L7
        this.label = 1;     // Catch: Throwable -> L7
        if (r3.a(r4, this) != r0) goto L15;
        return r0;
    L7:
        th = move-exception;
        this.$result.n(th);
        throw th;
    }
}
