package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.n1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public abstract class p1<Element, Array, Builder extends n1<Array>> extends u<Element, Array, Builder> {

    @NotNull
    private final kotlinx.serialization.descriptors.f b;

    public p1(@NotNull kotlinx.serialization.c<Element> r2) {
        Intrinsics.checkNotNullParameter(r2, "primitiveSerializer");
        super(r2, null);
        this.b = new o1(r2.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object a() {
        return o();
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ int b(Object r1) {
        return p((n1) r1);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void c(Object r1, int r2) {
        q((n1) r1, r2);
    }

    @Override // kotlinx.serialization.internal.a
    @NotNull
    protected final Iterator<Element> d(Array r2) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    @Override // kotlinx.serialization.internal.a, kotlinx.serialization.b
    public final Array deserialize(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        return f(r2, null);
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public final kotlinx.serialization.descriptors.f getDescriptor() {
        return this.b;
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ Object l(Object r1) {
        return t((n1) r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.u
    public /* bridge */ /* synthetic */ void n(Object r1, int r2, Object r3) {
        s((n1) r1, r2, r3);
    }

    @NotNull
    protected final Builder o() {
        return k(r());
    }

    protected final int p(@NotNull Builder r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.d();
    }

    protected final void q(@NotNull Builder r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.b(r3);
    }

    protected abstract Array r();

    protected final void s(@NotNull Builder r1, int r2, Element r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    @Override // kotlinx.serialization.internal.u, kotlinx.serialization.g
    public final void serialize(@NotNull kotlinx.serialization.encoding.f r3, Array r4) {
        Intrinsics.checkNotNullParameter(r3, "encoder");
        int r0 = e(r4);
        kotlinx.serialization.descriptors.f r1 = this.b;
        kotlinx.serialization.encoding.d r5 = r3.R(r1, r0);
        u(r5, r4, r0);
        r5.c(r1);
    }

    protected final Array t(@NotNull Builder r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return (Array) r2.a();
    }

    protected abstract void u(@NotNull kotlinx.serialization.encoding.d r1, Array r2, int r3);
}
