package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.l1;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
final class RepeatOnLifecycleKt$repeatOnLifecycle$3 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> $block;
    final /* synthetic */ Lifecycle.State $state;
    final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
    @Metadata
    @DebugMetadata(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.g0 $$this$coroutineScope;
        final /* synthetic */ Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Lifecycle r1, Lifecycle.State r2, kotlinx.coroutines.g0 r3, Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r4, kotlin.coroutines.c<? super AnonymousClass1> r5) {
            this.$this_repeatOnLifecycle = r1;
            this.$state = r2;
            this.$$this$coroutineScope = r3;
            this.$block = r4;
            super(2, r5);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
            return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, r8);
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

        /* JADX WARN: Type inference failed for: r10v0, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r17) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r2 = this.label;
            if (r2 == 0) goto L12;
            if (r2 != 1) goto L11;
            Function2 r1 = (Function2) this.L$5;
            kotlinx.coroutines.g0 r3 = (kotlinx.coroutines.g0) this.L$4;
            Lifecycle r4 = (Lifecycle) this.L$3;
            Lifecycle.State r5 = (Lifecycle.State) this.L$2;
            Ref$ObjectRef r6 = (Ref$ObjectRef) this.L$1;
            Ref$ObjectRef r7 = (Ref$ObjectRef) this.L$0;
            kotlin.n.b(r17);     // Catch: Throwable -> L8
        L23:
            l1 r8 = (l1) r7.element;
            if (r8 == null) goto L27;
            l1.a.a(r8, null, 1, null);
        L27:
            l r9 = (l) r6.element;
            if (r9 == null) goto L32;
            this.$this_repeatOnLifecycle.c(r9);
        L32:
            return Unit.a;
        L8:
            th = th;
        L35:
            l1 r10 = (l1) r7.element;
            if (r10 == null) goto L39;
            l1.a.a(r10, null, 1, null);
        L39:
            l r11 = (l) r6.element;
            if (r11 == null) goto L43;
            this.$this_repeatOnLifecycle.c(r11);
        L43:
            throw th;
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L12:
            kotlin.n.b(r17);
            if (this.$this_repeatOnLifecycle.b() == Lifecycle.State.DESTROYED) goto L15;
            final Ref$ObjectRef r12 = new Ref$ObjectRef();
            Ref$ObjectRef r13 = new Ref$ObjectRef();
            Lifecycle.State r14 = this.$state;     // Catch: Throwable -> L33
            Lifecycle r15 = this.$this_repeatOnLifecycle;     // Catch: Throwable -> L33
            final kotlinx.coroutines.g0 r16 = this.$$this$coroutineScope;     // Catch: Throwable -> L33
            final Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> r18 = this.$block;     // Catch: Throwable -> L33
            this.L$0 = r12;     // Catch: Throwable -> L33
            this.L$1 = r13;     // Catch: Throwable -> L33
            this.L$2 = r14;     // Catch: Throwable -> L33
            this.L$3 = r15;     // Catch: Throwable -> L33
            this.L$4 = r16;     // Catch: Throwable -> L33
            this.L$5 = r18;     // Catch: Throwable -> L33
            this.label = 1;     // Catch: Throwable -> L33
            final kotlinx.coroutines.m r19 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(this), 1);     // Catch: Throwable -> L33
            r19.B();     // Catch: Throwable -> L33
            final Lifecycle.Event r20 = Lifecycle.Event.upTo(r14);     // Catch: Throwable -> L33
            final Lifecycle.Event r21 = Lifecycle.Event.downFrom(r14);     // Catch: Throwable -> L33
            final kotlinx.coroutines.sync.a r110 = MutexKt.b(false, 1, null);     // Catch: Throwable -> L33
            ?? r111 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1(r20, r12, r16, r21, r19, r110, r18);     // Catch: Throwable -> L33
            r13.element = r111;     // Catch: Throwable -> L33
            r15.a((l) r111);     // Catch: Throwable -> L33
            Object r22 = r19.v();     // Catch: Throwable -> L33
            if (r22 != kotlin.coroutines.intrinsics.a.d()) goto L20;
            kotlin.coroutines.jvm.internal.e.c(this);     // Catch: Throwable -> L33
        L20:
            if (r22 != r0) goto L22;
            return r0;
        L22:
            r7 = r12;
            r6 = r13;
        L33:
            th = th;
            r7 = r12;
            r6 = r13;
            goto L35
        L15:
            return Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    RepeatOnLifecycleKt$repeatOnLifecycle$3(Lifecycle r1, Lifecycle.State r2, Function2<? super kotlinx.coroutines.g0, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r3, kotlin.coroutines.c<? super RepeatOnLifecycleKt$repeatOnLifecycle$3> r4) {
        this.$this_repeatOnLifecycle = r1;
        this.$state = r2;
        this.$block = r3;
        super(2, r4);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
        RepeatOnLifecycleKt$repeatOnLifecycle$3 r0 = new RepeatOnLifecycleKt$repeatOnLifecycle$3(this.$this_repeatOnLifecycle, this.$state, this.$block, r6);
        r0.L$0 = r5;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((RepeatOnLifecycleKt$repeatOnLifecycle$3) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r10) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r10);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r10);
        kotlinx.coroutines.g0 r6 = (kotlinx.coroutines.g0) this.L$0;
        v1 r11 = s0.c().f0();
        AnonymousClass1 r2 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, r6, this.$block, null);
        this.label = 1;
        if (kotlinx.coroutines.g.g(r11, r2, this) != r0) goto L12;
        return r0;
    }
}
