package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c0 extends CoroutineContext.Element {

    @NotNull
    public static final a c8 = null;

    public static final class a implements CoroutineContext.a<c0> {
        static final /* synthetic */ a a = null;

        static {
            a = new a();
        }

        private a() {
        }
    }

    static {
        c8 = a.a;
    }

    void s(@NotNull CoroutineContext r1, @NotNull Throwable r2);
}
