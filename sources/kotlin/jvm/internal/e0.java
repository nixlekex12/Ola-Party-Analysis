package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
public class e0 {
    public e0() {
    }

    public static Collection a(Object r1) {
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == false) goto L8;
        if ((r1 instanceof kotlin.jvm.internal.markers.b) == true) goto L8;
        r(r1, "kotlin.collections.MutableCollection");
    L8:
        return g(r1);
    }

    public static Iterable b(Object r1) {
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == false) goto L8;
        if ((r1 instanceof kotlin.jvm.internal.markers.c) == true) goto L8;
        r(r1, "kotlin.collections.MutableIterable");
    L8:
        return h(r1);
    }

    public static List c(Object r1) {
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == false) goto L8;
        if ((r1 instanceof kotlin.jvm.internal.markers.d) == true) goto L8;
        r(r1, "kotlin.collections.MutableList");
    L8:
        return i(r1);
    }

    public static Map d(Object r1) {
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == false) goto L8;
        if ((r1 instanceof kotlin.jvm.internal.markers.e) == true) goto L8;
        r(r1, "kotlin.collections.MutableMap");
    L8:
        return j(r1);
    }

    public static Set e(Object r1) {
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == false) goto L8;
        if ((r1 instanceof kotlin.jvm.internal.markers.f) == true) goto L8;
        r(r1, "kotlin.collections.MutableSet");
    L8:
        return k(r1);
    }

    public static Object f(Object r2, int r3) {
        if (r2 != null) goto L4;
    L6:
        return r2;
    L4:
        if (m(r2, r3) == true) goto L6;
        r(r2, "kotlin.jvm.functions.Function" + r3);
        goto L6
    }

    public static Collection g(Object r0) {
        return (Collection) r0;
    L4:
        e = move-exception;
        throw q(e);
    }

    public static Iterable h(Object r0) {
        return (Iterable) r0;
    L4:
        e = move-exception;
        throw q(e);
    }

    public static List i(Object r0) {
        return (List) r0;
    L4:
        e = move-exception;
        throw q(e);
    }

    public static Map j(Object r0) {
        return (Map) r0;
    L4:
        e = move-exception;
        throw q(e);
    }

    public static Set k(Object r0) {
        return (Set) r0;
    L4:
        e = move-exception;
        throw q(e);
    }

    public static int l(Object r1) {
        if ((r1 instanceof t) == false) goto L7;
        return ((t) r1).getArity();
    L7:
        if ((r1 instanceof Function0) == false) goto L11;
        return 0;
    L11:
        if ((r1 instanceof Function1) == false) goto L15;
        return 1;
    L15:
        if ((r1 instanceof Function2) == false) goto L19;
        return 2;
    L19:
        if ((r1 instanceof kotlin.jvm.functions.n) == false) goto L23;
        return 3;
    L23:
        if ((r1 instanceof kotlin.jvm.functions.o) == false) goto L27;
        return 4;
    L27:
        if ((r1 instanceof kotlin.jvm.functions.p) == false) goto L31;
        return 5;
    L31:
        if ((r1 instanceof kotlin.jvm.functions.q) == false) goto L35;
        return 6;
    L35:
        if ((r1 instanceof kotlin.jvm.functions.r) == false) goto L39;
        return 7;
    L39:
        if ((r1 instanceof kotlin.jvm.functions.s) == false) goto L43;
        return 8;
    L43:
        if ((r1 instanceof kotlin.jvm.functions.t) == false) goto L47;
        return 9;
    L47:
        if ((r1 instanceof kotlin.jvm.functions.a) == false) goto L51;
        return 10;
    L51:
        if ((r1 instanceof kotlin.jvm.functions.b) == false) goto L55;
        return 11;
    L55:
        if ((r1 instanceof kotlin.jvm.functions.c) == false) goto L59;
        return 12;
    L59:
        if ((r1 instanceof kotlin.jvm.functions.d) == false) goto L63;
        return 13;
    L63:
        if ((r1 instanceof kotlin.jvm.functions.e) == false) goto L67;
        return 14;
    L67:
        if ((r1 instanceof kotlin.jvm.functions.f) == false) goto L71;
        return 15;
    L71:
        if ((r1 instanceof kotlin.jvm.functions.g) == false) goto L75;
        return 16;
    L75:
        if ((r1 instanceof kotlin.jvm.functions.h) == false) goto L79;
        return 17;
    L79:
        if ((r1 instanceof kotlin.jvm.functions.i) == false) goto L83;
        return 18;
    L83:
        if ((r1 instanceof kotlin.jvm.functions.j) == false) goto L87;
        return 19;
    L87:
        if ((r1 instanceof kotlin.jvm.functions.k) == false) goto L91;
        return 20;
    L91:
        if ((r1 instanceof kotlin.jvm.functions.l) == false) goto L95;
        return 21;
    L95:
        if ((r1 instanceof kotlin.jvm.functions.m) == false) goto L98;
        return 22;
    L98:
        return -1;
    }

    public static boolean m(Object r1, int r2) {
        if ((r1 instanceof kotlin.g) == true) goto L5;
    L7:
        return false;
    L5:
        if (l(r1) != r2) goto L7;
        return true;
    }

    public static boolean n(Object r1) {
        if ((r1 instanceof List) == true) goto L5;
    L9:
        return false;
    L5:
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == true) goto L7;
    L8:
        return true;
    L7:
        if ((r1 instanceof kotlin.jvm.internal.markers.d) == false) goto L9;
        goto L8
    }

    public static boolean o(Object r1) {
        if ((r1 instanceof Map) == true) goto L5;
    L9:
        return false;
    L5:
        if ((r1 instanceof kotlin.jvm.internal.markers.a) == true) goto L7;
    L8:
        return true;
    L7:
        if ((r1 instanceof kotlin.jvm.internal.markers.e) == false) goto L9;
        goto L8
    }

    private static <T extends Throwable> T p(T r1) {
        return (T) Intrinsics.n(r1, e0.class.getName());
    }

    public static ClassCastException q(ClassCastException r0) {
        throw ((ClassCastException) p(r0));
    }

    public static void r(Object r1, String r2) {
        if (r1 != null) goto L4;
        String r3 = "null";
    L5:
        s(r3 + " cannot be cast to " + r2);
        return;
    L4:
        r3 = r1.getClass().getName();
        goto L5
    }

    public static void s(String r1) {
        throw q(new ClassCastException(r1));
    }
}
