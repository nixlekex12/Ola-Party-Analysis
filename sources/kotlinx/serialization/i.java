package kotlinx.serialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.p;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.i1;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.k0;
import kotlinx.serialization.internal.r1;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final /* synthetic */ class i {
    private static final c<? extends Object> a(kotlin.reflect.c<Object> r3, List<? extends p> r4, List<? extends c<Object>> r5) {
        if (Intrinsics.c(r3, z.b(Collection.class)) == false) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L16;
        return new kotlinx.serialization.internal.f(r5.get(0));
    L16:
        if (Intrinsics.c(r3, z.b(HashSet.class)) == false) goto L19;
        return new k0(r5.get(0));
    L19:
        if (Intrinsics.c(r3, z.b(Set.class)) == false) goto L21;
        boolean r6 = true;
    L22:
        if (r6 == false) goto L24;
        boolean r7 = true;
    L25:
        if (r7 == false) goto L28;
        return new v0(r5.get(0));
    L28:
        if (Intrinsics.c(r3, z.b(HashMap.class)) == false) goto L31;
        return new i0(r5.get(0), r5.get(1));
    L31:
        if (Intrinsics.c(r3, z.b(Map.class)) == false) goto L33;
        boolean r8 = true;
    L34:
        if (r8 == false) goto L36;
        boolean r9 = true;
    L37:
        if (r9 == false) goto L40;
        return new t0(r5.get(0), r5.get(1));
    L40:
        if (Intrinsics.c(r3, z.b(Map.Entry.class)) == false) goto L43;
        return kotlinx.serialization.builtins.a.j(r5.get(0), r5.get(1));
    L43:
        if (Intrinsics.c(r3, z.b(Pair.class)) == false) goto L46;
        return kotlinx.serialization.builtins.a.l(r5.get(0), r5.get(1));
    L46:
        if (Intrinsics.c(r3, z.b(Triple.class)) == false) goto L49;
        return kotlinx.serialization.builtins.a.o(r5.get(0), r5.get(1), r5.get(2));
    L49:
        if (i1.l(r3) == false) goto L51;
        kotlin.reflect.e r10 = r4.get(0).c();
        Intrinsics.f(r10, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return kotlinx.serialization.builtins.a.a((kotlin.reflect.c) r10, r5.get(0));
    L51:
        return null;
    L36:
        r9 = Intrinsics.c(r3, z.b(LinkedHashMap.class));
        goto L37
    L33:
        r8 = Intrinsics.c(r3, z.b(Map.class));
        goto L34
    L24:
        r7 = Intrinsics.c(r3, z.b(LinkedHashSet.class));
        goto L25
    L21:
        r6 = Intrinsics.c(r3, z.b(Set.class));
        goto L22
    L11:
        r2 = Intrinsics.c(r3, z.b(ArrayList.class));
        goto L13
    L8:
        r1 = Intrinsics.c(r3, z.b(List.class));
        goto L9
    L5:
        r0 = Intrinsics.c(r3, z.b(List.class));
        goto L6
    }

    private static final c<? extends Object> b(kotlin.reflect.c<Object> r1, List<? extends c<Object>> r2) {
        Object[] r3 = r2.toArray(new c[0]);
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        c[] r4 = (c[]) r3;
        return i1.d(r1, (c[]) Arrays.copyOf(r4, r4.length));
    }

    private static final <T> c<T> c(c<T> r0, boolean r1) {
        if (r1 == true) goto L4;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return r0;
    L4:
        return kotlinx.serialization.builtins.a.t(r0);
    }

    @Nullable
    public static final c<? extends Object> d(@NotNull kotlin.reflect.c<Object> r1, @NotNull List<? extends p> r2, @NotNull List<? extends c<Object>> r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "types");
        Intrinsics.checkNotNullParameter(r3, "serializers");
        c<? extends Object> r4 = a(r1, r2, r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return b(r1, r3);
    }

    @NotNull
    public static final c<Object> e(@NotNull kotlinx.serialization.modules.d r1, @NotNull p r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "type");
        c<Object> r3 = f(r1, r2, true);
        if (r3 == null) goto L5;
        return r3;
    L5:
        i1.m(j1.c(r2));
        throw new KotlinNothingValueException();
    }

    private static final c<Object> f(kotlinx.serialization.modules.d r5, p r6, boolean r7) {
        kotlin.reflect.c<Object> r0 = j1.c(r6);
        boolean r1 = r6.b();
        List<KTypeProjection> r2 = r6.g();
        ArrayList r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        p r8 = ((KTypeProjection) r4.next()).a();
        if (r8 == null) goto L9;
        r3.add(r8);
        goto L4
    L9:
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + r6).toString());
    L11:
        if (r3.isEmpty() == false) goto L13;
        c<Object> r9 = SerializersCacheKt.a(r0, r1);
    L21:
        if (r9 == null) goto L24;
        return r9;
    L24:
        if (r3.isEmpty() == false) goto L26;
        c<? extends Object> r10 = kotlinx.serialization.modules.d.c(r5, r0, null, 2, null);
    L33:
        if (r10 != null) goto L35;
        return null;
    L35:
        return c(r10, r1);
    L26:
        List<c<Object>> r11 = h.e(r5, r3, r7);
        if (r11 != null) goto L29;
        return null;
    L29:
        c<? extends Object> r12 = h.a(r0, r3, r11);
        if (r12 != null) goto L32;
        r10 = r5.b(r0, r11);
        goto L33
    L32:
        r10 = r12;
        goto L33
    L13:
        Object r13 = SerializersCacheKt.b(r0, r3, r1);
        if (r7 == false) goto L19;
        if (Result.m832isFailureimpl(r13) == false) goto L20;
        r13 = null;
    L20:
        r9 = (c) r13;
        goto L21
    L19:
        if (Result.m829exceptionOrNullimpl(r13) == null) goto L20;
        return null;
    }

    @InternalSerializationApi
    @Nullable
    public static final <T> c<T> g(@NotNull kotlin.reflect.c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        c<T> r0 = i1.b(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1.b(r1);
    }

    @Nullable
    public static final c<Object> h(@NotNull kotlinx.serialization.modules.d r1, @NotNull p r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "type");
        return f(r1, r2, false);
    }

    @Nullable
    public static final List<c<Object>> i(@NotNull kotlinx.serialization.modules.d r1, @NotNull List<? extends p> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "typeArguments");
        if (r3 == false) goto L8;
        ArrayList r4 = new ArrayList(r.w(r2, 10));
        Iterator<T> r5 = r2.iterator();
    L6:
        if (r5.hasNext() == false) goto L16;
        r4.add(h.b(r1, (p) r5.next()));
    L16:
        return r4;
    L8:
        r4 = new ArrayList(r.w(r2, 10));
        Iterator<T> r6 = r2.iterator();
    L10:
        if (r6.hasNext() == false) goto L16;
        c<Object> r0 = h.d(r1, (p) r6.next());
        if (r0 == null) goto L13;
        r4.add(r0);
        goto L10
    L13:
        return null;
    }
}
