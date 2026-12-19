package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
final class FlowExtKt$flowWithLifecycle$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.m<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ Lifecycle.State $minActiveState;
    final /* synthetic */ kotlinx.coroutines.flow.d<Object> $this_flowWithLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name */
    @Metadata
    @DebugMetadata(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {99}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.channels.m<Object> $$this$callbackFlow;
        final /* synthetic */ kotlinx.coroutines.flow.d<Object> $this_flowWithLifecycle;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1$a */
        @Metadata
        public static final class a implements kotlinx.coroutines.flow.e<Object> {
            final /* synthetic */ kotlinx.coroutines.channels.m a;

            public a(kotlinx.coroutines.channels.m r1) {
                this.a = r1;
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object emit(Object r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
                Object r4 = this.a.G(r2, r3);
                if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
                return r4;
            L6:
                return Unit.a;
            }
        }

        AnonymousClass1(kotlinx.coroutines.flow.d<Object> r1, kotlinx.coroutines.channels.m<Object> r2, kotlin.coroutines.c<? super AnonymousClass1> r3) {
            this.$this_flowWithLifecycle = r1;
            this.$$this$callbackFlow = r2;
            super(2, r3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
            return new AnonymousClass1(this.$this_flowWithLifecycle, this.$$this$callbackFlow, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass1) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r5) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            kotlin.n.b(r5);
        L12:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            kotlin.n.b(r5);
            kotlinx.coroutines.flow.d<Object> r6 = this.$this_flowWithLifecycle;
            a r3 = new a(this.$$this$callbackFlow);
            this.label = 1;
            if (r6.a(r3, this) != r0) goto L12;
            return r0;
        }
    }

    FlowExtKt$flowWithLifecycle$1(Lifecycle r1, Lifecycle.State r2, kotlinx.coroutines.flow.d<Object> r3, kotlin.coroutines.c<? super FlowExtKt$flowWithLifecycle$1> r4) {
        this.$lifecycle = r1;
        this.$minActiveState = r2;
        this.$this_flowWithLifecycle = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        FlowExtKt$flowWithLifecycle$1 r0 = new FlowExtKt$flowWithLifecycle$1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.m<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.channels.m<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowExtKt$flowWithLifecycle$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlinx.coroutines.channels.m r2 = (kotlinx.coroutines.channels.m) this.L$0;
        kotlin.n.b(r8);
    L12:
        kotlinx.coroutines.channels.o.a.a(r2, null, 1, null);
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r8);
        kotlinx.coroutines.channels.m r9 = (kotlinx.coroutines.channels.m) this.L$0;
        Lifecycle r3 = this.$lifecycle;
        Lifecycle.State r4 = this.$minActiveState;
        AnonymousClass1 r5 = new AnonymousClass1(this.$this_flowWithLifecycle, r9, null);
        this.L$0 = r9;
        this.label = 1;
        if (RepeatOnLifecycleKt.a(r3, r4, r5, this) != r0) goto L11;
        return r0;
    L11:
        r2 = r9;
        goto L12
    }
}
