package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class WhileSelectKt {
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:18:0x004f). Please report as a decompilation issue!!! */
    @ExperimentalCoroutinesApi
    @Nullable
    public static final Object a(@NotNull Function1<? super b<? super Boolean>, Unit> r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
        if ((r5 instanceof WhileSelectKt$whileSelect$1) == false) goto L7;
        WhileSelectKt$whileSelect$1 r0 = (WhileSelectKt$whileSelect$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        r4 = (Function1) r0.L$0;
        kotlin.n.b(r6);
    L19:
        if (((Boolean) r6).booleanValue() == false) goto L21;
    L15:
        SelectImplementation r7 = new SelectImplementation(r0.getContext());
        r4.invoke(r7);
        r0.L$0 = r4;
        r0.label = 1;
        r6 = r7.p(r0);
        if (r6 != r2) goto L19;
        return r2;
    L21:
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
    L7:
        r0 = new WhileSelectKt$whileSelect$1(r5);
        goto L8
    }
}
