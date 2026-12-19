package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface o<E> {

    public static final class a {
        public static /* synthetic */ boolean a(o r0, Throwable r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L7;
            r1 = null;
        L7:
            return r0.E(r1);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
    }

    boolean E(@Nullable Throwable r1);

    @Nullable
    Object G(E r1, @NotNull kotlin.coroutines.c<? super Unit> r2);

    @NotNull
    kotlinx.coroutines.selects.h<E, o<E>> i();

    void q(@NotNull Function1<? super Throwable, Unit> r1);

    @NotNull
    Object r(E r1);
}
