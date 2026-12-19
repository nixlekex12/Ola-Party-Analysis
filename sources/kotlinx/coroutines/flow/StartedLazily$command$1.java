package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
final class StartedLazily$command$1 extends SuspendLambda implements Function2<e<? super SharingCommand>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ q1<Integer> $subscriptionCount;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StartedLazily$command$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements e {
        final /* synthetic */ Ref$BooleanRef a;
        final /* synthetic */ e<SharingCommand> b;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Ref$BooleanRef r1, e<? super SharingCommand> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Nullable
        public final Object a(int r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            if ((r6 instanceof StartedLazily$command$1$1$emit$1) == false) goto L7;
            StartedLazily$command$1$1$emit$1 r0 = (StartedLazily$command$1$1$emit$1) r6;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r7 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            kotlin.n.b(r7);
        L22:
            return Unit.a;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r7);
            if (r5 <= 0) goto L24;
            Ref$BooleanRef r8 = this.a;
            if (r8.element == true) goto L24;
            r8.element = true;
            e<SharingCommand> r9 = this.b;
            SharingCommand r10 = SharingCommand.START;
            r0.label = 1;
            if (r9.emit(r10, r0) != r2) goto L22;
            return r2;
        L24:
            return Unit.a;
        L7:
            r0 = new StartedLazily$command$1$1$emit$1(this, r6);
            goto L8
        }

        @Override // kotlinx.coroutines.flow.e
        public /* bridge */ /* synthetic */ Object emit(Object r1, kotlin.coroutines.c r2) {
            return a(((Number) r1).intValue(), r2);
        }
    }

    StartedLazily$command$1(q1<Integer> r1, kotlin.coroutines.c<? super StartedLazily$command$1> r2) {
        this.$subscriptionCount = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        StartedLazily$command$1 r0 = new StartedLazily$command$1(this.$subscriptionCount, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(e<? super SharingCommand> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<? super SharingCommand> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((StartedLazily$command$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L6;
        kotlin.n.b(r6);
    L12:
        throw new KotlinNothingValueException();
    L6:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r6);
        e r7 = (e) this.L$0;
        Ref$BooleanRef r2 = new Ref$BooleanRef();
        q1<Integer> r3 = this.$subscriptionCount;
        AnonymousClass1 r4 = new AnonymousClass1(r2, r7);
        this.label = 1;
        if (r3.a(r4, this) != r0) goto L12;
        return r0;
    }
}
