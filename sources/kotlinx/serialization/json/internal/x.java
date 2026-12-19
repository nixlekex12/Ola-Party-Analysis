package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class x {

    @NotNull
    private Object[] a;

    @NotNull
    private int[] b;
    private int c;

    @Metadata
    private static final class a {

        @NotNull
        public static final a a = null;

        static {
            a = new a();
        }

        private a() {
        }
    }

    public x() {
        this.a = new Object[8];
        int[] r1 = new int[8];
        int r2 = 0;
    L4:
        if (r2 >= 8) goto L6;
        r1[r2] = -1;
        r2 = r2 + 1;
        goto L4
    L6:
        this.b = r1;
        this.c = -1;
    }

    private final void e() {
        int r0 = this.c * 2;
        Object[] r1 = Arrays.copyOf(this.a, r0);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(this, newSize)");
        this.a = r1;
        int[] r2 = Arrays.copyOf(this.b, r0);
        Intrinsics.checkNotNullExpressionValue(r2, "copyOf(this, newSize)");
        this.b = r2;
    }

    @NotNull
    public final String a() {
        StringBuilder r0 = new StringBuilder();
        r0.append("$");
        int r1 = this.c + 1;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L19;
        Object r3 = this.a[r2];
        if ((r3 instanceof kotlinx.serialization.descriptors.f) == false) goto L15;
        kotlinx.serialization.descriptors.f r4 = (kotlinx.serialization.descriptors.f) r3;
        if (Intrinsics.c(r4.e(), kotlinx.serialization.descriptors.i.b.a) == true) goto L9;
        int r5 = this.b[r2];
        if (r5 < 0) goto L18;
        r0.append(".");
        r0.append(r4.g(r5));
    L18:
        r2 = r2 + 1;
        goto L3
    L9:
        if (this.b[r2] == (-1)) goto L18;
        r0.append("[");
        r0.append(this.b[r2]);
    L17:
        r0.append("]");
        goto L18
    L15:
        if (r3 == a.a) goto L18;
        r0.append("[");
        r0.append("'");
        r0.append(r3);
        r0.append("'");
        goto L17
    L19:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "StringBuilder().apply(builderAction).toString()");
        return r6;
    }

    public final void b() {
        int r0 = this.c;
        int[] r1 = this.b;
        if (r1[r0] != (-2)) goto L5;
        r1[r0] = -1;
        this.c = r0 - 1;
    L5:
        int r2 = this.c;
        if (r2 == (-1)) goto L9;
        this.c = r2 - 1;
        return;
    }

    public final void c(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "sd");
        int r0 = this.c + 1;
        this.c = r0;
        if (r0 != this.a.length) goto L5;
        e();
    L5:
        this.a[r0] = r3;
    }

    public final void d() {
        int[] r0 = this.b;
        int r1 = this.c;
        if (r0[r1] != (-2)) goto L6;
        this.a[r1] = a.a;
        return;
    }

    public final void f(@Nullable Object r4) {
        int[] r0 = this.b;
        int r1 = this.c;
        if (r0[r1] == (-2)) goto L7;
        int r2 = r1 + 1;
        this.c = r2;
        if (r2 != this.a.length) goto L7;
        e();
    L7:
        Object[] r3 = this.a;
        int r5 = this.c;
        r3[r5] = r4;
        this.b[r5] = -2;
    }

    public final void g(int r3) {
        this.b[this.c] = r3;
    }

    @NotNull
    public String toString() {
        return a();
    }
}
