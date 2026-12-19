package kotlinx.coroutines.android;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d extends v1 implements n0 {
    private d() {
    }

    public /* synthetic */ d(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public t0 O(long r1, @NotNull Runnable r3, @NotNull CoroutineContext r4) {
        return n0.a.a(this, r1, r3, r4);
    }
}
