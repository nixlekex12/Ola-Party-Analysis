package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.MissingFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class k0 extends kotlinx.serialization.encoding.a implements kotlinx.serialization.json.f {

    @NotNull
    private final kotlinx.serialization.json.a a;

    @NotNull
    private final WriteMode b;

    @JvmField
    @NotNull
    public final kotlinx.serialization.json.internal.a c;

    @NotNull
    private final kotlinx.serialization.modules.d d;
    private int e;

    @Nullable
    private a f;

    @NotNull
    private final kotlinx.serialization.json.e g;

    @Nullable
    private final JsonElementMarker h;

    @Metadata
    public static final class a {

        @JvmField
        @Nullable
        public String a;

        public a(@Nullable String r1) {
            this.a = r1;
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WriteMode.values().length];
            r0[WriteMode.LIST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[WriteMode.MAP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[WriteMode.POLY_OBJ.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[WriteMode.OBJ.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public k0(@NotNull kotlinx.serialization.json.a r2, @NotNull WriteMode r3, @NotNull kotlinx.serialization.json.internal.a r4, @NotNull kotlinx.serialization.descriptors.f r5, @Nullable a r6) {
        Intrinsics.checkNotNullParameter(r2, "json");
        Intrinsics.checkNotNullParameter(r3, "mode");
        Intrinsics.checkNotNullParameter(r4, "lexer");
        Intrinsics.checkNotNullParameter(r5, "descriptor");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r2.a();
        this.e = -1;
        this.f = r6;
        kotlinx.serialization.json.e r7 = r2.g();
        this.g = r7;
        if (r7.f() == false) goto L5;
        JsonElementMarker r8 = null;
    L6:
        this.h = r8;
        return;
    L5:
        r8 = new JsonElementMarker(r5);
        goto L6
    }

    private final boolean B(a r3, String r4) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3.a, r4) == false) goto L9;
        r3.a = null;
        return true;
    L9:
        return false;
    }

    private final void n() {
        if (this.c.E() == 4) goto L5;
        return;
    L5:
        kotlinx.serialization.json.internal.a.y(this.c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean o(kotlinx.serialization.descriptors.f r5, int r6) {
        kotlinx.serialization.json.a r0 = this.a;
        kotlinx.serialization.descriptors.f r7 = r5.d(r6);
        if (r7.b() == true) goto L8;
        if ((!this.c.M()) == false) goto L8;
    L15:
        return true;
    L8:
        if (Intrinsics.c(r7.e(), kotlinx.serialization.descriptors.h.b.a) == false) goto L17;
        String r8 = this.c.F(this.g.l());
        if (r8 != null) goto L13;
        return false;
    L13:
        if (JsonNamesMapKt.d(r7, r0, r8) != (-3)) goto L18;
        this.c.q();
        goto L15
    L18:
        return false;
    L17:
        return false;
    }

    private final int r() {
        boolean r0 = this.c.L();
        if (this.c.f() == false) goto L11;
        int r1 = this.e;
        if (r1 == (-1)) goto L10;
        if (r0 == true) goto L10;
        kotlinx.serialization.json.internal.a.y(this.c, "Expected end of the array or comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L10:
        int r2 = r1 + 1;
        this.e = r2;
        return r2;
    L11:
        if (r0 == false) goto L15;
        kotlinx.serialization.json.internal.a.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L15:
        return -1;
    }

    private final int t() {
        int r0 = this.e;
        boolean r2 = false;
        if ((r0 % 2) == 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        if (r0 == (-1)) goto L12;
        r2 = this.c.L();
    L12:
        if (this.c.f() == false) goto L27;
        if (r1 == true) goto L15;
    L26:
        int r4 = this.e + 1;
        this.e = r4;
        return r4;
    L15:
        if (this.e != (-1)) goto L21;
        kotlinx.serialization.json.internal.a r5 = this.c;
        boolean r3 = !r2;
        int r7 = kotlinx.serialization.json.internal.a.a(r5);
        if (r3 == true) goto L26;
        kotlinx.serialization.json.internal.a.y(r5, "Unexpected trailing comma", r7, null, 4, null);
        throw new KotlinNothingValueException();
    L21:
        kotlinx.serialization.json.internal.a r6 = this.c;
        int r8 = kotlinx.serialization.json.internal.a.a(r6);
        if (r2 == true) goto L26;
        kotlinx.serialization.json.internal.a.y(r6, "Expected comma after the key-value pair", r8, null, 4, null);
        throw new KotlinNothingValueException();
    L27:
        if (r2 == false) goto L31;
        kotlinx.serialization.json.internal.a.y(this.c, "Expected '}', but had ',' instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L31:
        return -1;
    L10:
        this.c.o(':');
        goto L12
    L5:
        r1 = false;
        goto L7
    }

    private final int v(kotlinx.serialization.descriptors.f r7) {
        boolean r0 = this.c.L();
    L4:
        if (this.c.f() == false) goto L20;
        String r1 = w();
        this.c.o(':');
        int r2 = JsonNamesMapKt.d(r7, this.a, r1);
        boolean r3 = false;
        if (r2 != (-3)) goto L8;
        boolean r4 = false;
        r3 = true;
    L17:
        if (r3 == true) goto L18;
        r0 = r4;
        goto L4
    L18:
        r0 = x(r1);
        goto L4
    L8:
        if (this.g.d() == false) goto L12;
        if (o(r7, r2) == false) goto L12;
        r4 = this.c.L();
    L12:
        JsonElementMarker r8 = this.h;
        if (r8 == null) goto L15;
        r8.c(r2);
    L15:
        return r2;
    L20:
        if (r0 == true) goto L26;
        JsonElementMarker r9 = this.h;
        if (r9 != null) goto L36;
        return -1;
    L36:
        return r9.d();
    L26:
        kotlinx.serialization.json.internal.a.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final String w() {
        if (this.g.l() == false) goto L6;
        return this.c.t();
    L6:
        return this.c.k();
    }

    private final boolean x(String r2) {
        if (this.g.g() == false) goto L5;
    L8:
        this.c.H(this.g.l());
    L10:
        return this.c.L();
    L5:
        if (B(this.f, r2) == true) goto L8;
        this.c.A(r2);
        goto L10
    }

    private final void y(kotlinx.serialization.descriptors.f r3) {
    L3:
        if (S(r3) != (-1)) goto L3;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    @NotNull
    public String A() {
        if (this.g.l() == false) goto L6;
        return this.c.t();
    L6:
        return this.c.q();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public int M(@NotNull kotlinx.serialization.descriptors.f r5) {
        Intrinsics.checkNotNullParameter(r5, "enumDescriptor");
        return JsonNamesMapKt.e(r5, this.a, A(), " at path " + this.c.b.a());
    }

    @Override // kotlinx.serialization.json.f
    @NotNull
    public kotlinx.serialization.json.g O() {
        return new JsonTreeReader(this.a.g(), this.c).e();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public int P() {
        long r0 = this.c.p();
        int r2 = (int) r0;
        if (r0 != r2) goto L5;
        return r2;
    L5:
        kotlinx.serialization.json.internal.a.y(this.c, "Failed to parse int for input '" + r0 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        WriteMode r0 = this.b;
        int r1 = b.a[r0.ordinal()];
        if (r1 != 2) goto L5;
        int r4 = t();
    L10:
        if (this.b == WriteMode.MAP) goto L12;
        this.c.b.g(r4);
    L12:
        return r4;
    L5:
        if (r1 == 4) goto L7;
        r4 = r();
        goto L10
    L7:
        r4 = v(r3);
        goto L10
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.e T(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        if (m0.a(r3) == false) goto L6;
        return new v(this.c, this.a);
    L6:
        return super.T(r3);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public float V() {
        kotlinx.serialization.json.internal.a r0 = this.c;
        String r1 = r0.s();
        float r2 = Float.parseFloat(r1);     // Catch: IllegalArgumentException -> L17
        if (this.a.g().a() == false) goto L7;
    L16:
        return r2;
    L7:
        if (Float.isInfinite(r2) == false) goto L9;
    L11:
        boolean r3 = false;
    L12:
        if (r3 == true) goto L16;
        w.j(this.c, Float.valueOf(r2));
        throw new KotlinNothingValueException();
    L9:
        if (Float.isNaN(r2) == true) goto L11;
        r3 = true;
    L17:
        kotlinx.serialization.json.internal.a.y(r0, "Failed to parse type 'float' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public boolean Y() {
        if (this.g.l() == false) goto L6;
        return this.c.i();
    L6:
        return this.c.g();
    }

    @Override // kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.d;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.c b(@NotNull kotlinx.serialization.descriptors.f r8) {
        Intrinsics.checkNotNullParameter(r8, "descriptor");
        WriteMode r3 = q0.b(this.a, r8);
        this.c.b.c(r8);
        this.c.o(r3.begin);
        n();
        int r0 = b.a[r3.ordinal()];
        if (r0 == 1) goto L15;
        if (r0 == 2) goto L15;
        if (r0 == 3) goto L15;
        if (this.b != r3) goto L17;
        if (this.a.g().f() == false) goto L17;
        return this;
    L17:
        return new k0(this.a, r3, this.c, r8, this.f);
    L15:
        return new k0(this.a, r3, this.c, r8, this.f);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.c
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (this.a.g().g() == true) goto L5;
    L7:
        this.c.o(this.b.end);
        this.c.b.b();
        return;
    L5:
        if (r2.f() != 0) goto L7;
        y(r2);
        goto L7
    }

    @Override // kotlinx.serialization.json.f
    @NotNull
    public final kotlinx.serialization.json.a d() {
        return this.a;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public boolean e0() {
        JsonElementMarker r0 = this.h;
        if (r0 == null) goto L5;
        boolean r1 = r0.b();
    L6:
        if (r1 == false) goto L8;
        return false;
    L8:
        if (this.c.M() == false) goto L12;
        return true;
    L12:
        return false;
    L5:
        r1 = false;
        goto L6
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    @Nullable
    public Void i() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public long j() {
        return this.c.p();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public <T> T j0(@NotNull kotlinx.serialization.b<T> r5) {
        Intrinsics.checkNotNullParameter(r5, "deserializer");
    L18:
        e = move-exception;
        throw new MissingFieldException(e.getMissingFields(), e.getMessage() + " at path: " + this.c.b.a(), e);
    L4:
        if ((r5 instanceof kotlinx.serialization.internal.b) == false) goto L17;
        if (this.a.g().k() == true) goto L17;
        String r0 = i0.c(r5.getDescriptor(), this.a);     // Catch: MissingFieldException -> L18
        String r1 = this.c.l(r0, this.g.l());     // Catch: MissingFieldException -> L18
        kotlinx.serialization.b<? extends T> r2 = null;
        if (r1 == null) goto L11;
        r2 = ((kotlinx.serialization.internal.b) r5).c(this, r1);     // Catch: MissingFieldException -> L18
    L11:
        if (r2 == null) goto L13;
        this.f = new a(r0);     // Catch: MissingFieldException -> L18
        return r2.deserialize(this);
    L13:
        return (T) i0.d(this, r5);
    L17:
        return r5.deserialize(this);
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public byte k0() {
        long r0 = this.c.p();
        byte r2 = (byte) r0;
        if (r0 != r2) goto L5;
        return r2;
    L5:
        kotlinx.serialization.json.internal.a.y(this.c, "Failed to parse byte for input '" + r0 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public short q() {
        long r0 = this.c.p();
        short r2 = (short) r0;
        if (r0 != r2) goto L5;
        return r2;
    L5:
        kotlinx.serialization.json.internal.a.y(this.c, "Failed to parse short for input '" + r0 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public double s() {
        kotlinx.serialization.json.internal.a r0 = this.c;
        String r1 = r0.s();
        double r2 = Double.parseDouble(r1);     // Catch: IllegalArgumentException -> L17
        if (this.a.g().a() == false) goto L7;
    L16:
        return r2;
    L7:
        if (Double.isInfinite(r2) == false) goto L9;
    L11:
        boolean r3 = false;
    L12:
        if (r3 == true) goto L16;
        w.j(this.c, Double.valueOf(r2));
        throw new KotlinNothingValueException();
    L9:
        if (Double.isNaN(r2) == true) goto L11;
        r3 = true;
    L17:
        kotlinx.serialization.json.internal.a.y(r0, "Failed to parse type 'double' for input '" + r1 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.e
    public char u() {
        String r0 = this.c.s();
        if (r0.length() == 1) goto L5;
        kotlinx.serialization.json.internal.a.y(this.c, "Expected single char, but got '" + r0 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    L5:
        return r0.charAt(0);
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
    @Override // kotlinx.serialization.encoding.a, kotlinx.serialization.encoding.c
    public <T> T z(@NotNull kotlinx.serialization.descriptors.f r3, int r4, @NotNull kotlinx.serialization.b<T> r5, @Nullable T r6) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        Intrinsics.checkNotNullParameter(r5, "deserializer");
        if (this.b == WriteMode.MAP) goto L5;
    L7:
        boolean r0 = false;
    L8:
        if (r0 == false) goto L10;
        this.c.b.d();
    L10:
        T r7 = (T) super.z(r3, r4, r5, r6);
        if (r0 == false) goto L13;
        this.c.b.f(r7);
    L13:
        return r7;
    L5:
        if ((r4 & 1) != 0) goto L7;
        r0 = true;
        goto L8
    }
}
