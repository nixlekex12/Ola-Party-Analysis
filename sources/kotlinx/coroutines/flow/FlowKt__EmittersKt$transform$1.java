package kotlinx.coroutines.flow;

import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", f = "Emitters.kt", l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend")
@SourceDebugExtension
public final class FlowKt__EmittersKt$transform$1 extends SuspendLambda implements Function2<e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object> $this_transform;
    final /* synthetic */ kotlin.jvm.functions.n<e<Object>, Object, kotlin.coroutines.c<? super Unit>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1, reason: invalid class name */
    @SourceDebugExtension
    public static final class AnonymousClass1<T> implements e {
        final /* synthetic */ kotlin.jvm.functions.n<e<Object>, T, kotlin.coroutines.c<? super Unit>, Object> a;
        final /* synthetic */ e<Object> b;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(kotlin.jvm.functions.n<? super e<Object>, ? super T, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1, e<Object> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            if ((r6 instanceof FlowKt__EmittersKt$transform$1$1$emit$1) == false) goto L7;
            FlowKt__EmittersKt$transform$1$1$emit$1 r0 = (FlowKt__EmittersKt$transform$1$1$emit$1) r6;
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
        L18:
            return Unit.a;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r7);
            kotlin.jvm.functions.n<e<Object>, T, kotlin.coroutines.c<? super Unit>, Object> r8 = this.a;
            e<Object> r4 = this.b;
            r0.label = 1;
            if (r8.invoke(r4, r5, r0) != r2) goto L18;
            return r2;
        L7:
            r0 = new FlowKt__EmittersKt$transform$1$1$emit$1(this, r6);
            goto L8
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__EmittersKt$transform$1(d<Object> r1, kotlin.jvm.functions.n<? super e<Object>, Object, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r2, kotlin.coroutines.c<? super FlowKt__EmittersKt$transform$1> r3) {
        this.$this_transform = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__EmittersKt$transform$1 r0 = new FlowKt__EmittersKt$transform$1(this.$this_transform, this.$transform, r5);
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
        return ((FlowKt__EmittersKt$transform$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r6) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        kotlin.n.b(r6);
    L12:
        return Unit.a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        kotlin.n.b(r6);
        e r7 = (e) this.L$0;
        d<Object> r2 = this.$this_transform;
        AnonymousClass1 r3 = new AnonymousClass1(this.$transform, r7);
        this.label = 1;
        if (r2.a(r3, this) != r0) goto L12;
        return r0;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object r4) {
        e r5 = (e) this.L$0;
        d<Object> r0 = this.$this_transform;
        AnonymousClass1 r1 = new AnonymousClass1(this.$transform, r5);
        kotlin.jvm.internal.u.c(0);
        r0.a(r1, this);
        kotlin.jvm.internal.u.c(1);
        return Unit.a;
    }
}
