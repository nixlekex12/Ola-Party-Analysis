package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public final class TripleSerializer<A, B, C> implements kotlinx.serialization.c<Triple<? extends A, ? extends B, ? extends C>> {

    @NotNull
    private final kotlinx.serialization.c<A> a;

    @NotNull
    private final kotlinx.serialization.c<B> b;

    @NotNull
    private final kotlinx.serialization.c<C> c;

    @NotNull
    private final kotlinx.serialization.descriptors.f d;

    public TripleSerializer(@NotNull kotlinx.serialization.c<A> r2, @NotNull kotlinx.serialization.c<B> r3, @NotNull kotlinx.serialization.c<C> r4) {
        Intrinsics.checkNotNullParameter(r2, "aSerializer");
        Intrinsics.checkNotNullParameter(r3, "bSerializer");
        Intrinsics.checkNotNullParameter(r4, "cSerializer");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = SerialDescriptorsKt.b("kotlin.Triple", new kotlinx.serialization.descriptors.f[0], new TripleSerializer$descriptor$1(this));
    }

    public static final /* synthetic */ kotlinx.serialization.c a(TripleSerializer r0) {
        return r0.a;
    }

    public static final /* synthetic */ kotlinx.serialization.c b(TripleSerializer r0) {
        return r0.b;
    }

    public static final /* synthetic */ kotlinx.serialization.c c(TripleSerializer r0) {
        return r0.c;
    }

    private final Triple<A, B, C> d(kotlinx.serialization.encoding.c r10) {
        Object r0 = kotlinx.serialization.encoding.c.a.c(r10, getDescriptor(), 0, this.a, null, 8, null);
        Object r1 = kotlinx.serialization.encoding.c.a.c(r10, getDescriptor(), 1, this.b, null, 8, null);
        Object r2 = kotlinx.serialization.encoding.c.a.c(r10, getDescriptor(), 2, this.c, null, 8, null);
        r10.c(getDescriptor());
        return new Triple(r0, r1, r2);
    }

    private final Triple<A, B, C> e(kotlinx.serialization.encoding.c r12) {
        Object r0 = b2.a();
        Object r1 = b2.a();
        Object r2 = b2.a();
    L3:
        int r3 = r12.S(getDescriptor());
        if (r3 == (-1)) goto L15;
        if (r3 != 0) goto L7;
        r0 = kotlinx.serialization.encoding.c.a.c(r12, getDescriptor(), 0, this.a, null, 8, null);
        goto L3
    L7:
        if (r3 != 1) goto L9;
        r1 = kotlinx.serialization.encoding.c.a.c(r12, getDescriptor(), 1, this.b, null, 8, null);
        goto L3
    L9:
        if (r3 != 2) goto L12;
        r2 = kotlinx.serialization.encoding.c.a.c(r12, getDescriptor(), 2, this.c, null, 8, null);
        goto L3
    L12:
        throw new SerializationException("Unexpected index " + r3);
    L15:
        r12.c(getDescriptor());
        if (r0 == b2.a()) goto L28;
        if (r1 == b2.a()) goto L26;
        if (r2 == b2.a()) goto L24;
        return new Triple(r0, r1, r2);
    L24:
        throw new SerializationException("Element 'third' is missing");
    L26:
        throw new SerializationException("Element 'second' is missing");
    L28:
        throw new SerializationException("Element 'first' is missing");
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return f(r1);
    }

    @NotNull
    public Triple<A, B, C> f(@NotNull kotlinx.serialization.encoding.e r2) {
        Intrinsics.checkNotNullParameter(r2, "decoder");
        kotlinx.serialization.encoding.c r3 = r2.b(getDescriptor());
        if (r3.m() == false) goto L7;
        return d(r3);
    L7:
        return e(r3);
    }

    public void g(@NotNull kotlinx.serialization.encoding.f r5, @NotNull Triple<? extends A, ? extends B, ? extends C> r6) {
        Intrinsics.checkNotNullParameter(r5, "encoder");
        Intrinsics.checkNotNullParameter(r6, "value");
        kotlinx.serialization.encoding.d r7 = r5.b(getDescriptor());
        r7.h0(getDescriptor(), 0, this.a, r6.getFirst());
        r7.h0(getDescriptor(), 1, this.b, r6.getSecond());
        r7.h0(getDescriptor(), 2, this.c, r6.getThird());
        r7.c(getDescriptor());
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.d;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        g(r1, (Triple) r2);
    }
}
