package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class n0 extends n1<int[]> {

    @NotNull
    private int[] a;
    private int b;

    public n0(@NotNull int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bufferWithData");
        this.a = r2;
        this.b = r2.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public /* bridge */ /* synthetic */ int[] a() {
        return f();
    }

    @Override // kotlinx.serialization.internal.n1
    public void b(int r3) {
        int[] r0 = this.a;
        if (r0.length >= r3) goto L6;
        int[] r4 = Arrays.copyOf(r0, kotlin.ranges.l.c(r3, r0.length * 2));
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");
        this.a = r4;
        return;
    }

    @Override // kotlinx.serialization.internal.n1
    public int d() {
        return this.b;
    }

    public final void e(int r4) {
        n1.c(this, 0, 1, null);
        int[] r0 = this.a;
        int r1 = d();
        this.b = r1 + 1;
        r0[r1] = r4;
    }

    @NotNull
    public int[] f() {
        int[] r0 = Arrays.copyOf(this.a, d());
        Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, newSize)");
        return r0;
    }
}
