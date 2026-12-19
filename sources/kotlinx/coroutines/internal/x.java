package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class x {

    @JvmField
    @NotNull
    public final LockFreeLinkedListNode a;

    public x(@NotNull LockFreeLinkedListNode r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "Removed[" + this.a + ']';
    }
}
