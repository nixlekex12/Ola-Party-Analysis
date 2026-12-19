package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class m1 extends kotlinx.coroutines.flow.internal.c<SharedFlowImpl<?>> {

    @JvmField
    public long a;

    @JvmField
    @Nullable
    public kotlin.coroutines.c<? super Unit> b;

    public m1() {
        this.a = -1;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public /* bridge */ /* synthetic */ boolean a(SharedFlowImpl<?> r1) {
        return c(r1);
    }

    @Override // kotlinx.coroutines.flow.internal.c
    public /* bridge */ /* synthetic */ kotlin.coroutines.c[] b(SharedFlowImpl<?> r1) {
        return d(r1);
    }

    public boolean c(@NotNull SharedFlowImpl<?> r6) {
        if (this.a < 0) goto L6;
        return false;
    L6:
        this.a = r6.X();
        return true;
    }

    @NotNull
    public kotlin.coroutines.c<Unit>[] d(@NotNull SharedFlowImpl<?> r5) {
        long r0 = this.a;
        this.a = -1;
        this.b = null;
        return r5.W(r0);
    }
}
