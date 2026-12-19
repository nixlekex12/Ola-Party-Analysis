package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public abstract class a implements e, c {
    public a() {
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public String A() {
        Object r0 = f();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.String");
        return (String) r0;
    }

    @Override // kotlinx.serialization.encoding.c
    public final char D(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return u();
    }

    @Override // kotlinx.serialization.encoding.e
    public int M(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "enumDescriptor");
        Object r3 = f();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) r3).intValue();
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract int P();

    @Override // kotlinx.serialization.encoding.c
    public int Q(@NotNull kotlinx.serialization.descriptors.f r1) {
        return c.a.a(this, r1);
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public e T(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.e
    public float V() {
        Object r0 = f();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) r0).floatValue();
    }

    @Override // kotlinx.serialization.encoding.c
    public final float W(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return V();
    }

    @Override // kotlinx.serialization.encoding.e
    public boolean Y() {
        Object r0 = f();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r0).booleanValue();
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public c b(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.c
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.c
    public final byte c0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return k0();
    }

    @Override // kotlinx.serialization.encoding.c
    public final boolean d0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return Y();
    }

    public <T> T e(@NotNull kotlinx.serialization.b<T> r1, @Nullable T r2) {
        Intrinsics.checkNotNullParameter(r1, "deserializer");
        return (T) j0(r1);
    }

    @Override // kotlinx.serialization.encoding.e
    public boolean e0() {
        return true;
    }

    @NotNull
    public Object f() {
        throw new SerializationException(z.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.c
    public final short f0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return q();
    }

    @Override // kotlinx.serialization.encoding.c
    public final long g(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return j();
    }

    @Override // kotlinx.serialization.encoding.c
    public final double g0(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return s();
    }

    @Override // kotlinx.serialization.encoding.c
    public final int h(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return P();
    }

    @Override // kotlinx.serialization.encoding.e
    @Nullable
    public Void i() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract long j();

    @Override // kotlinx.serialization.encoding.e
    public <T> T j0(@NotNull kotlinx.serialization.b<T> r1) {
        return (T) e.a.a(this, r1);
    }

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public final String k(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return A();
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract byte k0();

    @Override // kotlinx.serialization.encoding.c
    @Nullable
    public final <T> T l(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull kotlinx.serialization.b<T> r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        Intrinsics.checkNotNullParameter(r3, "deserializer");
        if (r3.getDescriptor().b() == true) goto L9;
        if (e0() == true) goto L9;
        return (T) i();
    L9:
        return (T) e(r3, r4);
    }

    @Override // kotlinx.serialization.encoding.c
    @ExperimentalSerializationApi
    public boolean m() {
        return c.a.b(this);
    }

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public e p(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return T(r2.d(r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract short q();

    @Override // kotlinx.serialization.encoding.e
    public double s() {
        Object r0 = f();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) r0).doubleValue();
    }

    @Override // kotlinx.serialization.encoding.e
    public char u() {
        Object r0 = f();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) r0).charValue();
    }

    @Override // kotlinx.serialization.encoding.c
    public <T> T z(@NotNull kotlinx.serialization.descriptors.f r1, int r2, @NotNull kotlinx.serialization.b<T> r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        Intrinsics.checkNotNullParameter(r3, "deserializer");
        return (T) e(r3, r4);
    }
}
