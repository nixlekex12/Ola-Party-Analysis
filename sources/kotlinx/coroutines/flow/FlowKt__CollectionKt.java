package kotlinx.coroutines.flow;

import java.util.Collection;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final /* synthetic */ class FlowKt__CollectionKt {

    static final class a<T> implements e {

        /* JADX INFO: Incorrect field signature: TC; */
        final /* synthetic */ Collection a;

        /* JADX WARN: Incorrect types in method signature: (TC;)V */
        a(Collection r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.add(r1);
            return Unit.a;
        }
    }

    @Nullable
    public static final <T, C extends Collection<? super T>> Object a(@NotNull d<? extends T> r4, @NotNull C r5, @NotNull kotlin.coroutines.c<? super C> r6) {
        if ((r6 instanceof FlowKt__CollectionKt$toCollection$1) == false) goto L7;
        FlowKt__CollectionKt$toCollection$1 r0 = (FlowKt__CollectionKt$toCollection$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Collection r8 = (Collection) r0.L$0;
        kotlin.n.b(r7);
        return r8;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        e<? super Object> r9 = new a(r5);
        r0.L$0 = r5;
        r0.label = 1;
        if (r4.a(r9, r0) != r2) goto L18;
        return r2;
    L18:
        return r5;
    L7:
        r0 = new FlowKt__CollectionKt$toCollection$1(r6);
        goto L8
    }
}
