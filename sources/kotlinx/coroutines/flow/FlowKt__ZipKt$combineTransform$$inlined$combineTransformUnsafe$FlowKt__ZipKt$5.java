package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5", f = "Zip.kt", l = {273}, m = "invokeSuspend")
@SourceDebugExtension
public final class FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5 extends SuspendLambda implements Function2<e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d[] $flows;
    final /* synthetic */ kotlin.jvm.functions.r $transform$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5$1", f = "Zip.kt", l = {333}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ kotlin.jvm.functions.r $transform$inlined;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(kotlin.coroutines.c r1, kotlin.jvm.functions.r r2) {
            this.$transform$inlined = r2;
            super(3, r1);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, Object[] r2, kotlin.coroutines.c<? super Unit> r3) {
            return invoke2(r1, r2, r3);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull e<Object> r3, @NotNull Object[] r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
            AnonymousClass1 r0 = new AnonymousClass1(r5, this.$transform$inlined);
            r0.L$0 = r3;
            r0.L$1 = r4;
            return r0.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r12) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            kotlin.n.b(r12);
        L12:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            kotlin.n.b(r12);
            e r4 = (e) this.L$0;
            Object[] r13 = (Object[]) this.L$1;
            kotlin.jvm.functions.r r3 = this.$transform$inlined;
            Object r5 = r13[0];
            Object r6 = r13[1];
            Object r7 = r13[2];
            Object r8 = r13[3];
            Object r9 = r13[4];
            this.label = 1;
            kotlin.jvm.internal.u.c(6);
            Object r14 = r3.invoke(r4, r5, r6, r7, r8, r9, this);
            kotlin.jvm.internal.u.c(7);
            if (r14 != r0) goto L12;
            return r0;
        }
    }

    public FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5(d[] r1, kotlin.coroutines.c r2, kotlin.jvm.functions.r r3) {
        this.$flows = r1;
        this.$transform$inlined = r3;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5 r0 = new FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5(this.$flows, r5, this.$transform$inlined);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__ZipKt$combineTransform$$inlined$combineTransformUnsafe$FlowKt__ZipKt$5) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r8) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r8);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r8);
        e r9 = (e) this.L$0;
        d[] r2 = this.$flows;
        Function0 r3 = FlowKt__ZipKt.a();
        AnonymousClass1 r4 = new AnonymousClass1(null, this.$transform$inlined);
        this.label = 1;
        if (CombineKt.a(r9, r2, r3, r4, this) != r0) goto L12;
        return r0;
    }
}
