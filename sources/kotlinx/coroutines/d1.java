package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@DelicateCoroutinesApi
public final class d1 implements g0 {

    @NotNull
    public static final d1 a = null;

    static {
        a = new d1();
    }

    private d1() {
    }

    @Override // kotlinx.coroutines.g0
    @NotNull
    public CoroutineContext F() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
