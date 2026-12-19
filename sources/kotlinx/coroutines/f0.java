package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f0 extends kotlin.coroutines.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String b;

    public static final class a implements CoroutineContext.a<f0> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    @NotNull
    public final String b0() {
        return this.b;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof f0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.b, ((f0) r4).b) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CoroutineName(" + this.b + ')';
    }
}
