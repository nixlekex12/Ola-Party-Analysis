package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class o1 implements n1 {
    public o1() {
    }

    @Override // kotlinx.coroutines.flow.n1
    @NotNull
    public d<SharingCommand> a(@NotNull q1<Integer> r1) {
        return f.s(SharingCommand.START);
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Eagerly";
    }
}
