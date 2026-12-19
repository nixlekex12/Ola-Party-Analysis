package kotlin.jvm.internal;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SinceKotlin
public final class TypeReference implements kotlin.reflect.p {

    @NotNull
    public static final a f = null;

    @NotNull
    private final kotlin.reflect.e a;

    @NotNull
    private final List<KTypeProjection> b;

    @Nullable
    private final kotlin.reflect.p c;
    private final int d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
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
        f = new a(null);
    }

    @SinceKotlin
    public TypeReference(@NotNull kotlin.reflect.e r2, @NotNull List<KTypeProjection> r3, @Nullable kotlin.reflect.p r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "classifier");
        Intrinsics.checkNotNullParameter(r3, "arguments");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public TypeReference(@NotNull kotlin.reflect.e r2, @NotNull List<KTypeProjection> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "classifier");
        Intrinsics.checkNotNullParameter(r3, "arguments");
        this(r2, r3, null, r4 ? 1 : 0);
    }

    public static final /* synthetic */ String e(TypeReference r0, KTypeProjection r1) {
        return r0.h(r1);
    }

    private final String h(KTypeProjection r4) {
        if (r4.b() != null) goto L6;
        return "*";
    L6:
        kotlin.reflect.p r0 = r4.a();
        if ((r0 instanceof TypeReference) == false) goto L9;
        TypeReference r1 = (TypeReference) r0;
    L11:
        if (r1 == null) goto L14;
        String r2 = r1.i(true);
        if (r2 == null) goto L14;
    L15:
        KVariance r5 = r4.b();
        int r6 = b.a[r5.ordinal()];
        if (r6 != 1) goto L18;
        return r2;
    L18:
        if (r6 != 2) goto L20;
        StringBuilder r7 = new StringBuilder();
        String r3 = "in ";
    L25:
        r7.append(r3);
        r7.append(r2);
        return r7.toString();
    L20:
        if (r6 != 3) goto L23;
        r7 = new StringBuilder();
        r3 = "out ";
        goto L25
    L23:
        throw new NoWhenBranchMatchedException();
    L14:
        r2 = String.valueOf(r4.a());
        goto L15
    L9:
        r1 = null;
        goto L11
    }

    private final String i(boolean r12) {
        kotlin.reflect.e r0 = c();
        Class<?> r2 = null;
        if ((r0 instanceof kotlin.reflect.c) == false) goto L5;
        kotlin.reflect.c r1 = (kotlin.reflect.c) r0;
    L6:
        if (r1 == null) goto L8;
        r2 = kotlin.jvm.a.a(r1);
    L8:
        if (r2 != null) goto L11;
        String r13 = c().toString();
    L21:
        String r3 = "";
        if (g().isEmpty() == false) goto L24;
        String r4 = "";
    L26:
        if (b() == false) goto L28;
        r3 = "?";
    L28:
        String r14 = r13 + r4 + r3;
        kotlin.reflect.p r5 = this.c;
        if ((r5 instanceof TypeReference) == false) goto L38;
        String r6 = ((TypeReference) r5).i(true);
        if (Intrinsics.c(r6, r14) == false) goto L34;
        return r14;
    L34:
        if (Intrinsics.c(r6, r14 + '?') == false) goto L37;
        return r14 + '!';
    L37:
        return '(' + r14 + ".." + r6 + ')';
    L38:
        return r14;
    L24:
        r4 = kotlin.collections.r.r0(g(), ", ", "<", ">", 0, null, new TypeReference$asString$args$1(this), 24, null);
        goto L26
    L11:
        if ((this.d & 4) == 0) goto L14;
        r13 = "kotlin.Nothing";
        goto L21
    L14:
        if (r2.isArray() == false) goto L16;
        r13 = j(r2);
        goto L21
    L16:
        if (r12 == true) goto L18;
    L20:
        r13 = r2.getName();
        goto L21
    L18:
        if (r2.isPrimitive() == false) goto L20;
        kotlin.reflect.e r15 = c();
        Intrinsics.f(r15, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
        r13 = kotlin.jvm.a.b((kotlin.reflect.c) r15).getName();
        goto L21
    L5:
        r1 = null;
        goto L6
    }

    private final String j(Class<?> r2) {
        if (Intrinsics.c(r2, boolean[].class) == false) goto L6;
        return "kotlin.BooleanArray";
    L6:
        if (Intrinsics.c(r2, char[].class) == false) goto L9;
        return "kotlin.CharArray";
    L9:
        if (Intrinsics.c(r2, byte[].class) == false) goto L12;
        return "kotlin.ByteArray";
    L12:
        if (Intrinsics.c(r2, short[].class) == false) goto L15;
        return "kotlin.ShortArray";
    L15:
        if (Intrinsics.c(r2, int[].class) == false) goto L18;
        return "kotlin.IntArray";
    L18:
        if (Intrinsics.c(r2, float[].class) == false) goto L21;
        return "kotlin.FloatArray";
    L21:
        if (Intrinsics.c(r2, long[].class) == false) goto L24;
        return "kotlin.LongArray";
    L24:
        if (Intrinsics.c(r2, double[].class) == false) goto L26;
        return "kotlin.DoubleArray";
    L26:
        return "kotlin.Array";
    }

    @Override // kotlin.reflect.p
    public boolean b() {
        if ((this.d & 1) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // kotlin.reflect.p
    @NotNull
    public kotlin.reflect.e c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof TypeReference) == false) goto L13;
        TypeReference r4 = (TypeReference) r3;
        if (Intrinsics.c(c(), r4.c()) == false) goto L13;
        if (Intrinsics.c(g(), r4.g()) == false) goto L13;
        if (Intrinsics.c(this.c, r4.c) == false) goto L13;
        if (this.d != r4.d) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // kotlin.reflect.p
    @NotNull
    public List<KTypeProjection> g() {
        return this.b;
    }

    public int hashCode() {
        return (((c().hashCode() * 31) + g().hashCode()) * 31) + this.d;
    }

    @NotNull
    public String toString() {
        return i(false) + " (Kotlin reflection is not available)";
    }
}
