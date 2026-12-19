package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
@ExperimentalUnsignedTypes
@PublishedApi
public final class l2 extends n1<kotlin.x> {

    @NotNull
    private short[] a;
    private int b;

    private l2(short[] r1) {
        this.a = r1;
        this.b = kotlin.x.k(r1);
        b(10);
    }

    public /* synthetic */ l2(short[] r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // kotlinx.serialization.internal.n1
    public /* bridge */ /* synthetic */ kotlin.x a() {
        return kotlin.x.a(f());
    }

    @Override // kotlinx.serialization.internal.n1
    public void b(int r3) {
        if (kotlin.x.k(this.a) >= r3) goto L6;
        short[] r0 = this.a;
        short[] r4 = Arrays.copyOf(r0, kotlin.ranges.l.c(r3, kotlin.x.k(r0) * 2));
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");
        this.a = kotlin.x.d(r4);
        return;
    }

    @Override // kotlinx.serialization.internal.n1
    public int d() {
        return this.b;
    }

    public final void e(short r4) {
        n1.c(this, 0, 1, null);
        short[] r0 = this.a;
        int r1 = d();
        this.b = r1 + 1;
        kotlin.x.o(r0, r1, r4);
    }

    @NotNull
    public short[] f() {
        short[] r0 = Arrays.copyOf(this.a, d());
        Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, newSize)");
        return kotlin.x.d(r0);
    }
}
