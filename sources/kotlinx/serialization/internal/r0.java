package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@PublishedApi
public abstract class r0<K, V, R> implements kotlinx.serialization.c<R> {

    @NotNull
    private final kotlinx.serialization.c<K> a;

    @NotNull
    private final kotlinx.serialization.c<V> b;

    private r0(kotlinx.serialization.c<K> r1, kotlinx.serialization.c<V> r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ r0(kotlinx.serialization.c r1, kotlinx.serialization.c r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    protected abstract K a(R r1);

    protected abstract V b(R r1);

    protected abstract R c(K r1, V r2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.b
    public R deserialize(@NotNull kotlinx.serialization.encoding.e r10) {
        Intrinsics.checkNotNullParameter(r10, "decoder");
        kotlinx.serialization.encoding.c r11 = r10.b(getDescriptor());
        if (r11.m() == true) goto L5;
        Object r0 = b2.a();
        Object r8 = b2.a();
    L7:
        int r1 = r11.S(getDescriptor());
        if (r1 == (-1)) goto L16;
        if (r1 != 0) goto L11;
        r0 = kotlinx.serialization.encoding.c.a.c(r11, getDescriptor(), 0, this.a, null, 8, null);
        goto L7
    L11:
        if (r1 != 1) goto L14;
        r8 = kotlinx.serialization.encoding.c.a.c(r11, getDescriptor(), 1, this.b, null, 8, null);
        goto L7
    L14:
        throw new SerializationException("Invalid index: " + r1);
    L16:
        r11.c(getDescriptor());
        if (r0 == b2.a()) goto L25;
        if (r8 == b2.a()) goto L23;
        return (R) c(r0, r8);
    L23:
        throw new SerializationException("Element 'value' is missing");
    L25:
        throw new SerializationException("Element 'key' is missing");
    L5:
        return (R) c(kotlinx.serialization.encoding.c.a.c(r11, getDescriptor(), 0, this.a, null, 8, null), kotlinx.serialization.encoding.c.a.c(r11, getDescriptor(), 1, this.b, null, 8, null));
    }

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r5, R r6) {
        Intrinsics.checkNotNullParameter(r5, "encoder");
        kotlinx.serialization.encoding.d r7 = r5.b(getDescriptor());
        r7.h0(getDescriptor(), 0, this.a, a(r6));
        r7.h0(getDescriptor(), 1, this.b, b(r6));
        r7.c(getDescriptor());
    }
}
