package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class q1 extends z implements t0, f1 {
    public r1 d;

    public q1() {
    }

    @Override // kotlinx.coroutines.f1
    public boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.t0
    public void dispose() {
        r().L0(this);
    }

    @Override // kotlinx.coroutines.f1
    @Nullable
    public w1 getList() {
        return null;
    }

    @NotNull
    public final r1 r() {
        r1 r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("job");
        return null;
    }

    public final void s(@NotNull r1 r1) {
        this.d = r1;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    @NotNull
    public String toString() {
        return i0.a(this) + '@' + i0.b(this) + "[job@" + i0.b(r()) + ']';
    }
}
