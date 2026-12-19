package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class TaggedDecoder<Tag> implements kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c {

    @NotNull
    private final ArrayList<Tag> a;
    private boolean b;

    public TaggedDecoder() {
        this.a = new ArrayList();
    }

    private final <E> E I(Tag r1, Function0<? extends E> r2) {
        H(r1);
        E r3 = r2.invoke();
        if (this.b == true) goto L5;
        G();
    L5:
        this.b = false;
        return r3;
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public final String A() {
        return C(G());
    }

    protected abstract short B(Tag r1);

    @NotNull
    protected abstract String C(Tag r1);

    @Override // kotlinx.serialization.encoding.c
    public final char D(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return o(F(r2, r3));
    }

    @Nullable
    protected final Tag E() {
        return (Tag) kotlin.collections.r.v0(this.a);
    }

    protected abstract Tag F(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    protected final Tag G() {
        ArrayList<Tag> r0 = this.a;
        Tag r1 = r0.remove(kotlin.collections.r.o(r0));
        this.b = true;
        return r1;
    }

    protected final void H(Tag r2) {
        this.a.add(r2);
    }

    @Override // kotlinx.serialization.encoding.e
    public final int M(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "enumDescriptor");
        return t(G(), r2);
    }

    @Override // kotlinx.serialization.encoding.e
    public final int P() {
        return x(G());
    }

    @Override // kotlinx.serialization.encoding.c
    public int Q(@NotNull kotlinx.serialization.descriptors.f r1) {
        return kotlinx.serialization.encoding.c.a.a(this, r1);
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public final kotlinx.serialization.encoding.e T(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return w(G(), r2);
    }

    @Override // kotlinx.serialization.encoding.e
    public final float V() {
        return v(G());
    }

    @Override // kotlinx.serialization.encoding.c
    public final float W(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return v(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public final boolean Y() {
        return f(G());
    }

    @Override // kotlinx.serialization.encoding.c
    public final byte c0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return n(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final boolean d0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return f(F(r2, r3));
    }

    protected <T> T e(@NotNull kotlinx.serialization.b<T> r1, @Nullable T r2) {
        Intrinsics.checkNotNullParameter(r1, "deserializer");
        return (T) j0(r1);
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract boolean e0();

    protected abstract boolean f(Tag r1);

    @Override // kotlinx.serialization.encoding.c
    public final short f0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return B(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final long g(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return y(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final double g0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return r(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.c
    public final int h(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return x(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    @Nullable
    public final Void i() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.e
    public final long j() {
        return y(G());
    }

    @Override // kotlinx.serialization.encoding.e
    public abstract <T> T j0(@NotNull kotlinx.serialization.b<T> r1);

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public final String k(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return C(F(r2, r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public final byte k0() {
        return n(G());
    }

    @Override // kotlinx.serialization.encoding.c
    @Nullable
    public final <T> T l(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull final kotlinx.serialization.b<T> r4, @Nullable final T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "deserializer");
        return (T) I(F(r2, r3), new TaggedDecoder$decodeNullableSerializableElement$1(this, r4, r5));
    }

    @Override // kotlinx.serialization.encoding.c
    @ExperimentalSerializationApi
    public boolean m() {
        return kotlinx.serialization.encoding.c.a.b(this);
    }

    protected abstract byte n(Tag r1);

    protected abstract char o(Tag r1);

    @Override // kotlinx.serialization.encoding.c
    @NotNull
    public final kotlinx.serialization.encoding.e p(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return w(F(r2, r3), r2.d(r3));
    }

    @Override // kotlinx.serialization.encoding.e
    public final short q() {
        return B(G());
    }

    protected abstract double r(Tag r1);

    @Override // kotlinx.serialization.encoding.e
    public final double s() {
        return r(G());
    }

    protected abstract int t(Tag r1, @NotNull kotlinx.serialization.descriptors.f r2);

    @Override // kotlinx.serialization.encoding.e
    public final char u() {
        return o(G());
    }

    protected abstract float v(Tag r1);

    @NotNull
    protected kotlinx.serialization.encoding.e w(Tag r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        H(r2);
        return this;
    }

    protected abstract int x(Tag r1);

    protected abstract long y(Tag r1);

    @Override // kotlinx.serialization.encoding.c
    public final <T> T z(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull final kotlinx.serialization.b<T> r4, @Nullable final T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "deserializer");
        return (T) I(F(r2, r3), new TaggedDecoder$decodeSerializableElement$1(this, r4, r5));
    }
}
