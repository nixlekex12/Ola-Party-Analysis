package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class o extends n implements kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c {
    public o() {
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public final String A() {
        return D0(q0());
    }

    protected abstract int A0(long r1);

    protected abstract long B0(long r1);

    protected abstract short C0(long r1);

    @Override // kotlinx.serialization.encoding.c
    public final char D(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return v0(E0(r2, r3));
    }

    @NotNull
    protected abstract String D0(long r1);

    protected abstract long E0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @Override // kotlinx.serialization.encoding.e
    public final int M(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "enumDescriptor");
        return x0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.e
    public final int P() {
        return A0(q0());
    }

    @Override // kotlinx.serialization.encoding.c
    public int Q(@NotNull kotlinx.serialization.descriptors.f r1) {
        return kotlinx.serialization.encoding.c.a.a(this, r1);
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.e T(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        return z0(p0(), r3);
    }

    @Override // kotlinx.serialization.encoding.e
    public final float V() {
        return y0(q0());
    }

    @Override // kotlinx.serialization.encoding.c
    public final float W(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return y0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public final boolean Y() {
        return t0(q0());
    }

    @Override // kotlinx.serialization.encoding.c
    public final byte c0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return u0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final boolean d0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return t0(E0(r2, r3));
    }

    public abstract boolean e0();

    @Override // kotlinx.serialization.encoding.c
    public final short f0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return C0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final long g(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return B0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final double g0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return w0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final int h(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return A0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    @Nullable
    public final Void i() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.e
    public final long j() {
        return B0(q0());
    }

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public final String k(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return D0(E0(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public final byte k0() {
        return u0(q0());
    }

    @Override // kotlinx.serialization.encoding.c
    @Nullable
    public final <T> T l(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.b<T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "deserializer");
        n.l0(this, E0(r2, r3));
        if (e0() == false) goto L6;
        return (T) s0(r4, r5);
    L6:
        return (T) i();
    }

    @Override // kotlinx.serialization.encoding.c
    @ExperimentalSerializationApi
    public boolean m() {
        return kotlinx.serialization.encoding.c.a.b(this);
    }

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public kotlinx.serialization.encoding.e p(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        return z0(E0(r3, r4), r3.d(r4));
    }

    @Override // kotlinx.serialization.encoding.e
    public final short q() {
        return C0(q0());
    }

    @Override // kotlinx.serialization.encoding.e
    public final double s() {
        return w0(q0());
    }

    protected abstract <T> T s0(@NotNull kotlinx.serialization.b<T> r1, @Nullable T r2);

    protected abstract boolean t0(long r1);

    @Override // kotlinx.serialization.encoding.e
    public final char u() {
        return v0(q0());
    }

    protected abstract byte u0(long r1);

    protected abstract char v0(long r1);

    protected abstract double w0(long r1);

    protected abstract int x0(long r1, @NotNull kotlinx.serialization.descriptors.f r3);

    protected abstract float y0(long r1);

    @Override // kotlinx.serialization.encoding.c
    public final <T> T z(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.b<T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "deserializer");
        n.l0(this, E0(r2, r3));
        return (T) s0(r4, r5);
    }

    @NotNull
    protected kotlinx.serialization.encoding.e z0(long r2, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "inlineDescriptor");
        r0(r2);
        return this;
    }
}
