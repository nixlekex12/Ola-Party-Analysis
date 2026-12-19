package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class p implements kotlin.reflect.c<Object>, o {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final Map<Class<? extends kotlin.g<?>>, Integer> c = null;

    @NotNull
    private static final HashMap<String, String> d = null;

    @NotNull
    private static final HashMap<String, String> f = null;

    @NotNull
    private static final HashMap<String, String> g = null;

    @NotNull
    private static final Map<String, String> h = null;

    @NotNull
    private final Class<?> a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a(@NotNull Class<?> r3) {
            Intrinsics.checkNotNullParameter(r3, "jClass");
            String r1 = null;
            if (r3.isAnonymousClass() == false) goto L6;
            return null;
        L6:
            if (r3.isLocalClass() == false) goto L9;
            return null;
        L9:
            if (r3.isArray() == false) goto L17;
            Class<?> r4 = r3.getComponentType();
            if (r4.isPrimitive() == false) goto L15;
            String r5 = (String) p.h().get(r4.getName());
            if (r5 == null) goto L15;
            r1 = r5 + "Array";
        L15:
            if (r1 != null) goto L21;
            return "kotlin.Array";
        L21:
            return r1;
        L17:
            String r2 = (String) p.h().get(r3.getName());
            if (r2 == null) goto L20;
            return r2;
        L20:
            return r3.getCanonicalName();
        }

        @Nullable
        public final String b(@NotNull Class<?> r8) {
            Intrinsics.checkNotNullParameter(r8, "jClass");
            String r2 = null;
            if (r8.isAnonymousClass() == false) goto L6;
        L28:
            return r2;
        L6:
            if (r8.isLocalClass() == false) goto L16;
            String r0 = r8.getSimpleName();
            Method r1 = r8.getEnclosingMethod();
            if (r1 == null) goto L11;
            Intrinsics.checkNotNullExpressionValue(r0, "name");
            String r3 = kotlin.text.h.U0(r0, r1.getName() + '$', null, 2, null);
            if (r3 == null) goto L11;
            return r3;
        L11:
            Constructor<?> r9 = r8.getEnclosingConstructor();
            Intrinsics.checkNotNullExpressionValue(r0, "name");
            if (r9 == null) goto L31;
            return kotlin.text.h.U0(r0, r9.getName() + '$', null, 2, null);
        L31:
            return kotlin.text.h.T0(r0, '$', null, 2, null);
        L16:
            if (r8.isArray() == false) goto L24;
            Class<?> r10 = r8.getComponentType();
            if (r10.isPrimitive() == false) goto L22;
            String r11 = (String) p.j().get(r10.getName());
            if (r11 == null) goto L22;
            r2 = r11 + "Array";
        L22:
            if (r2 != null) goto L28;
            return "Array";
        L24:
            String r4 = (String) p.j().get(r8.getName());
            if (r4 == null) goto L27;
            return r4;
        L27:
            return r8.getSimpleName();
        }

        public final boolean c(@Nullable Object r3, @NotNull Class<?> r4) {
            Intrinsics.checkNotNullParameter(r4, "jClass");
            Map r0 = p.i();
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer r1 = (Integer) r0.get(r4);
            if (r1 == null) goto L7;
            return e0.m(r3, r1.intValue());
        L7:
            if (r4.isPrimitive() == false) goto L10;
            r4 = kotlin.jvm.a.b(kotlin.jvm.a.c(r4));
        L10:
            return r4.isInstance(r3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        b = new a(null);
        int r3 = 0;
        List r0 = kotlin.collections.r.p(new Class[]{Function0.class, Function1.class, Function2.class, kotlin.jvm.functions.n.class, kotlin.jvm.functions.o.class, kotlin.jvm.functions.p.class, kotlin.jvm.functions.q.class, kotlin.jvm.functions.r.class, kotlin.jvm.functions.s.class, kotlin.jvm.functions.t.class, kotlin.jvm.functions.a.class, kotlin.jvm.functions.b.class, kotlin.jvm.functions.c.class, kotlin.jvm.functions.d.class, kotlin.jvm.functions.e.class, kotlin.jvm.functions.f.class, kotlin.jvm.functions.g.class, kotlin.jvm.functions.h.class, kotlin.jvm.functions.i.class, kotlin.jvm.functions.j.class, kotlin.jvm.functions.k.class, kotlin.jvm.functions.l.class, kotlin.jvm.functions.m.class});
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        Object r5 = r1.next();
        int r6 = r3 + 1;
        if (r3 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        r2.add(kotlin.o.a((Class) r5, Integer.valueOf(r3)));
        r3 = r6;
        goto L4
    L9:
        c = j0.t(r2);
        HashMap<String, String> r4 = new HashMap();
        r4.put("boolean", "kotlin.Boolean");
        r4.put("char", "kotlin.Char");
        r4.put("byte", "kotlin.Byte");
        r4.put("short", "kotlin.Short");
        r4.put("int", "kotlin.Int");
        r4.put("float", "kotlin.Float");
        r4.put("long", "kotlin.Long");
        r4.put("double", "kotlin.Double");
        d = r4;
        HashMap<String, String> r7 = new HashMap();
        r7.put("java.lang.Boolean", "kotlin.Boolean");
        r7.put("java.lang.Character", "kotlin.Char");
        r7.put("java.lang.Byte", "kotlin.Byte");
        r7.put("java.lang.Short", "kotlin.Short");
        r7.put("java.lang.Integer", "kotlin.Int");
        r7.put("java.lang.Float", "kotlin.Float");
        r7.put("java.lang.Long", "kotlin.Long");
        r7.put("java.lang.Double", "kotlin.Double");
        f = r7;
        HashMap<String, String> r8 = new HashMap();
        r8.put("java.lang.Object", "kotlin.Any");
        r8.put("java.lang.String", "kotlin.String");
        r8.put("java.lang.CharSequence", "kotlin.CharSequence");
        r8.put("java.lang.Throwable", "kotlin.Throwable");
        r8.put("java.lang.Cloneable", "kotlin.Cloneable");
        r8.put("java.lang.Number", "kotlin.Number");
        r8.put("java.lang.Comparable", "kotlin.Comparable");
        r8.put("java.lang.Enum", "kotlin.Enum");
        r8.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        r8.put("java.lang.Iterable", "kotlin.collections.Iterable");
        r8.put("java.util.Iterator", "kotlin.collections.Iterator");
        r8.put("java.util.Collection", "kotlin.collections.Collection");
        r8.put("java.util.List", "kotlin.collections.List");
        r8.put("java.util.Set", "kotlin.collections.Set");
        r8.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        r8.put("java.util.Map", "kotlin.collections.Map");
        r8.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        r8.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        r8.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        r8.putAll(r4);
        r8.putAll(r7);
        Collection<String> r9 = r4.values();
        Intrinsics.checkNotNullExpressionValue(r9, "primitiveFqNames.values");
        Iterator<T> r10 = r9.iterator();
    L11:
        if (r10.hasNext() == false) goto L13;
        String r11 = (String) r10.next();
        StringBuilder r12 = new StringBuilder();
        r12.append("kotlin.jvm.internal.");
        Intrinsics.checkNotNullExpressionValue(r11, "kotlinName");
        r12.append(kotlin.text.h.W0(r11, '.', null, 2, null));
        r12.append("CompanionObject");
        Pair r13 = kotlin.o.a(r12.toString(), r11 + ".Companion");
        r8.put(r13.getFirst(), r13.getSecond());
        goto L11
    L13:
        Iterator<Map.Entry<Class<? extends kotlin.g<?>>, Integer>> r14 = c.entrySet().iterator();
    L15:
        if (r14.hasNext() == false) goto L17;
        Map.Entry<Class<? extends kotlin.g<?>>, Integer> r15 = r14.next();
        Class<? extends kotlin.g<?>> r16 = r15.getKey();
        int r17 = r15.getValue().intValue();
        r8.put(r16.getName(), "kotlin.Function" + r17);
        goto L15
    L17:
        g = r8;
        LinkedHashMap r18 = new LinkedHashMap(j0.d(r8.size()));
        Iterator r19 = r8.entrySet().iterator();
    L19:
        if (r19.hasNext() == false) goto L21;
        Map.Entry r20 = (Map.Entry) r19.next();
        r18.put(r20.getKey(), kotlin.text.h.W0((String) r20.getValue(), '.', null, 2, null));
        goto L19
    L21:
        h = r18;
    }

    public p(@NotNull Class<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "jClass");
        this.a = r2;
    }

    public static final /* synthetic */ HashMap h() {
        return g;
    }

    public static final /* synthetic */ Map i() {
        return c;
    }

    public static final /* synthetic */ Map j() {
        return h;
    }

    @Override // kotlin.reflect.c
    @Nullable
    public String a() {
        return b.a(e());
    }

    @Override // kotlin.reflect.c
    @SinceKotlin
    public boolean d(@Nullable Object r3) {
        return b.c(r3, e());
    }

    @Override // kotlin.jvm.internal.o
    @NotNull
    public Class<?> e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof p) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(kotlin.jvm.a.b(this), kotlin.jvm.a.b((kotlin.reflect.c) r2)) == false) goto L7;
        return true;
    }

    @Override // kotlin.reflect.c
    @Nullable
    public String f() {
        return b.b(e());
    }

    public int hashCode() {
        return kotlin.jvm.a.b(this).hashCode();
    }

    @NotNull
    public String toString() {
        return e().toString() + " (Kotlin reflection is not available)";
    }
}
