package kotlinx.serialization.protobuf.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class l extends ProtobufTaggedEncoder {

    @JvmField
    @NotNull
    protected final kotlinx.serialization.protobuf.a d;

    @NotNull
    private final p e;

    @JvmField
    @NotNull
    protected final kotlinx.serialization.descriptors.f f;

    public l(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull p r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "writer");
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    private final void G0(byte[] r6) {
        long r0 = q0();
        if (r0 != 19500) goto L5;
        this.e.g(r6);
        return;
    L5:
        this.e.h(r6, (int) (r0 & 2147483647L));
    }

    private final <T> void H0(kotlinx.serialization.g<? super T> r2, T r3) {
        b1 r4 = (b1) r2;
        kotlinx.serialization.c r5 = kotlinx.serialization.builtins.a.m(kotlinx.serialization.builtins.a.j(r4.m(), r4.n()));
        if (r3 == null) goto L7;
        r5.serialize(this, ((Map) r3).entrySet());
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<*, *>");
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void A0(long r4, int r6) {
        if (r4 != 19500) goto L5;
        this.e.m(r6);
        return;
    L5:
        this.e.n(r6, (int) (2147483647L & r4), d.c(r4));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void B0(long r4, long r6) {
        if (r4 != 19500) goto L5;
        this.e.o(r6);
        return;
    L5:
        this.e.p(r6, (int) (2147483647L & r4), d.c(r4));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void C0(long r1, short r3) {
        A0(r1, r3);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void D0(long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "value");
        if (r4 != 19500) goto L5;
        this.e.s(r6);
        return;
    L5:
        this.e.t(r6, (int) (r4 & 2147483647L));
    }

    @Override // kotlinx.serialization.encoding.d
    public boolean E(@NotNull kotlinx.serialization.descriptors.f r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "descriptor");
        return this.d.f();
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected long F0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return d.a(r2, r3);
    }

    @NotNull
    public kotlinx.serialization.encoding.d R(@NotNull kotlinx.serialization.descriptors.f r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "descriptor");
        kotlinx.serialization.descriptors.h r0 = r11.e();
        kotlinx.serialization.descriptors.i.b r1 = kotlinx.serialization.descriptors.i.b.a;
        if (Intrinsics.c(r0, r1) == false) goto L20;
        long r3 = o0();
        if (d.e(r3) == false) goto L10;
        if (d.d(r11.d(0)) == false) goto L10;
        return new j(this.d, this.e, o0(), r11, null, 16, null);
    L10:
        if (r3 != 19500) goto L13;
        this.e.m(r12);
    L13:
        if (Intrinsics.c(this.f.e(), r1) == false) goto L27;
        if (r3 == 19500) goto L27;
        if (Intrinsics.c(this.f, r11) == true) goto L27;
        return new g(this.d, this.e, r3, r11, null, 16, null);
    L27:
        return new r(this.d, this.e, r3, r11);
    L20:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.c.a) == false) goto L24;
        return new f(this.d, n0(), this.e, r11);
    L24:
        throw new SerializationException("This serial kind is not supported as collection: " + r11);
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.d.a();
    }

    @NotNull
    public kotlinx.serialization.encoding.d b(@NotNull kotlinx.serialization.descriptors.f r12) {
        Intrinsics.checkNotNullParameter(r12, "descriptor");
        kotlinx.serialization.descriptors.h r0 = r12.e();
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.b.a) == true) goto L5;
        boolean r2 = true;
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.a.a) == false) goto L13;
        boolean r1 = true;
    L14:
        if (r1 == true) goto L17;
        r2 = r0 instanceof kotlinx.serialization.descriptors.d;
    L17:
        if (r2 == false) goto L25;
        if (o0() != 19500) goto L33;
        if (Intrinsics.c(r12, this.f) == false) goto L33;
        return this;
    L33:
        return new h(this.d, o0(), this.e, null, r12, 8, null);
    L25:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.c.a) == false) goto L29;
        return new f(this.d, o0(), this.e, r12);
    L29:
        throw new SerializationException("This serial kind is not supported as structure: " + r12);
    L13:
        r1 = Intrinsics.c(r0, kotlinx.serialization.descriptors.i.d.a);
        goto L14
    L5:
        if (d.d(r12.d(0)) == false) goto L31;
        if (d.e(o0()) == false) goto L31;
        return new j(this.d, this.e, o0(), r12, null, 16, null);
    L31:
        return new r(this.d, this.e, o0(), r12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder, kotlinx.serialization.encoding.f
    public <T> void e(@NotNull kotlinx.serialization.g<? super T> r3, T r4) {
        Intrinsics.checkNotNullParameter(r3, "serializer");
        if ((r3 instanceof b1) == false) goto L6;
        H0(r3, r4);
        return;
    L6:
        if (Intrinsics.c(r3.getDescriptor(), kotlinx.serialization.builtins.a.c().getDescriptor()) == false) goto L11;
        if (r4 == 0) goto L10;
        G0((byte[]) r4);
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
    L11:
        r3.serialize(this, r4);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void t0(long r1, boolean r3) {
        A0(r1, r3 ? 1 : 0);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void u0(long r1, byte r3) {
        A0(r1, r3);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void v0(long r1, char r3) {
        A0(r1, r3);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void w0(long r4, double r6) {
        if (r4 != 19500) goto L5;
        this.e.i(r6);
        return;
    L5:
        this.e.j(r6, (int) (r4 & 2147483647L));
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void x0(long r5, @NotNull kotlinx.serialization.descriptors.f r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "enumDescriptor");
        if (r5 != 19500) goto L5;
        this.e.m(d.b(r7, r8, true));
        return;
    L5:
        this.e.n(d.b(r7, r8, true), (int) (r5 & 2147483647L), ProtoIntegerType.DEFAULT);
    }

    @Override // kotlinx.serialization.protobuf.internal.ProtobufTaggedEncoder
    protected void y0(long r4, float r6) {
        if (r4 != 19500) goto L5;
        this.e.k(r6);
        return;
    L5:
        this.e.l(r6, (int) (r4 & 2147483647L));
    }
}
