package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class StartedLazily implements n1 {
    public StartedLazily() {
    }

    @Override // kotlinx.coroutines.flow.n1
    @NotNull
    public d<SharingCommand> a(@NotNull q1<Integer> r3) {
        return f.r(new StartedLazily$command$1(r3, null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
