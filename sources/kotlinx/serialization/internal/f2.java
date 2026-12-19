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
public final class f2 extends n1<kotlin.s> {

    @NotNull
    private int[] a;
    private int b;

    private f2(int[] r1) {
        this.a = r1;
        this.b = kotlin.s.k(r1);
        b(10);
    }

    public /* synthetic */ f2(int[] r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // kotlinx.serialization.internal.n1
    public /* bridge */ /* synthetic */ kotlin.s a() {
        return kotlin.s.a(f());
    }

    @Override // kotlinx.serialization.internal.n1
    public void b(int r3) {
        if (kotlin.s.k(this.a) >= r3) goto L6;
        int[] r0 = this.a;
        int[] r4 = Arrays.copyOf(r0, kotlin.ranges.l.c(r3, kotlin.s.k(r0) * 2));
        Intrinsics.checkNotNullExpressionValue(r4, "copyOf(this, newSize)");
        this.a = kotlin.s.d(r4);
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
        kotlin.s.o(r0, r1, r4);
    }

    @NotNull
    public int[] f() {
        int[] r0 = Arrays.copyOf(this.a, d());
        Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, newSize)");
        return kotlin.s.d(r0);
    }
}
