package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@ExperimentalSerializationApi
public abstract class b implements f, d {
    public b() {
    }

    @Override // kotlinx.serialization.encoding.d
    public final void B(@NotNull kotlinx.serialization.descriptors.f r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        w(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.d
    public final void C(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "value");
        if (g(r2, r3) == false) goto L6;
        J(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.d
    @ExperimentalSerializationApi
    public boolean E(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        return d.a.a(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract void G(int r1);

    @Override // kotlinx.serialization.encoding.d
    public final void H(@NotNull kotlinx.serialization.descriptors.f r2, int r3, short r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        v(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.d
    public final void I(@NotNull kotlinx.serialization.descriptors.f r2, int r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        U(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.f
    public void J(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        i(r2);
    }

    @Override // kotlinx.serialization.encoding.d
    @NotNull
    public final f K(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        return o(r2.d(r3));
    L6:
        return e1.a;
    }

    @Override // kotlinx.serialization.encoding.f
    public void L(double r1) {
        i(Double.valueOf(r1));
    }

    @Override // kotlinx.serialization.encoding.d
    public <T> void N(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull g<? super T> r4, @Nullable T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (g(r2, r3) == false) goto L6;
        h(r4, r5);
        return;
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public d R(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        return f.a.a(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract void U(long r1);

    @Override // kotlinx.serialization.encoding.f
    public void X() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.d
    public final void Z(@NotNull kotlinx.serialization.descriptors.f r2, int r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        x(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.f
    public void a0(char r1) {
        i(Character.valueOf(r1));
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public d b(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.f
    @ExperimentalSerializationApi
    public void b0() {
        f.a.b(this);
    }

    @Override // kotlinx.serialization.encoding.d
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.f
    public <T> void e(@NotNull g<? super T> r1, T r2) {
        f.a.d(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract void f(byte r1);

    public boolean g(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return true;
    }

    @ExperimentalSerializationApi
    public <T> void h(@NotNull g<? super T> r1, @Nullable T r2) {
        f.a.c(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public <T> void h0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull g<? super T> r4, T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        if (g(r2, r3) == false) goto L6;
        e(r4, r5);
        return;
    }

    public void i(@NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        throw new SerializationException("Non-serializable " + z.b(r4.getClass()) + " is not supported by " + z.b(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.d
    public final void i0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, double r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        L(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.f
    public void n(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "enumDescriptor");
        i(Integer.valueOf(r3));
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public f o(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.d
    public final void r(@NotNull kotlinx.serialization.descriptors.f r2, int r3, char r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        a0(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.d
    public final void t(@NotNull kotlinx.serialization.descriptors.f r2, int r3, byte r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        f(r4);
        return;
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract void v(short r1);

    @Override // kotlinx.serialization.encoding.f
    public void w(boolean r1) {
        i(Boolean.valueOf(r1));
    }

    @Override // kotlinx.serialization.encoding.f
    public void x(float r1) {
        i(Float.valueOf(r1));
    }

    @Override // kotlinx.serialization.encoding.d
    public final void y(@NotNull kotlinx.serialization.descriptors.f r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (g(r2, r3) == false) goto L6;
        G(r4);
        return;
    }
}
