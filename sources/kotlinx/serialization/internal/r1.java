package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class r1 {

    @NotNull
    private static final Map<kotlin.reflect.c<? extends Object>, kotlinx.serialization.c<? extends Object>> a = null;

    static {
        a = kotlin.collections.j0.k(new Pair[]{kotlin.o.a(kotlin.jvm.internal.z.b(String.class), kotlinx.serialization.builtins.a.H(kotlin.jvm.internal.d0.a)), kotlin.o.a(kotlin.jvm.internal.z.b(Character.TYPE), kotlinx.serialization.builtins.a.B(kotlin.jvm.internal.n.a)), kotlin.o.a(kotlin.jvm.internal.z.b(char[].class), kotlinx.serialization.builtins.a.d()), kotlin.o.a(kotlin.jvm.internal.z.b(Double.TYPE), kotlinx.serialization.builtins.a.C(kotlin.jvm.internal.r.a)), kotlin.o.a(kotlin.jvm.internal.z.b(double[].class), kotlinx.serialization.builtins.a.e()), kotlin.o.a(kotlin.jvm.internal.z.b(Float.TYPE), kotlinx.serialization.builtins.a.D(kotlin.jvm.internal.s.a)), kotlin.o.a(kotlin.jvm.internal.z.b(float[].class), kotlinx.serialization.builtins.a.f()), kotlin.o.a(kotlin.jvm.internal.z.b(Long.TYPE), kotlinx.serialization.builtins.a.F(kotlin.jvm.internal.x.a)), kotlin.o.a(kotlin.jvm.internal.z.b(long[].class), kotlinx.serialization.builtins.a.i()), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.t.class), kotlinx.serialization.builtins.a.w(kotlin.t.b)), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.u.class), kotlinx.serialization.builtins.a.r()), kotlin.o.a(kotlin.jvm.internal.z.b(Integer.TYPE), kotlinx.serialization.builtins.a.E(kotlin.jvm.internal.v.a)), kotlin.o.a(kotlin.jvm.internal.z.b(int[].class), kotlinx.serialization.builtins.a.g()), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.r.class), kotlinx.serialization.builtins.a.v(kotlin.r.b)), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.s.class), kotlinx.serialization.builtins.a.q()), kotlin.o.a(kotlin.jvm.internal.z.b(Short.TYPE), kotlinx.serialization.builtins.a.G(kotlin.jvm.internal.b0.a)), kotlin.o.a(kotlin.jvm.internal.z.b(short[].class), kotlinx.serialization.builtins.a.n()), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.w.class), kotlinx.serialization.builtins.a.x(kotlin.w.b)), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.x.class), kotlinx.serialization.builtins.a.s()), kotlin.o.a(kotlin.jvm.internal.z.b(Byte.TYPE), kotlinx.serialization.builtins.a.A(kotlin.jvm.internal.m.a)), kotlin.o.a(kotlin.jvm.internal.z.b(byte[].class), kotlinx.serialization.builtins.a.c()), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.p.class), kotlinx.serialization.builtins.a.u(kotlin.p.b)), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.q.class), kotlinx.serialization.builtins.a.p()), kotlin.o.a(kotlin.jvm.internal.z.b(Boolean.TYPE), kotlinx.serialization.builtins.a.z(kotlin.jvm.internal.l.a)), kotlin.o.a(kotlin.jvm.internal.z.b(boolean[].class), kotlinx.serialization.builtins.a.b()), kotlin.o.a(kotlin.jvm.internal.z.b(Unit.class), kotlinx.serialization.builtins.a.y(Unit.a)), kotlin.o.a(kotlin.jvm.internal.z.b(kotlin.time.a.class), kotlinx.serialization.builtins.a.I(kotlin.time.a.b))});
    }

    @NotNull
    public static final kotlinx.serialization.descriptors.f a(@NotNull String r1, @NotNull kotlinx.serialization.descriptors.e r2) {
        Intrinsics.checkNotNullParameter(r1, "serialName");
        Intrinsics.checkNotNullParameter(r2, "kind");
        d(r1);
        return new q1(r1, r2);
    }

    @Nullable
    public static final <T> kotlinx.serialization.c<T> b(@NotNull kotlin.reflect.c<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return (kotlinx.serialization.c) a.get(r1);
    }

    private static final String c(String r4) {
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        StringBuilder r1 = new StringBuilder();
        char r2 = r4.charAt(0);
        if (Character.isLowerCase(r2) == false) goto L10;
        String r3 = CharsKt.g(r2);
    L11:
        r1.append(r3);
        String r5 = r4.substring(1);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).substring(startIndex)");
        r1.append(r5);
        return r1.toString();
    L10:
        r3 = String.valueOf(r2);
        goto L11
    L13:
        return r4;
    L5:
        r0 = false;
        goto L6
    }

    private static final void d(String r4) {
        Iterator<kotlin.reflect.c<? extends Object>> r0 = a.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        String r1 = r0.next().f();
        Intrinsics.e(r1);
        String r2 = c(r1);
        if (kotlin.text.h.z(r4, "kotlin." + r2, true) == true) goto L11;
        if (kotlin.text.h.z(r4, r2, true) == false) goto L4;
    L11:
        throw new IllegalArgumentException(kotlin.text.h.f("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + r4 + " there already exist " + c(r2) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
    }
}
