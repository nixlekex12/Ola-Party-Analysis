package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.text.x;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.internal.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
final class o implements kotlinx.serialization.c<n> {

    @NotNull
    public static final o a = null;

    @NotNull
    private static final kotlinx.serialization.descriptors.f b = null;

    static {
        a = new o();
        b = SerialDescriptorsKt.a("kotlinx.serialization.json.JsonLiteral", kotlinx.serialization.descriptors.e.i.a);
    }

    private o() {
    }

    @NotNull
    public n a(@NotNull kotlinx.serialization.encoding.e r4) {
        Intrinsics.checkNotNullParameter(r4, "decoder");
        g r5 = j.d(r4).O();
        if ((r5 instanceof n) == false) goto L7;
        return (n) r5;
    L7:
        throw w.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + z.b(r5.getClass()), r5.toString());
    }

    public void b(@NotNull kotlinx.serialization.encoding.f r3, @NotNull n r4) {
        Intrinsics.checkNotNullParameter(r3, "encoder");
        Intrinsics.checkNotNullParameter(r4, "value");
        j.c(r3);
        if (r4.d() == false) goto L6;
        r3.J(r4.a());
        return;
    L6:
        Long r0 = i.n(r4);
        if (r0 == null) goto L10;
        r3.U(r0.longValue());
        return;
    L10:
        kotlin.t r1 = x.h(r4.a());
        if (r1 == null) goto L14;
        long r2 = r1.f();
        r3.o(kotlinx.serialization.builtins.a.w(kotlin.t.b).getDescriptor()).U(r2);
        return;
    L14:
        Double r5 = i.h(r4);
        if (r5 == null) goto L18;
        r3.L(r5.doubleValue());
        return;
    L18:
        Boolean r6 = i.e(r4);
        if (r6 == null) goto L22;
        r3.w(r6.booleanValue());
        return;
    L22:
        r3.J(r4.a());
    }

    @Override // kotlinx.serialization.b
    public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
        return a(r1);
    }

    @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.g
    public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
        b(r1, (n) r2);
    }
}
