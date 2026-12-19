package kotlinx.coroutines.channels;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.m2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class p {

    @JvmField
    @NotNull
    public final m2 a;

    public p(@NotNull m2 r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "WaiterEB(" + this.a + ')';
    }
}
