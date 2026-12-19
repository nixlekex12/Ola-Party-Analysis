package kshark;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.sequences.Sequence;
import kshark.internal.HprofInMemoryIndex;
import kshark.internal.LruCache;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HprofHeapGraph implements kshark.a {

    @NotNull
    public static final a i = null;
    private static int j;

    @NotNull
    private final k a;

    @NotNull
    private final v b;

    @NotNull
    private final HprofInMemoryIndex c;

    @NotNull
    private final f d;

    @NotNull
    private final LruCache<Long, m.a.AbstractC2811a> f;

    @Nullable
    private final HeapObject.HeapClass g;

    @NotNull
    private Map<Long, m.a.AbstractC2811a.C2812a> h;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kshark.a a(@NotNull File r2, @Nullable u r3, @NotNull Set<? extends HprofRecordTag> r4) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            Intrinsics.checkNotNullParameter(r4, "indexedGcRootTypes");
            return b(new c(r2), r3, r4);
        }

        @NotNull
        public final kshark.a b(@NotNull b r4, @Nullable u r5, @NotNull Set<? extends HprofRecordTag> r6) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            Intrinsics.checkNotNullParameter(r6, "indexedGcRootTypes");
            BufferedSource r0 = r4.b();
            k r1 = k.e.a(r0);     // Catch: Throwable -> L6
            kotlin.io.b.a(r0, null);
            return l.d.a(r4, r1, r5, r6).a();
        L6:
            th = move-exception;
            throw th;     // Catch: Throwable -> L8
        L8:
            th = move-exception;
            kotlin.io.b.a(r0, th);
            throw th;
        }
    }

    static {
        i = new a(null);
        j = 3000;
    }

    public HprofHeapGraph(@NotNull k r2, @NotNull v r3, @NotNull HprofInMemoryIndex r4) {
        Intrinsics.checkNotNullParameter(r2, "header");
        Intrinsics.checkNotNullParameter(r3, "reader");
        Intrinsics.checkNotNullParameter(r4, "index");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new f();
        this.f = new LruCache(j);
        this.g = b("java.lang.Object");
        this.h = new LinkedHashMap();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <T extends m.a.AbstractC2811a> T V(long r8, kshark.internal.h r10, final Function1<? super n, ? extends T> r11) {
        T r0 = (T) this.f.b(Long.valueOf(r8));
        if (r0 == null) goto L5;
        return r0;
    L5:
        T r12 = (T) this.b.a(r10.a(), r10.b(), new HprofHeapGraph$readObjectRecord$1(r11));
        this.f.e(Long.valueOf(r8), r12);
        return r12;
    }

    private final HeapObject c0(int r8, kshark.internal.h r9, long r10) {
        if ((r9 instanceof kshark.internal.h.a) == false) goto L6;
        return new HeapObject.HeapClass(this, (kshark.internal.h.a) r9, r10, r8);
    L6:
        if ((r9 instanceof kshark.internal.h.b) == false) goto L9;
        return new HeapObject.HeapInstance(this, (kshark.internal.h.b) r9, r10, r8);
    L9:
        if ((r9 instanceof kshark.internal.h.c) == false) goto L12;
        return new HeapObject.HeapObjectArray(this, (kshark.internal.h.c) r9, r10, r8);
    L12:
        if ((r9 instanceof kshark.internal.h.d) == false) goto L16;
        return new HeapObject.b(this, (kshark.internal.h.d) r9, r10, r8);
    L16:
        throw new NoWhenBranchMatchedException();
    }

    public static final /* synthetic */ HeapObject m(HprofHeapGraph r0, int r1, kshark.internal.h r2, long r3) {
        return r0.c0(r1, r2, r3);
    }

    public int B() {
        return this.c.j();
    }

    public int C() {
        return this.c.m();
    }

    @NotNull
    public final m.a.AbstractC2811a.C2812a K(long r3, @NotNull kshark.internal.h.a r5) {
        Intrinsics.checkNotNullParameter(r5, "indexedObject");
        m.a.AbstractC2811a.C2812a r0 = this.h.get(Long.valueOf(r3));
        if (r0 != null) goto L6;
        m.a.AbstractC2811a.C2812a r1 = (m.a.AbstractC2811a.C2812a) V(r3, r5, HprofHeapGraph$readClassDumpRecord$1.INSTANCE);
        Long r4 = Long.valueOf(r3);
        this.h.put(r4, r1);
        return r1;
    L6:
        return r0;
    }

    @NotNull
    public final m.a.AbstractC2811a.b O(long r2, @NotNull kshark.internal.h.b r4) {
        Intrinsics.checkNotNullParameter(r4, "indexedObject");
        return (m.a.AbstractC2811a.b) V(r2, r4, HprofHeapGraph$readInstanceDumpRecord$1.INSTANCE);
    }

    public final int Q(long r9, @NotNull kshark.internal.h.c r11) {
        Intrinsics.checkNotNullParameter(r11, "indexedObject");
        m.a.AbstractC2811a.c r10 = (m.a.AbstractC2811a.c) this.f.b(Long.valueOf(r9));
        if (r10 == null) goto L7;
        int r12 = r10.a().length;
    L6:
        return r12 * e();
    L7:
        long r13 = r11.a() + ((long) e());
        PrimitiveType r14 = PrimitiveType.INT;
        r12 = ((Number) this.b.a(r13 + ((long) r14.getByteSize()), r14.getByteSize(), HprofHeapGraph$readObjectArrayByteSize$thinRecordSize$1.INSTANCE)).intValue();
        goto L6
    }

    @NotNull
    public final m.a.AbstractC2811a.c R(long r2, @NotNull kshark.internal.h.c r4) {
        Intrinsics.checkNotNullParameter(r4, "indexedObject");
        return (m.a.AbstractC2811a.c) V(r2, r4, HprofHeapGraph$readObjectArrayDumpRecord$1.INSTANCE);
    }

    public final int W(long r10, @NotNull kshark.internal.h.d r12) {
        Intrinsics.checkNotNullParameter(r12, "indexedObject");
        m.a.AbstractC2811a.d r11 = (m.a.AbstractC2811a.d) this.f.b(Long.valueOf(r10));
        if (r11 != null) goto L5;
        long r13 = r12.a() + ((long) e());
        PrimitiveType r0 = PrimitiveType.INT;
        return ((Number) this.b.a(r13 + ((long) r0.getByteSize()), r0.getByteSize(), HprofHeapGraph$readPrimitiveArrayByteSize$size$1.INSTANCE)).intValue() * r12.c().getByteSize();
    L5:
        if ((r11 instanceof m.a.AbstractC2811a.d.C2814a) == false) goto L9;
        int r14 = ((m.a.AbstractC2811a.d.C2814a) r11).a().length;
        PrimitiveType r15 = PrimitiveType.BOOLEAN;
    L29:
        return r14 * r15.getByteSize();
    L9:
        if ((r11 instanceof m.a.AbstractC2811a.d.c) == false) goto L12;
        r14 = ((m.a.AbstractC2811a.d.c) r11).a().length;
        r15 = PrimitiveType.CHAR;
        goto L29
    L12:
        if ((r11 instanceof m.a.AbstractC2811a.d.e) == false) goto L15;
        r14 = ((m.a.AbstractC2811a.d.e) r11).a().length;
        r15 = PrimitiveType.FLOAT;
        goto L29
    L15:
        if ((r11 instanceof m.a.AbstractC2811a.d.C2815d) == false) goto L18;
        r14 = ((m.a.AbstractC2811a.d.C2815d) r11).a().length;
        r15 = PrimitiveType.DOUBLE;
        goto L29
    L18:
        if ((r11 instanceof m.a.AbstractC2811a.d.b) == false) goto L21;
        r14 = ((m.a.AbstractC2811a.d.b) r11).a().length;
        r15 = PrimitiveType.BYTE;
        goto L29
    L21:
        if ((r11 instanceof m.a.AbstractC2811a.d.h) == false) goto L24;
        r14 = ((m.a.AbstractC2811a.d.h) r11).a().length;
        r15 = PrimitiveType.SHORT;
        goto L29
    L24:
        if ((r11 instanceof m.a.AbstractC2811a.d.f) == false) goto L27;
        r14 = ((m.a.AbstractC2811a.d.f) r11).a().length;
        r15 = PrimitiveType.INT;
        goto L29
    L27:
        if ((r11 instanceof m.a.AbstractC2811a.d.g) == false) goto L31;
        r14 = ((m.a.AbstractC2811a.d.g) r11).a().length;
        r15 = PrimitiveType.LONG;
        goto L29
    L31:
        throw new NoWhenBranchMatchedException();
    }

    @Override // kshark.i
    public boolean a(long r2) {
        return this.c.s(r2);
    }

    @NotNull
    public final m.a.AbstractC2811a.d a0(long r2, @NotNull kshark.internal.h.d r4) {
        Intrinsics.checkNotNullParameter(r4, "indexedObject");
        return (m.a.AbstractC2811a.d) V(r2, r4, HprofHeapGraph$readPrimitiveArrayDumpRecord$1.INSTANCE);
    }

    @Override // kshark.i
    @Nullable
    public HeapObject.HeapClass b(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "className");
        if (this.a.d() == HprofVersion.ANDROID) goto L40;
        int r0 = kotlin.text.h.g0(r9, '[', 0, false, 6, null);
        if (r0 == (-1)) goto L40;
        int r1 = (r9.length() - r0) / 2;
        String r10 = r9.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String…ing(startIndex, endIndex)");
        StringBuilder r2 = new StringBuilder();
        r2.append(kotlin.text.h.F("[", r1));
        switch(r10.hashCode()) {
            case -1325958191: goto L34;
            case 104431: goto L30;
            case 3039496: goto L26;
            case 3052374: goto L22;
            case 3327612: goto L18;
            case 97526364: goto L14;
            case 109413500: goto L10;
            default: goto L38;
        };
    L38:
        Object r11 = 'L' + r10 + ';';
    L39:
        r2.append(r11);
        r9 = r2.toString();
        goto L40
    L10:
        if (r10.equals("short") == false) goto L38;
        char r12 = 'S';
    L37:
        r11 = Character.valueOf(r12);
        goto L39
    L14:
        if (r10.equals("float") == false) goto L38;
        r12 = 'F';
        goto L37
    L18:
        if (r10.equals("long") == false) goto L38;
        r12 = 'J';
        goto L37
    L22:
        if (r10.equals("char") == false) goto L38;
        r12 = 'C';
        goto L37
    L26:
        if (r10.equals("byte") == false) goto L38;
        r12 = 'B';
        goto L37
    L30:
        if (r10.equals("int") == false) goto L38;
        r12 = 'I';
        goto L37
    L34:
        if (r10.equals("double") == false) goto L38;
        r12 = 'D';
    L40:
        Long r13 = this.c.f(r9);
        if (r13 != null) goto L45;
        return null;
    L45:
        return (HeapObject.HeapClass) j(r13.longValue());
    }

    @NotNull
    public final String b0(long r4, @NotNull m.a.AbstractC2811a.C2812a.b r6) {
        Intrinsics.checkNotNullParameter(r6, "fieldRecord");
        return this.c.h(r4, r6.a());
    }

    @Override // kshark.i
    public int c() {
        return this.c.l();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();
    }

    @Override // kshark.i
    @NotNull
    public Sequence<HeapObject.HeapInstance> d() {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = B();
        return kotlin.sequences.k.x(this.c.o(), new HprofHeapGraph$instances$1(this, r0));
    }

    @Override // kshark.i
    public int e() {
        return this.a.b();
    }

    @Override // kshark.i
    @NotNull
    public Sequence<HeapObject.HeapObjectArray> g() {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = B() + c();
        return kotlin.sequences.k.x(this.c.p(), new HprofHeapGraph$objectArrays$1(this, r0));
    }

    @Override // kshark.i
    @NotNull
    public f getContext() {
        return this.d;
    }

    @Override // kshark.i
    @Nullable
    public HeapObject h(long r5) {
        HeapObject.HeapClass r0 = this.g;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L9;
        kshark.internal.hppc.b<kshark.internal.h> r2 = this.c.q(r5);
        if (r2 != null) goto L15;
        return null;
    L15:
        return c0(r2.a(), r2.b(), r5);
    L9:
        return this.g;
    L5:
        if (r5 != r0.g()) goto L7;
        r1 = true;
        goto L7
    }

    @Override // kshark.i
    @NotNull
    public Sequence<HeapObject.b> i() {
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = (B() + c()) + C();
        return kotlin.sequences.k.x(this.c.r(), new HprofHeapGraph$primitiveArrays$1(this, r0));
    }

    @Override // kshark.i
    @NotNull
    public HeapObject j(long r4) {
        HeapObject r0 = h(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("Object id " + r4 + " not found in heap dump.");
    }

    @Override // kshark.i
    @NotNull
    public List<e> k() {
        return this.c.i();
    }

    @NotNull
    public final List<m.a.AbstractC2811a.C2812a.C2813a> n(@NotNull kshark.internal.h.a r2) {
        Intrinsics.checkNotNullParameter(r2, "indexedClass");
        return this.c.k().a(r2);
    }

    public final boolean p(@NotNull kshark.internal.h.a r2) {
        Intrinsics.checkNotNullParameter(r2, "indexedClass");
        return this.c.k().b(r2);
    }

    @NotNull
    public final List<m.a.AbstractC2811a.C2812a.b> s(@NotNull kshark.internal.h.a r2) {
        Intrinsics.checkNotNullParameter(r2, "indexedClass");
        return this.c.k().c(r2);
    }

    @NotNull
    public final String u(long r9) {
        String r10 = this.c.g(r9);
        if (this.a.d() != HprofVersion.ANDROID) goto L5;
    L37:
        return r10;
    L5:
        if (kotlin.text.h.O0(r10, '[', false, 2, null) == false) goto L37;
        int r11 = kotlin.text.h.m0(r10, '[', 0, false, 6, null);
        int r0 = r11 + 1;
        String r1 = kotlin.text.h.F("[]", r0);
        char r2 = r10.charAt(r0);
        if (r2 != 'L') goto L10;
        StringBuilder r3 = new StringBuilder();
        String r12 = r10.substring(r11 + 2, r10.length() - 1);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r12);
        r3.append(r1);
        return r3.toString();
    L10:
        if (r2 != 'Z') goto L14;
        StringBuilder r13 = new StringBuilder();
        String r14 = "boolean";
    L12:
        r13.append(r14);
        r13.append(r1);
        return r13.toString();
    L14:
        if (r2 != 'C') goto L17;
        r13 = new StringBuilder();
        r14 = "char";
        goto L12
    L17:
        if (r2 != 'F') goto L20;
        r13 = new StringBuilder();
        r14 = "float";
        goto L12
    L20:
        if (r2 != 'D') goto L23;
        r13 = new StringBuilder();
        r14 = "double";
        goto L12
    L23:
        if (r2 != 'B') goto L26;
        r13 = new StringBuilder();
        r14 = "byte";
        goto L12
    L26:
        if (r2 != 'S') goto L29;
        r13 = new StringBuilder();
        r14 = "short";
        goto L12
    L29:
        if (r2 != 'I') goto L32;
        r13 = new StringBuilder();
        r14 = "int";
        goto L12
    L32:
        if (r2 != 'J') goto L36;
        r13 = new StringBuilder();
        r14 = "long";
        goto L12
    L36:
        throw new IllegalStateException(("Unexpected type char " + r2).toString());
    }

    @NotNull
    public final kshark.internal.g v(@NotNull m.a.AbstractC2811a.b r3) {
        Intrinsics.checkNotNullParameter(r3, "record");
        return new kshark.internal.g(r3, e());
    }

    @NotNull
    public final String w(long r4, @NotNull m.a.AbstractC2811a.C2812a.C2813a r6) {
        Intrinsics.checkNotNullParameter(r6, "fieldRecord");
        return this.c.h(r4, r6.a());
    }
}
