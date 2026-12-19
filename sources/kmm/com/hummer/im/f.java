package kmm.com.hummer.im;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @JvmField
    public final int a;

    @JvmField
    @NotNull
    public final String b;

    @Nullable
    private final Object c;

    public f(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "desc");
        this(r2, r3, null);
    }

    public f(int r2, @NotNull String r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r3, "desc");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public String toString() {
        return "Error{" + this.a + ", " + this.b + '}';
    }
}
