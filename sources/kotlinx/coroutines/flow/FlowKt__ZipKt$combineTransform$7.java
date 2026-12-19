package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7", f = "Zip.kt", l = {308}, m = "invokeSuspend")
@SourceDebugExtension
public final class FlowKt__ZipKt$combineTransform$7 extends SuspendLambda implements Function2<e<Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object>[] $flowArray;
    final /* synthetic */ kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$1, reason: invalid class name */
    @SourceDebugExtension
    public static final class AnonymousClass1 extends Lambda implements Function0<Object[]> {
        final /* synthetic */ d<Object>[] $flowArray;

        public AnonymousClass1(d<Object>[] r1) {
            this.$flowArray = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object[] invoke() {
            return invoke2();
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object[] invoke2() {
            int r0 = this.$flowArray.length;
            Intrinsics.l(0, "T?");
            return new Object[r0];
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$7$2", f = "Zip.kt", l = {308}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class AnonymousClass2 extends SuspendLambda implements kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> $transform;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(kotlin.jvm.functions.n<? super e<Object>, ? super Object[], ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r1, kotlin.coroutines.c<? super AnonymousClass2> r2) {
            this.$transform = r1;
            super(3, r2);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, Object[] r2, kotlin.coroutines.c<? super Unit> r3) {
            return invoke2(r1, r2, r3);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull e<Object> r3, @NotNull Object[] r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
            Intrinsics.k();
            AnonymousClass2 r0 = new AnonymousClass2(this.$transform, r5);
            r0.L$0 = r3;
            r0.L$1 = r4;
            return r0.invokeSuspend(Unit.a);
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
            e<Object> r7 = (e) this.L$0;
            Object[] r2 = (Object[]) this.L$1;
            kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> r3 = this.$transform;
            this.L$0 = null;
            this.label = 1;
            if (r3.invoke(r7, r2, this) != r0) goto L12;
            return r0;
        }

        @Nullable
        public final Object invokeSuspend$$forInline(@NotNull Object r3) {
            e<Object> r4 = (e) this.L$0;
            Object[] r0 = (Object[]) this.L$1;
            this.$transform.invoke(r4, r0, this);
            return Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ZipKt$combineTransform$7(d<Object>[] r1, kotlin.jvm.functions.n<? super e<Object>, ? super Object[], ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r2, kotlin.coroutines.c<? super FlowKt__ZipKt$combineTransform$7> r3) {
        this.$flowArray = r1;
        this.$transform = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        FlowKt__ZipKt$combineTransform$7 r0 = new FlowKt__ZipKt$combineTransform$7(this.$flowArray, this.$transform, r5);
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
        return ((FlowKt__ZipKt$combineTransform$7) create(r1, r2)).invokeSuspend(Unit.a);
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
        d<Object>[] r2 = this.$flowArray;
        Intrinsics.k();
        AnonymousClass1 r3 = new AnonymousClass1(this.$flowArray);
        Intrinsics.k();
        AnonymousClass2 r4 = new AnonymousClass2(this.$transform, null);
        this.label = 1;
        if (CombineKt.a(r9, r2, r3, r4, this) != r0) goto L12;
        return r0;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object r6) {
        e r7 = (e) this.L$0;
        d<Object>[] r0 = this.$flowArray;
        Intrinsics.k();
        AnonymousClass1 r1 = new AnonymousClass1(this.$flowArray);
        Intrinsics.k();
        AnonymousClass2 r2 = new AnonymousClass2(this.$transform, null);
        kotlin.jvm.internal.u.c(0);
        CombineKt.a(r7, r0, r1, r2, this);
        kotlin.jvm.internal.u.c(1);
        return Unit.a;
    }
}
