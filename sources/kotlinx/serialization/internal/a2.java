package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class a2<Tag> implements kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d {

    @NotNull
    private final ArrayList<Tag> a;

    public a2() {
        this.a = new ArrayList();
    }

    private final boolean g(kotlinx.serialization.descriptors.f r1, int r2) {
        S(P(r1, r2));
        return true;
    }

    protected abstract void A(Tag r1, @NotNull String r2);

    @Override // kotlinx.serialization.encoding.d
    public final void B(@NotNull kotlinx.serialization.descriptors.f r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        i(P(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void C(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "value");
        A(P(r2, r3), r4);
    }

    protected abstract void D(@NotNull kotlinx.serialization.descriptors.f r1);

    @Override // kotlinx.serialization.encoding.f
    public final void G(int r2) {
        s(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void H(@NotNull kotlinx.serialization.descriptors.f r2, int r3, short r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        z(P(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void I(@NotNull kotlinx.serialization.descriptors.f r2, int r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        u(P(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void J(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        A(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.d
    @NotNull
    public final kotlinx.serialization.encoding.f K(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return q(P(r2, r3), r2.d(r3));
    }

    @Override // kotlinx.serialization.encoding.f
    public final void L(double r2) {
        l(Q(), r2);
    }

    protected final Tag M() {
        return (Tag) kotlin.collections.r.t0(this.a);
    }

    @Override // kotlinx.serialization.encoding.d
    public <T> void N(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.g<? super T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (g(r2, r3) == false) goto L6;
        h(r4, r5);
        return;
    }

    @Nullable
    protected final Tag O() {
        return (Tag) kotlin.collections.r.v0(this.a);
    }

    protected abstract Tag P(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    protected final Tag Q() {
        if ((!this.a.isEmpty()) == false) goto L7;
        ArrayList<Tag> r0 = this.a;
        return r0.remove(kotlin.collections.r.o(r0));
    L7:
        throw new SerializationException("No tag in stack for requested element");
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.d R(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        return kotlinx.serialization.encoding.f.a.a(this, r1, r2);
    }

    protected final void S(Tag r2) {
        this.a.add(r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void U(long r2) {
        u(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void Z(@NotNull kotlinx.serialization.descriptors.f r2, int r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        p(P(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void a0(char r2) {
        k(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if ((!this.a.isEmpty()) == false) goto L5;
        Q();
    L5:
        D(r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract <T> void e(@NotNull kotlinx.serialization.g<? super T> r1, T r2);

    @Override // kotlinx.serialization.encoding.f
    public final void f(byte r2) {
        j(Q(), r2);
    }

    @ExperimentalSerializationApi
    public <T> void h(@NotNull kotlinx.serialization.g<? super T> r1, @Nullable T r2) {
        kotlinx.serialization.encoding.f.a.c(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public <T> void h0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.g<? super T> r4, T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (g(r2, r3) == false) goto L6;
        e(r4, r5);
        return;
    }

    protected abstract void i(Tag r1, boolean r2);

    @Override // kotlinx.serialization.encoding.d
    public final void i0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, double r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        l(P(r2, r3), r4);
    }

    protected abstract void j(Tag r1, byte r2);

    protected abstract void k(Tag r1, char r2);

    protected abstract void l(Tag r1, double r2);

    protected abstract void m(Tag r1, @NotNull kotlinx.serialization.descriptors.f r2, int r3);

    @Override // kotlinx.serialization.encoding.f
    public final void n(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "enumDescriptor");
        m(Q(), r2, r3);
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public final kotlinx.serialization.encoding.f o(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return q(Q(), r2);
    }

    protected abstract void p(Tag r1, float r2);

    @NotNull
    protected kotlinx.serialization.encoding.f q(Tag r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        S(r2);
        return this;
    }

    @Override // kotlinx.serialization.encoding.d
    public final void r(@NotNull kotlinx.serialization.descriptors.f r2, int r3, char r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        k(P(r2, r3), r4);
    }

    protected abstract void s(Tag r1, int r2);

    @Override // kotlinx.serialization.encoding.d
    public final void t(@NotNull kotlinx.serialization.descriptors.f r2, int r3, byte r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        j(P(r2, r3), r4);
    }

    protected abstract void u(Tag r1, long r2);

    @Override // kotlinx.serialization.encoding.f
    public final void v(short r2) {
        z(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void w(boolean r2) {
        i(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void x(float r2) {
        p(Q(), r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void y(@NotNull kotlinx.serialization.descriptors.f r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        s(P(r2, r3), r4);
    }

    protected abstract void z(Tag r1, short r2);
}
