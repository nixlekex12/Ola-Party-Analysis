package kotlinx.serialization.protobuf.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.c0;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class ProtobufDecoder extends o {

    @JvmField
    @NotNull
    protected final kotlinx.serialization.protobuf.a c;

    @JvmField
    @NotNull
    protected final m d;

    @JvmField
    @NotNull
    protected final kotlinx.serialization.descriptors.f e;

    @Nullable
    private int[] f;

    @Nullable
    private Map<Integer, Integer> g;
    private boolean h;

    @NotNull
    private final c0 i;

    public ProtobufDecoder(@NotNull kotlinx.serialization.protobuf.a r2, @NotNull m r3, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r2, "proto");
        Intrinsics.checkNotNullParameter(r3, "reader");
        Intrinsics.checkNotNullParameter(r4, "descriptor");
        this.c = r2;
        this.d = r3;
        this.e = r4;
        this.i = new c0(r4, new ProtobufDecoder$elementMarker$1(this));
        M0(r4);
    }

    public static final /* synthetic */ boolean F0(ProtobufDecoder r0, kotlinx.serialization.descriptors.f r1, int r2) {
        return r0.O0(r1, r2);
    }

    private final byte[] G0(byte[] r6) {
        long r0 = o0();
        m r1 = this.d;
        if (r0 != 19500) goto L5;
        byte[] r2 = r1.l();
    L6:
        if (r6 != null) goto L9;
        return r2;
    L9:
        return kotlin.collections.j.r(r6, r2);
    L5:
        r2 = r1.k();
        goto L6
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.LinkedHashMap, java.util.Map] */
    private final <T> T H0(kotlinx.serialization.b<T> r3, T r4) {
        b1 r5 = (b1) r3;
        kotlinx.serialization.c r6 = kotlinx.serialization.builtins.a.j(r5.m(), r5.n());
        Set r1 = null;
        if ((r4 instanceof Map) == false) goto L5;
        Map r7 = (Map) r4;
    L6:
        if (r7 == null) goto L8;
        r1 = r7.entrySet();
    L8:
        Set r8 = (Set) new v0(r6).f(this, r1);
        ?? r0 = (T) new LinkedHashMap(kotlin.ranges.l.c(j0.d(kotlin.collections.r.w(r8, 10)), 16));
        Iterator<T> r9 = r8.iterator();
    L10:
        if (r9.hasNext() == false) goto L12;
        Map.Entry r10 = (Map.Entry) r9.next();
        r0.put(r10.getKey(), r10.getValue());
        goto L10
    L12:
        return r0;
    L5:
        r7 = null;
        goto L6
    }

    private final int I0(kotlinx.serialization.descriptors.f r2, int r3) {
        if (r3 >= r2.f()) goto L8;
        if (d.b(r2, r3, true) != r3) goto L8;
        return r3;
    L8:
        return J0(r2, r3);
    }

    private final int J0(kotlinx.serialization.descriptors.f r4, int r5) {
        int r0 = r4.f();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (d.b(r4, r1, true) == r5) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L9:
        throw new ProtobufDecodingException(r5 + " is not among valid " + this.e.i() + " enum proto numbers");
    }

    private final int K0(int r3) {
        int[] r0 = this.f;
        if (r0 == null) goto L11;
        if (r3 >= 0) goto L6;
    L8:
        return -1;
    L6:
        if (r3 > kotlin.collections.j.I(r0)) goto L8;
        return r0[r3];
    L11:
        return L0(r3);
    }

    private final int L0(int r2) {
        Map<Integer, Integer> r0 = this.g;
        Intrinsics.e(r0);
        Integer r3 = r0.get(Integer.valueOf(r2));
        if (r3 != null) goto L6;
        r3 = -1;
    L6:
        return r3.intValue();
    }

    private final void N0(kotlinx.serialization.descriptors.f r6, int r7) {
        HashMap r0 = new HashMap(r7);
        int r2 = 0;
    L3:
        if (r2 >= r7) goto L5;
        Integer r3 = Integer.valueOf(r2);
        r0.put(Integer.valueOf(d.b(r6, r2, false)), r3);
        r2 = r2 + 1;
        goto L3
    L5:
        this.g = r0;
    }

    private final boolean O0(kotlinx.serialization.descriptors.f r4, int r5) {
        if (r4.j(r5) == true) goto L15;
        kotlinx.serialization.descriptors.f r6 = r4.d(r5);
        kotlinx.serialization.descriptors.h r7 = r6.e();
        if (Intrinsics.c(r7, kotlinx.serialization.descriptors.i.c.a) == false) goto L7;
    L13:
        this.h = false;
        return true;
    L7:
        if (Intrinsics.c(r7, kotlinx.serialization.descriptors.i.b.a) == true) goto L13;
        if (r6.b() == false) goto L15;
        this.h = true;
        return true;
    L15:
        return false;
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected int A0(long r4) {
        if (r4 != 19500) goto L6;
        return this.d.r();
    L6:
        return this.d.q(d.c(r4));
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected long B0(long r4) {
        if (r4 != 19500) goto L6;
        return this.d.v();
    L6:
        return this.d.t(d.c(r4));
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected short C0(long r1) {
        return (short) A0(r1);
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    @NotNull
    protected String D0(long r4) {
        m r5 = this.d;
        if (r4 != 19500) goto L6;
        return r5.x();
    L6:
        return r5.w();
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected long E0(@NotNull kotlinx.serialization.descriptors.f r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return d.a(r2, r3);
    }

    public final void M0(@NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r6, "descriptor");
        int r0 = r6.f();
        if (r0 >= 32) goto L12;
        int[] r1 = new int[r0 + 1];
        int r3 = 0;
    L5:
        if (r3 >= r0) goto L11;
        int r4 = d.b(r6, r3, false);
        if (r4 > r0) goto L9;
        r1[r4] = r3;
        r3 = r3 + 1;
        goto L5
    L9:
        N0(r6, r0);
        return;
    L11:
        this.f = r1;
        return;
    L12:
        N0(r6, r0);
    }

    @Override // kotlinx.serialization.encoding.c
    public int S(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    L3:
        int r3 = this.d.y();
        if (r3 == (-1)) goto L6;
        int r4 = K0(r3);
        if (r4 != (-1)) goto L10;
        this.d.z();
        goto L3
    L10:
        this.i.a(r4);
        return r4;
    L6:
        return this.i.d();
    }

    @Override // kotlinx.serialization.encoding.e, kotlinx.serialization.encoding.c
    @NotNull
    public kotlinx.serialization.modules.d a() {
        return this.c.a();
    }

    @Override // kotlinx.serialization.encoding.e
    @NotNull
    public kotlinx.serialization.encoding.c b(@NotNull kotlinx.serialization.descriptors.f r11) {
        Intrinsics.checkNotNullParameter(r11, "descriptor");
        kotlinx.serialization.descriptors.h r0 = r11.e();
        kotlinx.serialization.descriptors.i.b r1 = kotlinx.serialization.descriptors.i.b.a;
        boolean r6 = true;
        if (Intrinsics.c(r0, r1) == false) goto L19;
        long r7 = o0();
        if (Intrinsics.c(this.e.e(), r1) == false) goto L12;
        if (r7 == 19500) goto L12;
        if (Intrinsics.c(this.e, r11) == true) goto L12;
        m r2 = k.a(this.d, r7);
        r2.y();
        return new q(this.c, r2, ProtoIntegerType.DEFAULT.getSignature$kotlinx_serialization_protobuf() | ((long) 1), r11);
    L12:
        if (this.d.c != 2) goto L17;
        if (d.d(r11.d(0)) == false) goto L17;
        m r3 = new m(this.d.h());
        return new i(this.c, r3, r11);
    L17:
        return new q(this.c, this.d, r7, r11);
    L19:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.a.a) == false) goto L21;
        boolean r4 = true;
    L22:
        if (r4 == true) goto L25;
        r6 = r0 instanceof kotlinx.serialization.descriptors.d;
    L25:
        if (r6 == false) goto L34;
        long r5 = o0();
        if (r5 != 19500) goto L32;
        if (Intrinsics.c(this.e, r11) == false) goto L32;
        return this;
    L32:
        return new ProtobufDecoder(this.c, k.a(this.d, r5), r11);
    L34:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.c.a) == false) goto L38;
        return new e(this.c, k.b(this.d, o0()), o0(), r11);
    L38:
        throw new SerializationException("Primitives are not supported at top-level");
    L21:
        r4 = Intrinsics.c(r0, kotlinx.serialization.descriptors.i.d.a);
        goto L22
    }

    @Override // kotlinx.serialization.encoding.c
    public void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    @Override // kotlinx.serialization.protobuf.internal.o, kotlinx.serialization.encoding.e
    public boolean e0() {
        return !this.h;
    }

    @Override // kotlinx.serialization.encoding.e
    public <T> T j0(@NotNull kotlinx.serialization.b<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "deserializer");
        return (T) s0(r2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.protobuf.internal.o
    protected <T> T s0(@NotNull kotlinx.serialization.b<T> r3, @Nullable T r4) {
        Intrinsics.checkNotNullParameter(r3, "deserializer");
        if ((r3 instanceof b1) == false) goto L6;
        return (T) H0(r3, r4);
    L6:
        if (Intrinsics.c(r3.getDescriptor(), kotlinx.serialization.builtins.a.c().getDescriptor()) == false) goto L9;
        return (T) G0((byte[]) r4);
    L9:
        if ((r3 instanceof kotlinx.serialization.internal.a) == false) goto L12;
        return (T) ((kotlinx.serialization.internal.a) r3).f(this, r4);
    L12:
        return r3.deserialize(this);
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected boolean t0(long r3) {
        int r4 = A0(r3);
        if (r4 == 0) goto L8;
        if (r4 != 1) goto L7;
        return true;
    L7:
        throw new SerializationException("Unexpected boolean value: " + r4);
    L8:
        return false;
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected byte u0(long r1) {
        return (byte) A0(r1);
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected char v0(long r1) {
        return (char) A0(r1);
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected double w0(long r4) {
        m r5 = this.d;
        if (r4 != 19500) goto L6;
        return r5.n();
    L6:
        return r5.m();
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected int x0(long r2, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "enumDescription");
        return I0(r4, A0(r2));
    }

    @Override // kotlinx.serialization.protobuf.internal.o
    protected float y0(long r4) {
        m r5 = this.d;
        if (r4 != 19500) goto L6;
        return r5.p();
    L6:
        return r5.o();
    }
}
