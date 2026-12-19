package kotlinx.serialization.json.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.c1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
abstract class c extends c1 implements kotlinx.serialization.json.f {

    @NotNull
    private final kotlinx.serialization.json.a c;

    @NotNull
    private final kotlinx.serialization.json.g d;

    @JvmField
    @NotNull
    protected final kotlinx.serialization.json.e e;

    private c(kotlinx.serialization.json.a r1, kotlinx.serialization.json.g r2) {
        this.c = r1;
        this.d = r2;
        this.e = d().g();
    }

    public /* synthetic */ c(kotlinx.serialization.json.a r1, kotlinx.serialization.json.g r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private final kotlinx.serialization.json.n R(kotlinx.serialization.json.s r3, String r4) {
        if ((r3 instanceof kotlinx.serialization.json.n) == false) goto L5;
        kotlinx.serialization.json.n r5 = (kotlinx.serialization.json.n) r3;
    L6:
        if (r5 == null) goto L9;
        return r5;
    L9:
        throw w.e(-1, "Unexpected 'null' when " + r4 + " was expected");
    L5:
        r5 = null;
        goto L6
    }

    private final kotlinx.serialization.json.g X() {
        String r0 = E();
        if (r0 == null) goto L7;
        kotlinx.serialization.json.g r1 = U(r0);
        if (r1 == null) goto L7;
        return r1;
    L7:
        return s0();
    }

    private final Void t0(String r3) {
        throw w.f(-1, "Failed to parse '" + r3 + '\'', X().toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ short B(String r1) {
        return p0(r1);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ String C(String r1) {
        return q0(r1);
    }

    @Override // kotlinx.serialization.internal.c1
    @NotNull
    protected String J(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "parentName");
        Intrinsics.checkNotNullParameter(r3, "childName");
        return r3;
    }

    @Override // kotlinx.serialization.json.f
    @NotNull
    public kotlinx.serialization.json.g O() {
        return X();
    }

    @NotNull
    protected abstract kotlinx.serialization.json.g U(@NotNull String r1);

    protected boolean Z(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        kotlinx.serialization.json.s r0 = r0(r4);
        if (d().g().l() == false) goto L5;
    L17:
        Boolean r5 = kotlinx.serialization.json.i.e(r0);     // Catch: IllegalArgumentException -> L15
        if (r5 == null) goto L14;
        return r5.booleanValue();
    L14:
        throw new IllegalArgumentException();     // Catch: IllegalArgumentException -> L15
    L15:
        t0("boolean");
        throw new KotlinNothingValueException();
    L5:
        if (R(r0, "boolean").d() == false) goto L17;
        throw w.f(-1, "Boolean literal for key '" + r4 + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", X().toString());
    }

    @Override // kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return d().a();
    }

    protected byte a0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        int r5 = kotlinx.serialization.json.i.j(r0(r4));     // Catch: IllegalArgumentException -> L17
        boolean r2 = false;
        if ((-128) <= r5) goto L6;
    L8:
        if (r2 == false) goto L11;
        Byte r6 = Byte.valueOf((byte) r5);     // Catch: IllegalArgumentException -> L17
    L12:
        if (r6 != null) goto L14;
        t0("byte");     // Catch: IllegalArgumentException -> L17
        throw new KotlinNothingValueException();     // Catch: IllegalArgumentException -> L17
    L14:
        return r6.byteValue();
    L11:
        r6 = null;
        goto L12
    L6:
        if (r5 > 127) goto L8;
        r2 = true;
    L17:
        t0("byte");
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.c b(@NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r10, "descriptor");
        kotlinx.serialization.json.g r0 = X();
        kotlinx.serialization.descriptors.h r1 = r10.e();
        if (Intrinsics.c(r1, kotlinx.serialization.descriptors.i.b.a) == false) goto L5;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L14;
        kotlinx.serialization.json.a r3 = d();
        if ((r0 instanceof kotlinx.serialization.json.b) == false) goto L12;
        return new d0(r3, (kotlinx.serialization.json.b) r0);
    L12:
        throw w.e(-1, "Expected " + kotlin.jvm.internal.z.b(kotlinx.serialization.json.b.class) + " as the serialized body of " + r10.i() + ", but had " + kotlin.jvm.internal.z.b(r0.getClass()));
    L14:
        if (Intrinsics.c(r1, kotlinx.serialization.descriptors.i.c.a) == false) goto L34;
        kotlinx.serialization.json.a r4 = d();
        kotlinx.serialization.descriptors.f r5 = q0.a(r10.d(0), r4.a());
        kotlinx.serialization.descriptors.h r7 = r5.e();
        if ((r7 instanceof kotlinx.serialization.descriptors.e) == false) goto L18;
    L29:
        kotlinx.serialization.json.a r6 = d();
        if ((r0 instanceof JsonObject) == false) goto L33;
        return new f0(r6, (JsonObject) r0);
    L33:
        throw w.e(-1, "Expected " + kotlin.jvm.internal.z.b(JsonObject.class) + " as the serialized body of " + r10.i() + ", but had " + kotlin.jvm.internal.z.b(r0.getClass()));
    L18:
        if (Intrinsics.c(r7, kotlinx.serialization.descriptors.h.b.a) == true) goto L29;
        if (r4.g().b() == false) goto L28;
        kotlinx.serialization.json.a r8 = d();
        if ((r0 instanceof kotlinx.serialization.json.b) == false) goto L26;
        return new d0(r8, (kotlinx.serialization.json.b) r0);
    L26:
        throw w.e(-1, "Expected " + kotlin.jvm.internal.z.b(kotlinx.serialization.json.b.class) + " as the serialized body of " + r10.i() + ", but had " + kotlin.jvm.internal.z.b(r0.getClass()));
    L28:
        throw w.d(r5);
    L34:
        kotlinx.serialization.json.a r9 = d();
        if ((r0 instanceof JsonObject) == false) goto L39;
        return new JsonTreeDecoder(r9, (JsonObject) r0, null, null, 12, null);
    L39:
        throw w.e(-1, "Expected " + kotlin.jvm.internal.z.b(JsonObject.class) + " as the serialized body of " + r10.i() + ", but had " + kotlin.jvm.internal.z.b(r0.getClass()));
    L5:
        r2 = r1 instanceof kotlinx.serialization.descriptors.d;
        goto L7
    }

    protected char b0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        return kotlin.text.h.r1(r0(r2).a());
    L5:
        t0("char");
        throw new KotlinNothingValueException();
    }

    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    @Override // kotlinx.serialization.json.f
    @NotNull
    public kotlinx.serialization.json.a d() {
        return this.c;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.e
    public boolean e0() {
        return !(X() instanceof JsonNull);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ boolean f(String r1) {
        return Z(r1);
    }

    protected double h0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        double r0 = kotlinx.serialization.json.i.g(r0(r4));     // Catch: IllegalArgumentException -> L17
        if (d().g().a() == false) goto L7;
    L16:
        return r0;
    L7:
        if (Double.isInfinite(r0) == false) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == true) goto L16;
        throw w.a(Double.valueOf(r0), r4, X().toString());
    L9:
        if (Double.isNaN(r0) == true) goto L11;
        r2 = true;
    L17:
        t0("double");
        throw new KotlinNothingValueException();
    }

    protected int i0(@NotNull String r8, @NotNull kotlinx.serialization.descriptors.f r9) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r9, "enumDescriptor");
        return JsonNamesMapKt.f(r9, d(), r0(r8).a(), null, 4, null);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.e
    public <T> T j0(@NotNull kotlinx.serialization.b<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "deserializer");
        return (T) i0.d(this, r2);
    }

    protected float l0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        float r0 = kotlinx.serialization.json.i.i(r0(r3));     // Catch: IllegalArgumentException -> L17
        if (d().g().a() == false) goto L7;
    L16:
        return r0;
    L7:
        if (Float.isInfinite(r0) == false) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == true) goto L16;
        throw w.a(Float.valueOf(r0), r3, X().toString());
    L9:
        if (Float.isNaN(r0) == true) goto L11;
        r1 = true;
    L17:
        t0("float");
        throw new KotlinNothingValueException();
    }

    @NotNull
    protected kotlinx.serialization.encoding.e m0(@NotNull String r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        if (m0.a(r3) == false) goto L6;
        return new v(new n0(r0(r2).a()), d());
    L6:
        return super.w(r2, r3);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ byte n(String r1) {
        return a0(r1);
    }

    protected int n0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        return kotlinx.serialization.json.i.j(r0(r2));
    L5:
        t0("int");
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ char o(String r1) {
        return b0(r1);
    }

    protected long o0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        return kotlinx.serialization.json.i.m(r0(r3));
    L5:
        t0("long");
        throw new KotlinNothingValueException();
    }

    protected short p0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        int r5 = kotlinx.serialization.json.i.j(r0(r4));     // Catch: IllegalArgumentException -> L17
        boolean r2 = false;
        if ((-32768) <= r5) goto L6;
    L8:
        if (r2 == false) goto L11;
        Short r6 = Short.valueOf((short) r5);     // Catch: IllegalArgumentException -> L17
    L12:
        if (r6 != null) goto L14;
        t0("short");     // Catch: IllegalArgumentException -> L17
        throw new KotlinNothingValueException();     // Catch: IllegalArgumentException -> L17
    L14:
        return r6.shortValue();
    L11:
        r6 = null;
        goto L12
    L6:
        if (r5 > 32767) goto L8;
        r2 = true;
    L17:
        t0("short");
        throw new KotlinNothingValueException();
    }

    @NotNull
    protected String q0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        kotlinx.serialization.json.s r0 = r0(r4);
        if (d().g().l() == true) goto L10;
        if (R(r0, "string").d() == true) goto L10;
        throw w.f(-1, "String literal for key '" + r4 + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", X().toString());
    L10:
        if ((r0 instanceof JsonNull) == true) goto L14;
        return r0.a();
    L14:
        throw w.f(-1, "Unexpected 'null' value instead of string literal", X().toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ double r(String r3) {
        return h0(r3);
    }

    @NotNull
    protected final kotlinx.serialization.json.s r0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
        kotlinx.serialization.json.g r0 = U(r5);
        if ((r0 instanceof kotlinx.serialization.json.s) == false) goto L5;
        kotlinx.serialization.json.s r1 = (kotlinx.serialization.json.s) r0;
    L6:
        if (r1 == null) goto L9;
        return r1;
    L9:
        throw w.f(-1, "Expected JsonPrimitive at " + r5 + ", found " + r0, X().toString());
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public abstract kotlinx.serialization.json.g s0();

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ int t(String r1, kotlinx.serialization.descriptors.f r2) {
        return i0(r1, r2);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ float v(String r1) {
        return l0(r1);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ kotlinx.serialization.encoding.e w(String r1, kotlinx.serialization.descriptors.f r2) {
        return m0(r1, r2);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ int x(String r1) {
        return n0(r1);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public /* bridge */ /* synthetic */ long y(String r3) {
        return o0(r3);
    }
}
