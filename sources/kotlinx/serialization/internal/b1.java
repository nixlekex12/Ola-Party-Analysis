package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@InternalSerializationApi
public abstract class b1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    @NotNull
    private final kotlinx.serialization.c<Key> a;

    @NotNull
    private final kotlinx.serialization.c<Value> b;

    private b1(kotlinx.serialization.c<Key> r2, kotlinx.serialization.c<Value> r3) {
        super(null);
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ b1(kotlinx.serialization.c r1, kotlinx.serialization.c r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void g(kotlinx.serialization.encoding.c r1, Object r2, int r3, int r4) {
        o(r1, (Map) r2, r3, r4);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public abstract kotlinx.serialization.descriptors.f getDescriptor();

    @Override // kotlinx.serialization.internal.a
    public /* bridge */ /* synthetic */ void h(kotlinx.serialization.encoding.c r1, int r2, Object r3, boolean r4) {
        p(r1, r2, (Map) r3, r4);
    }

    @NotNull
    public final kotlinx.serialization.c<Key> m() {
        return this.a;
    }

    @NotNull
    public final kotlinx.serialization.c<Value> n() {
        return this.b;
    }

    protected final void o(@NotNull kotlinx.serialization.encoding.c r5, @NotNull Builder r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "decoder");
        Intrinsics.checkNotNullParameter(r6, "builder");
        if (r8 < 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L17;
        kotlin.ranges.g r9 = kotlin.ranges.l.n(kotlin.ranges.l.o(0, r8 * 2), 2);
        int r2 = r9.d();
        int r3 = r9.e();
        int r10 = r9.f();
        if (r10 <= 0) goto L10;
        if (r2 > r3) goto L10;
    L12:
        p(r5, r7 + r2, r6, false);
        if (r2 == r3) goto L21;
        r2 = r2 + r10;
        goto L12
    L21:
        return;
    L10:
        if (r10 >= 0) goto L15;
        if (r3 <= r2) goto L12;
        return;
    L15:
        return;
    L17:
        throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
    L5:
        r1 = false;
        goto L6
    }

    protected final void p(@NotNull kotlinx.serialization.encoding.c r9, int r10, @NotNull Builder r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r9, "decoder");
        Intrinsics.checkNotNullParameter(r11, "builder");
        Object r0 = kotlinx.serialization.encoding.c.a.c(r9, getDescriptor(), r10, this.a, null, 8, null);
        boolean r1 = true;
        if (r12 == false) goto L12;
        int r13 = r9.S(getDescriptor());
        if (r13 == (r10 + 1)) goto L8;
        r1 = false;
    L8:
        if (r1 == false) goto L11;
    L13:
        int r3 = r13;
        if (r11.containsKey(r0) == true) goto L16;
    L18:
        Object r14 = kotlinx.serialization.encoding.c.a.c(r9, getDescriptor(), r3, this.b, null, 8, null);
    L19:
        r11.put(r0, r14);
        return;
    L16:
        if ((this.b.getDescriptor().e() instanceof kotlinx.serialization.descriptors.e) == true) goto L18;
        r14 = r9.z(getDescriptor(), r3, this.b, kotlin.collections.j0.i(r11, r0));
        goto L19
    L11:
        throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + r10 + ", returned index for value: " + r13).toString());
    L12:
        r13 = r10 + 1;
        goto L13
    }

    @Override // kotlinx.serialization.g
    public void serialize(@NotNull kotlinx.serialization.encoding.f r8, Collection r9) {
        Intrinsics.checkNotNullParameter(r8, "encoder");
        int r0 = e(r9);
        kotlinx.serialization.descriptors.f r1 = getDescriptor();
        kotlinx.serialization.encoding.d r10 = r8.R(r1, r0);
        Iterator<Map.Entry<? extends Key, ? extends Value>> r11 = d(r9);
        int r2 = 0;
    L4:
        if (r11.hasNext() == false) goto L6;
        Map.Entry<? extends Key, ? extends Value> r3 = r11.next();
        Key r4 = r3.getKey();
        Value r5 = r3.getValue();
        int r6 = r2 + 1;
        r10.h0(getDescriptor(), r2, m(), r4);
        r10.h0(getDescriptor(), r6, n(), r5);
        r2 = r6 + 1;
        goto L4
    L6:
        r10.c(r1);
    }
}
