package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class z extends LockFreeLinkedListNode implements Function1<Throwable, Unit> {
    public z() {
    }

    public abstract void q(@Nullable Throwable r1);
}
