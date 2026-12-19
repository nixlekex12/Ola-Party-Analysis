package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__CountKt {

    static final class a<T> implements e {
        final /* synthetic */ Ref$IntRef a;

        a(Ref$IntRef r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.element++;
            return Unit.a;
        }
    }

    @Nullable
    public static final <T> Object a(@NotNull d<? extends T> r4, @NotNull kotlin.coroutines.c<? super Integer> r5) {
        if ((r5 instanceof FlowKt__CountKt$count$1) == false) goto L7;
        FlowKt__CountKt$count$1 r0 = (FlowKt__CountKt$count$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$IntRef r7 = (Ref$IntRef) r0.L$0;
        kotlin.n.b(r6);
    L19:
        return kotlin.coroutines.jvm.internal.a.b(r7.element);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
        Ref$IntRef r8 = new Ref$IntRef();
        e<? super Object> r9 = new a(r8);
        r0.L$0 = r8;
        r0.label = 1;
        if (r4.a(r9, r0) != r2) goto L17;
        return r2;
    L17:
        r7 = r8;
    L7:
        r0 = new FlowKt__CountKt$count$1(r5);
        goto L8
    }

    @Nullable
    public static final <T> Object b(@NotNull d<? extends T> r4, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super Integer> r6) {
        if ((r6 instanceof FlowKt__CountKt$count$3) == false) goto L7;
        FlowKt__CountKt$count$3 r0 = (FlowKt__CountKt$count$3) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$IntRef r8 = (Ref$IntRef) r0.L$0;
        kotlin.n.b(r7);
    L19:
        return kotlin.coroutines.jvm.internal.a.b(r8.element);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        Ref$IntRef r9 = new Ref$IntRef();
        e<? super Object> r10 = new FlowKt__CountKt$count$4(r5, r9);
        r0.L$0 = r9;
        r0.label = 1;
        if (r4.a(r10, r0) != r2) goto L17;
        return r2;
    L17:
        r8 = r9;
    L7:
        r0 = new FlowKt__CountKt$count$3(r6);
        goto L8
    }
}
