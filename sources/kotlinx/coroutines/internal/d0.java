package kotlinx.coroutines.internal;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d0 {

    @JvmField
    @NotNull
    public final String a;

    public d0(@NotNull String r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return '<' + this.a + '>';
    }
}
