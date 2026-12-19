package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class AwaitKt {
    @Nullable
    public static final Object a(@NotNull Collection<? extends l1> r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
        if ((r5 instanceof AwaitKt$joinAll$3) == false) goto L7;
        AwaitKt$joinAll$3 r0 = (AwaitKt$joinAll$3) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Iterator r7 = (Iterator) r0.L$0;
        kotlin.n.b(r6);
    L16:
        if (r7.hasNext() == false) goto L21;
        l1 r8 = (l1) r7.next();
        r0.L$0 = r7;
        r0.label = 1;
        if (r8.V(r0) != r2) goto L16;
        return r2;
    L21:
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
        r7 = r4.iterator();
    L7:
        r0 = new AwaitKt$joinAll$3(r5);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    @Nullable
    public static final Object b(@NotNull l1[] r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof AwaitKt$joinAll$1) == false) goto L7;
        AwaitKt$joinAll$1 r0 = (AwaitKt$joinAll$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        int r8 = r0.I$1;
        int r4 = r0.I$0;
        l1[] r9 = (l1[]) r0.L$0;
        kotlin.n.b(r7);
        l1[] r10 = r9;
    L19:
        r4 = r4 + 1;
    L15:
        if (r4 >= r8) goto L21;
        l1 r11 = r10[r4];
        r0.L$0 = r10;
        r0.I$0 = r4;
        r0.I$1 = r8;
        r0.label = 1;
        if (r11.V(r0) != r2) goto L19;
        return r2;
    L21:
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        r10 = r5;
        r8 = r5.length;
        r4 = 0;
    L7:
        r0 = new AwaitKt$joinAll$1(r6);
        goto L8
    }
}
