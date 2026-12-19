package kotlin.reflect;

import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public final class KTypeProjection {

    @NotNull
    public static final a c = null;

    @JvmField
    @NotNull
    public static final KTypeProjection d = null;

    @Nullable
    private final KVariance a;

    @Nullable
    private final p b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KTypeProjection a(@NotNull p r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            return new KTypeProjection(KVariance.INVARIANT, r3);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KVariance.values().length];
            r0[KVariance.INVARIANT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[KVariance.IN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[KVariance.OUT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        c = new a(null);
        d = new KTypeProjection(null, null);
    }

    public KTypeProjection(@Nullable KVariance r4, @Nullable p r5) {
        this.a = r4;
        this.b = r5;
        boolean r0 = true;
        if (r4 != null) goto L5;
        boolean r2 = true;
    L6:
        if (r5 != null) goto L8;
        boolean r6 = true;
    L9:
        if (r2 == r6) goto L12;
        r0 = false;
    L12:
        if (r0 == true) goto L18;
        if (r4 != null) goto L15;
        String r7 = "Star projection must have no type specified.";
    L17:
        throw new IllegalArgumentException(r7.toString());
    L15:
        r7 = "The projection variance " + r4 + " requires type to be specified.";
        goto L17
    L18:
        return;
    L8:
        r6 = false;
        goto L9
    L5:
        r2 = false;
        goto L6
    }

    @Nullable
    public final p a() {
        return this.b;
    }

    @Nullable
    public final KVariance b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof KTypeProjection) == true) goto L8;
        return false;
    L8:
        KTypeProjection r6 = (KTypeProjection) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        KVariance r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        p r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        KVariance r0 = this.a;
        if (r0 != null) goto L5;
        int r1 = -1;
    L6:
        if (r1 != (-1)) goto L8;
        return "*";
    L8:
        if (r1 == 1) goto L22;
        if (r1 != 2) goto L12;
        StringBuilder r2 = new StringBuilder();
        String r3 = "in ";
    L17:
        r2.append(r3);
        r2.append(this.b);
        return r2.toString();
    L12:
        if (r1 != 3) goto L15;
        r2 = new StringBuilder();
        r3 = "out ";
        goto L17
    L15:
        throw new NoWhenBranchMatchedException();
    L22:
        return String.valueOf(this.b);
    L5:
        r1 = b.a[r0.ordinal()];
        goto L6
    }
}
