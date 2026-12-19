package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class f extends y0 {

    @NotNull
    private final Thread j;

    public f(@NotNull Thread r1) {
        this.j = r1;
    }

    @Override // kotlinx.coroutines.z0
    @NotNull
    protected Thread r0() {
        return this.j;
    }
}
