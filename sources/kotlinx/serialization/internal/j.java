package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class j extends n1<byte[]> {

    @NotNull
    private byte[] a;
    private int b;

    public j(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bufferWithData");
        this.a = r2;
        this.b = r2.length;
        b(10);
    }

    @Override // kotlinx.serialization.internal.n1
    public /* bridge */ /* synthetic */ byte[] a() {
        return f();
    }

    @Override // kotlinx.serialization.internal.n1
    public void b(int r3) {
        byte[] r0 = this.a;
        if (r0.length >= r3) goto L6;
        byte[] r4 = Arrays.copyOf(r0, kotlin.ranges.l.c(r3, r0.length * 2));
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");
        this.a = r4;
        return;
    }

    @Override // kotlinx.serialization.internal.n1
    public int d() {
        return this.b;
    }

    public final void e(byte r4) {
        n1.c(this, 0, 1, null);
        byte[] r0 = this.a;
        int r1 = d();
        this.b = r1 + 1;
        r0[r1] = r4;
    }

    @NotNull
    public byte[] f() {
        byte[] r0 = Arrays.copyOf(this.a, d());
        Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, newSize)");
        return r0;
    }
}
