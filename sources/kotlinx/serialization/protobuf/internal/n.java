package kotlinx.serialization.protobuf.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class n {

    @NotNull
    private long[] a;

    @JvmField
    protected int b;

    public n() {
        this.a = new long[8];
        this.b = -1;
    }

    public static final /* synthetic */ void l0(n r0, long r1) {
        r0.r0(r1);
    }

    private final void m0() {
        long[] r0 = this.a;
        long[] r1 = Arrays.copyOf(r0, r0.length * 2);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(this, newSize)");
        this.a = r1;
    }

    protected final long n0() {
        return this.a[this.b];
    }

    protected final long o0() {
        int r0 = this.b;
        if (r0 != (-1)) goto L6;
        return 19500;
    L6:
        return this.a[r0];
    }

    protected final long p0() {
        int r0 = this.b;
        if (r0 < 0) goto L7;
        long[] r1 = this.a;
        this.b = r0 - 1;
        return r1[r0];
    L7:
        throw new SerializationException("No tag in stack for requested element");
    }

    protected final long q0() {
        int r0 = this.b;
        if (r0 != (-1)) goto L5;
        return 19500;
    L5:
        long[] r1 = this.a;
        this.b = r0 - 1;
        return r1[r0];
    }

    protected final void r0(long r4) {
        if (r4 != 19500) goto L5;
        return;
    L5:
        int r0 = this.b + 1;
        this.b = r0;
        if (r0 < this.a.length) goto L8;
        m0();
    L8:
        this.a[r0] = r4;
    }
}
