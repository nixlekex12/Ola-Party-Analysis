package kshark;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class HeapObject {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final Map<String, PrimitiveType> b = null;

    @NotNull
    private static final Set<String> c = null;

    @Metadata
    public static final class HeapClass extends HeapObject {

        @NotNull
        private final HprofHeapGraph d;

        @NotNull
        private final kshark.internal.h.a e;
        private final long f;
        private final int g;

        @Nullable
        private Sequence<HeapClass> h;

        public HeapClass(@NotNull HprofHeapGraph r2, @NotNull kshark.internal.h.a r3, long r4, int r6) {
            Intrinsics.checkNotNullParameter(r2, "hprofGraph");
            Intrinsics.checkNotNullParameter(r3, "indexedObject");
            super(null);
            this.d = r2;
            this.e = r3;
            this.f = r4;
            this.g = r6;
        }

        public static final /* synthetic */ HprofHeapGraph j(HeapClass r0) {
            return r0.d;
        }

        @Override // kshark.HeapObject
        @NotNull
        public i f() {
            return this.d;
        }

        @Override // kshark.HeapObject
        public long g() {
            return this.f;
        }

        @Override // kshark.HeapObject
        public int h() {
            return (int) this.e.b();
        }

        @Override // kshark.HeapObject
        public /* bridge */ /* synthetic */ m.a.AbstractC2811a i() {
            return u();
        }

        @Nullable
        public final h k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "fieldName");
            return x(r2);
        }

        @NotNull
        public final Sequence<HeapClass> l() {
            if (this.h != null) goto L5;
            this.h = kotlin.sequences.k.h(this, HeapObject$HeapClass$classHierarchy$1.INSTANCE);
        L5:
            Sequence<HeapClass> r0 = this.h;
            Intrinsics.e(r0);
            return r0;
        }

        @NotNull
        public final Sequence<HeapInstance> m() {
            return kotlin.sequences.k.o(this.d.d(), new HeapObject$HeapClass$directInstances$1(this));
        }

        public final boolean n() {
            return this.d.p(this.e);
        }

        public final int o() {
            return this.e.d();
        }

        @NotNull
        public final String p() {
            return this.d.u(g());
        }

        @NotNull
        public final String q() {
            return a.a(HeapObject.a, p());
        }

        @Nullable
        public final HeapClass r() {
            if (this.e.e() != 0) goto L7;
            return null;
        L7:
            return (HeapClass) this.d.j(this.e.e());
        }

        @NotNull
        public final String s(@NotNull m.a.AbstractC2811a.C2812a.C2813a r4) {
            Intrinsics.checkNotNullParameter(r4, "fieldRecord");
            return this.d.w(g(), r4);
        }

        public final int t() {
            Iterator<T> r0 = v().iterator();
            int r1 = 0;
        L4:
            if (r0.hasNext() == false) goto L10;
            m.a.AbstractC2811a.C2812a.C2813a r2 = (m.a.AbstractC2811a.C2812a.C2813a) r0.next();
            if (r2.b() != 2) goto L8;
            int r3 = this.d.e();
        L9:
            r1 = r1 + r3;
            goto L4
        L8:
            r3 = ((Number) j0.i(PrimitiveType.Companion.a(), Integer.valueOf(r2.b()))).intValue();
            goto L9
        L10:
            return r1;
        }

        @NotNull
        public String toString() {
            return "class " + p();
        }

        @NotNull
        public m.a.AbstractC2811a.C2812a u() {
            return this.d.K(g(), this.e);
        }

        @NotNull
        public final List<m.a.AbstractC2811a.C2812a.C2813a> v() {
            return this.d.n(this.e);
        }

        @NotNull
        public final List<m.a.AbstractC2811a.C2812a.b> w() {
            return this.d.s(this.e);
        }

        @Nullable
        public final h x(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "fieldName");
            Iterator<m.a.AbstractC2811a.C2812a.b> r0 = w().iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            m.a.AbstractC2811a.C2812a.b r1 = r0.next();
            if (Intrinsics.c(this.d.b0(g(), r1), r6) == false) goto L4;
            return new h(this, r6, new j(this.d, r1.b()));
        L9:
            return null;
        }

        @NotNull
        public final Sequence<h> y() {
            return kotlin.sequences.k.x(kotlin.collections.r.W(w()), new HeapObject$HeapClass$readStaticFields$1(this));
        }

        public final boolean z(@NotNull HeapClass r9) {
            Intrinsics.checkNotNullParameter(r9, "superclass");
            if (r9.g() == g()) goto L16;
            Iterator<HeapClass> r0 = l().iterator();
        L6:
            if (r0.hasNext() == false) goto L13;
            if (r0.next().g() != r9.g()) goto L10;
            boolean r1 = true;
        L11:
            if (r1 == false) goto L6;
            boolean r10 = true;
        L14:
            if (r10 == false) goto L16;
            return true;
        L10:
            r1 = false;
            goto L11
        L13:
            r10 = false;
        L16:
            return false;
        }
    }

    @Metadata
    public static final class HeapInstance extends HeapObject {

        @NotNull
        private final HprofHeapGraph d;

        @NotNull
        private final kshark.internal.h.b e;
        private final long f;
        private final int g;

        public HeapInstance(@NotNull HprofHeapGraph r2, @NotNull kshark.internal.h.b r3, long r4, int r6) {
            Intrinsics.checkNotNullParameter(r2, "hprofGraph");
            Intrinsics.checkNotNullParameter(r3, "indexedObject");
            super(null);
            this.d = r2;
            this.e = r3;
            this.f = r4;
            this.g = r6;
        }

        private static final kshark.internal.g A(kotlin.j<kshark.internal.g> r0) {
            return r0.getValue();
        }

        public static final /* synthetic */ HprofHeapGraph j(HeapInstance r0) {
            return r0.d;
        }

        public static final /* synthetic */ kshark.internal.g k(kotlin.j r0) {
            return A(r0);
        }

        @NotNull
        public m.a.AbstractC2811a.b B() {
            return this.d.O(g(), this.e);
        }

        @Override // kshark.HeapObject
        @NotNull
        public i f() {
            return this.d;
        }

        @Override // kshark.HeapObject
        public long g() {
            return this.f;
        }

        @Override // kshark.HeapObject
        public int h() {
            return (int) this.e.b();
        }

        @Override // kshark.HeapObject
        public /* bridge */ /* synthetic */ m.a.AbstractC2811a i() {
            return B();
        }

        @Nullable
        public final h l(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "declaringClassName");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            return x(r2, r3);
        }

        @Nullable
        public final h m(@NotNull kotlin.reflect.c<? extends Object> r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "declaringClass");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            return y(r2, r3);
        }

        public final int n() {
            return p().o();
        }

        @NotNull
        public final kshark.internal.h.b o() {
            return this.e;
        }

        @NotNull
        public final HeapClass p() {
            return (HeapClass) this.d.j(this.e.c());
        }

        public final long q() {
            return this.e.c();
        }

        @NotNull
        public final String r() {
            return this.d.u(this.e.c());
        }

        @NotNull
        public final String s() {
            return a.a(HeapObject.a, r());
        }

        public final boolean t(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "className");
            Iterator<HeapClass> r0 = p().l().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            if (Intrinsics.c(r0.next().p(), r3) == false) goto L4;
            return true;
        L8:
            return false;
        }

        @NotNull
        public String toString() {
            return "instance @" + g() + " of " + r();
        }

        public final boolean u(@NotNull HeapClass r9) {
            Intrinsics.checkNotNullParameter(r9, "expectedClass");
            Iterator<HeapClass> r0 = p().l().iterator();
        L3:
            boolean r3 = false;
            if (r0.hasNext() == false) goto L10;
            if (r0.next().g() != r9.g()) goto L8;
            r3 = true;
        L8:
            if (r3 == false) goto L3;
            return true;
        L10:
            return false;
        }

        public final boolean v() {
            return HeapObject.a().contains(r());
        }

        @Nullable
        public final String w() {
            Integer r2 = null;
            if (Intrinsics.c(r(), "java.lang.String") == true) goto L5;
            return null;
        L5:
            h r0 = l("java.lang.String", "count");
            if (r0 == null) goto L10;
            j r1 = r0.c();
            if (r1 == null) goto L10;
            Integer r3 = r1.b();
        L11:
            if (r3 != null) goto L14;
        L17:
            h r4 = l("java.lang.String", "value");
            Intrinsics.e(r4);
            HeapObject r5 = r4.c().e();
            Intrinsics.e(r5);
            m.a.AbstractC2811a r6 = r5.i();
            if ((r6 instanceof m.a.AbstractC2811a.d.c) == false) goto L35;
            h r7 = l("java.lang.String", "offset");
            if (r7 == null) goto L24;
            j r8 = r7.c();
            if (r8 == null) goto L24;
            r2 = r8.b();
        L24:
            if (r3 == null) goto L31;
            if (r2 == null) goto L31;
            m.a.AbstractC2811a.d.c r9 = (m.a.AbstractC2811a.d.c) r6;
            if ((r2.intValue() + r3.intValue()) <= r9.a().length) goto L29;
            int r10 = r9.a().length;
        L30:
            char[] r11 = kotlin.collections.j.l(r9.a(), r2.intValue(), r10);
        L33:
            return new String(r11);
        L29:
            r10 = r3.intValue() + r2.intValue();
        L31:
            r11 = ((m.a.AbstractC2811a.d.c) r6).a();
            goto L33
        L35:
            if ((r6 instanceof m.a.AbstractC2811a.d.b) == false) goto L38;
            byte[] r12 = ((m.a.AbstractC2811a.d.b) r6).a();
            Charset r13 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(r13, "forName(\"UTF-8\")");
            return new String(r12, r13);
        L38:
            StringBuilder r14 = new StringBuilder();
            r14.append("'value' field ");
            h r15 = l("java.lang.String", "value");
            Intrinsics.e(r15);
            r14.append(r15.c());
            r14.append(" was expected to be either a char or byte array in string instance with id ");
            r14.append(g());
            throw new UnsupportedOperationException(r14.toString());
        L14:
            if (r3.intValue() != 0) goto L17;
            return "";
        L10:
            r3 = null;
            goto L11
        }

        @Nullable
        public final h x(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "declaringClassName");
            Intrinsics.checkNotNullParameter(r6, "fieldName");
            Iterator<h> r0 = z().iterator();
        L4:
            if (r0.hasNext() == false) goto L13;
            h r1 = r0.next();
            h r2 = r1;
            if (Intrinsics.c(r2.a().p(), r5) == true) goto L8;
        L10:
            boolean r3 = false;
        L11:
            if (r3 == false) goto L4;
        L15:
            return r1;
        L8:
            if (Intrinsics.c(r2.b(), r6) == false) goto L10;
            r3 = true;
            goto L11
        L13:
            r1 = null;
            goto L15
        }

        @Nullable
        public final h y(@NotNull kotlin.reflect.c<? extends Object> r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "declaringClass");
            Intrinsics.checkNotNullParameter(r3, "fieldName");
            String r4 = kotlin.jvm.a.a(r2).getName();
            Intrinsics.checkNotNullExpressionValue(r4, "declaringClass.java.name");
            return x(r4, r3);
        }

        @NotNull
        public final Sequence<h> z() {
            final kotlin.j r0 = kotlin.k.b(new HeapObject$HeapInstance$readFields$fieldReader$2(this));
            return kotlin.sequences.k.f(kotlin.sequences.k.x(p().l(), new HeapObject$HeapInstance$readFields$1(this, r0)));
        }
    }

    @Metadata
    public static final class HeapObjectArray extends HeapObject {

        @NotNull
        private final HprofHeapGraph d;

        @NotNull
        private final kshark.internal.h.c e;
        private final long f;
        private final int g;

        public HeapObjectArray(@NotNull HprofHeapGraph r2, @NotNull kshark.internal.h.c r3, long r4, int r6) {
            Intrinsics.checkNotNullParameter(r2, "hprofGraph");
            Intrinsics.checkNotNullParameter(r3, "indexedObject");
            super(null);
            this.d = r2;
            this.e = r3;
            this.f = r4;
            this.g = r6;
        }

        public static final /* synthetic */ HprofHeapGraph j(HeapObjectArray r0) {
            return r0.d;
        }

        @Override // kshark.HeapObject
        @NotNull
        public i f() {
            return this.d;
        }

        @Override // kshark.HeapObject
        public long g() {
            return this.f;
        }

        @Override // kshark.HeapObject
        public int h() {
            return (int) this.e.b();
        }

        @Override // kshark.HeapObject
        public /* bridge */ /* synthetic */ m.a.AbstractC2811a i() {
            return o();
        }

        @NotNull
        public final String k() {
            return this.d.u(this.e.c());
        }

        @NotNull
        public final kshark.internal.h.c l() {
            return this.e;
        }

        public final int m() {
            return this.d.Q(g(), this.e);
        }

        @NotNull
        public final Sequence<j> n() {
            return kotlin.sequences.k.x(kotlin.collections.j.v(o().a()), new HeapObject$HeapObjectArray$readElements$1(this));
        }

        @NotNull
        public m.a.AbstractC2811a.c o() {
            return this.d.R(g(), this.e);
        }

        @NotNull
        public String toString() {
            return "object array @" + g() + " of " + k();
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0, String r1) {
            return r0.b(r1);
        }

        private final String b(String r7) {
            int r0 = kotlin.text.h.m0(r7, '.', 0, false, 6, null);
            if (r0 == (-1)) goto L7;
            String r8 = r7.substring(r0 + 1);
            Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
            return r8;
        L7:
            return r7;
        }
    }

    @Metadata
    public static final class b extends HeapObject {

        @NotNull
        private final HprofHeapGraph d;

        @NotNull
        private final kshark.internal.h.d e;
        private final long f;
        private final int g;

        public b(@NotNull HprofHeapGraph r2, @NotNull kshark.internal.h.d r3, long r4, int r6) {
            Intrinsics.checkNotNullParameter(r2, "hprofGraph");
            Intrinsics.checkNotNullParameter(r3, "indexedObject");
            super(null);
            this.d = r2;
            this.e = r3;
            this.f = r4;
            this.g = r6;
        }

        @Override // kshark.HeapObject
        @NotNull
        public i f() {
            return this.d;
        }

        @Override // kshark.HeapObject
        public long g() {
            return this.f;
        }

        @Override // kshark.HeapObject
        public int h() {
            return (int) this.e.b();
        }

        @Override // kshark.HeapObject
        public /* bridge */ /* synthetic */ m.a.AbstractC2811a i() {
            return m();
        }

        @NotNull
        public final String j() {
            StringBuilder r0 = new StringBuilder();
            String r1 = k().name();
            Locale r2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(r2, "US");
            String r3 = r1.toLowerCase(r2);
            Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(locale)");
            r0.append(r3);
            r0.append("[]");
            return r0.toString();
        }

        @NotNull
        public final PrimitiveType k() {
            return this.e.c();
        }

        public final int l() {
            return this.d.W(g(), this.e);
        }

        @NotNull
        public m.a.AbstractC2811a.d m() {
            return this.d.a0(g(), this.e);
        }

        @NotNull
        public String toString() {
            return "primitive array @" + g() + " of " + j();
        }
    }

    static {
        a = new a(null);
        PrimitiveType[] r0 = PrimitiveType.values();
        ArrayList r1 = new ArrayList(r0.length);
        int r2 = r0.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        PrimitiveType r5 = r0[r4];
        StringBuilder r6 = new StringBuilder();
        String r7 = r5.name();
        Locale r8 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r8, "US");
        String r9 = r7.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(locale)");
        r6.append(r9);
        r6.append("[]");
        r1.add(kotlin.o.a(r6.toString(), r5));
        r4 = r4 + 1;
        goto L3
    L5:
        b = j0.t(r1);
        String r3 = Boolean.class.getName();
        Intrinsics.checkNotNullExpressionValue(r3, "Boolean::class.javaObjectType.name");
        String r10 = Character.class.getName();
        Intrinsics.checkNotNullExpressionValue(r10, "Char::class.javaObjectType.name");
        String r11 = Float.class.getName();
        Intrinsics.checkNotNullExpressionValue(r11, "Float::class.javaObjectType.name");
        String r12 = Double.class.getName();
        Intrinsics.checkNotNullExpressionValue(r12, "Double::class.javaObjectType.name");
        String r13 = Byte.class.getName();
        Intrinsics.checkNotNullExpressionValue(r13, "Byte::class.javaObjectType.name");
        String r14 = Short.class.getName();
        Intrinsics.checkNotNullExpressionValue(r14, "Short::class.javaObjectType.name");
        String r15 = Integer.class.getName();
        Intrinsics.checkNotNullExpressionValue(r15, "Int::class.javaObjectType.name");
        String r16 = Long.class.getName();
        Intrinsics.checkNotNullExpressionValue(r16, "Long::class.javaObjectType.name");
        c = s0.h(new String[]{r3, r10, r11, r12, r13, r14, r15, r16});
    }

    private HeapObject() {
    }

    public /* synthetic */ HeapObject(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ Set a() {
        return c;
    }

    @Nullable
    public final HeapClass b() {
        if ((this instanceof HeapClass) == true) goto L7;
        return null;
    L7:
        return (HeapClass) this;
    }

    @Nullable
    public final HeapInstance c() {
        if ((this instanceof HeapInstance) == true) goto L7;
        return null;
    L7:
        return (HeapInstance) this;
    }

    @Nullable
    public final HeapObjectArray d() {
        if ((this instanceof HeapObjectArray) == true) goto L7;
        return null;
    L7:
        return (HeapObjectArray) this;
    }

    @Nullable
    public final b e() {
        if ((this instanceof b) == true) goto L7;
        return null;
    L7:
        return (b) this;
    }

    @NotNull
    public abstract i f();

    public abstract long g();

    public abstract int h();

    @NotNull
    public abstract m.a.AbstractC2811a i();
}
