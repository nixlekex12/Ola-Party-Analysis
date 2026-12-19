package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2<kotlinx.coroutines.g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ g1<Object> $shared;
    final /* synthetic */ n1 $started;
    final /* synthetic */ d<Object> $upstream;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, kotlin.coroutines.c<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        AnonymousClass1(kotlin.coroutines.c<? super AnonymousClass1> r2) {
            super(2, r2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
            AnonymousClass1 r0 = new AnonymousClass1(r3);
            r0.I$0 = ((Number) r2).intValue();
            return r0;
        }

        @Nullable
        public final Object invoke(int r1, @Nullable kotlin.coroutines.c<? super Boolean> r2) {
            return ((AnonymousClass1) create(Integer.valueOf(r1), r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer r1, kotlin.coroutines.c<? super Boolean> r2) {
            return invoke(r1.intValue(), r2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r2) {
            kotlin.coroutines.intrinsics.a.d();
            if (this.label != 0) goto L11;
            kotlin.n.b(r2);
            if (this.I$0 <= 0) goto L7;
            boolean r3 = true;
        L9:
            return kotlin.coroutines.jvm.internal.a.a(r3);
        L7:
            r3 = false;
            goto L9
        L11:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2<SharingCommand, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ g1<Object> $shared;
        final /* synthetic */ d<Object> $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2$a */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[SharingCommand.values().length];
                r0[SharingCommand.START.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
            L11:
                r0[SharingCommand.STOP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
            L15:
                r0[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
            L6:
                a = r0;
            }
        }

        AnonymousClass2(d<Object> r1, g1<Object> r2, Object r3, kotlin.coroutines.c<? super AnonymousClass2> r4) {
            this.$upstream = r1;
            this.$shared = r2;
            this.$initialValue = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r5, @NotNull kotlin.coroutines.c<?> r6) {
            AnonymousClass2 r0 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, r6);
            r0.L$0 = r5;
            return r0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(SharingCommand r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull SharingCommand r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass2) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r4) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            kotlin.n.b(r4);
        L21:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            kotlin.n.b(r4);
            SharingCommand r5 = (SharingCommand) this.L$0;
            int r6 = a.a[r5.ordinal()];
            if (r6 != 1) goto L11;
            d<Object> r7 = this.$upstream;
            g1<Object> r2 = this.$shared;
            this.label = 1;
            if (r7.a(r2, this) != r0) goto L21;
            return r0;
        L11:
            if (r6 != 3) goto L21;
            Object r8 = this.$initialValue;
            if (r8 != l1.a) goto L16;
            this.$shared.b();
            goto L21
        L16:
            this.$shared.c(r8);
            goto L21
        }
    }

    FlowKt__ShareKt$launchSharing$1(n1 r1, d<Object> r2, g1<Object> r3, Object r4, kotlin.coroutines.c<? super FlowKt__ShareKt$launchSharing$1> r5) {
        this.$started = r1;
        this.$upstream = r2;
        this.$shared = r3;
        this.$initialValue = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, r8);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__ShareKt$launchSharing$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L13;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L11;
        if (r1 == 3) goto L12;
        if (r1 == 4) goto L12;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L11:
        kotlin.n.b(r8);
    L23:
        d<Object> r9 = this.$upstream;
        g1<Object> r2 = this.$shared;
        this.label = 3;
        if (r9.a(r2, this) != r0) goto L30;
        return r0;
    L30:
        return Unit.a;
    L12:
        kotlin.n.b(r8);
        goto L30
    L13:
        kotlin.n.b(r8);
        n1 r10 = this.$started;
        n1.a r3 = n1.a;
        if (r10 != r3.a()) goto L19;
        d<Object> r11 = this.$upstream;
        g1<Object> r4 = this.$shared;
        this.label = 1;
        if (r11.a(r4, this) != r0) goto L30;
        return r0;
    L19:
        if (this.$started != r3.b()) goto L26;
        q1<Integer> r12 = this.$shared.d();
        AnonymousClass1 r5 = new AnonymousClass1(null);
        this.label = 2;
        if (f.m(r12, r5, this) != r0) goto L23;
        return r0;
    L26:
        d r13 = f.h(this.$started.a(this.$shared.d()));
        AnonymousClass2 r6 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, null);
        this.label = 4;
        if (f.e(r13, r6, this) != r0) goto L30;
        return r0;
    }
}
