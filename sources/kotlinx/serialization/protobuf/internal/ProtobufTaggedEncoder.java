package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class ProtobufTaggedEncoder extends n implements kotlinx.serialization.encoding.f, kotlinx.serialization.encoding.d {

    @NotNull
    private NullableMode c;

    @Metadata
    private static final enum NullableMode extends Enum<NullableMode> {
        private static final /* synthetic */ NullableMode[] $VALUES = null;
        public static final NullableMode ACCEPTABLE = null;
        public static final NullableMode COLLECTION = null;
        public static final NullableMode NOT_NULL = null;
        public static final NullableMode OPTIONAL = null;

        private static final /* synthetic */ NullableMode[] $values() {
            return new NullableMode[]{ACCEPTABLE, OPTIONAL, COLLECTION, NOT_NULL};
        }

        static {
            ACCEPTABLE = new NullableMode("ACCEPTABLE", 0);
            OPTIONAL = new NullableMode("OPTIONAL", 1);
            COLLECTION = new NullableMode("COLLECTION", 2);
            NOT_NULL = new NullableMode("NOT_NULL", 3);
            $VALUES = $values();
        }

        private NullableMode(String r1, int r2) {
            super(r1, r2);
        }

        public static NullableMode valueOf(String r1) {
            return (NullableMode) Enum.valueOf(NullableMode.class, r1);
        }

        public static NullableMode[] values() {
            return (NullableMode[]) $VALUES.clone();
        }
    }

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NullableMode.values().length];
            r0[NullableMode.OPTIONAL.ordinal()] = 1;
            r0[NullableMode.COLLECTION.ordinal()] = 2;
            r0[NullableMode.NOT_NULL.ordinal()] = 3;
            a = r0;
        }
    }

    public ProtobufTaggedEncoder() {
        this.c = NullableMode.NOT_NULL;
    }

    protected abstract void A0(long r1, int r3);

    @Override // kotlinx.serialization.encoding.d
    public final void B(@NotNull kotlinx.serialization.descriptors.f r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        t0(F0(r2, r3), r4);
    }

    protected abstract void B0(long r1, long r3);

    @Override // kotlinx.serialization.encoding.d
    public final void C(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "value");
        D0(F0(r2, r3), r4);
    }

    protected abstract void C0(long r1, short r3);

    protected abstract void D0(long r1, @NotNull String r3);

    protected void E0(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
    }

    protected abstract long F0(@NotNull kotlinx.serialization.descriptors.f r1, int r2);

    @Override // kotlinx.serialization.encoding.f
    public final void G(int r3) {
        A0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void H(@NotNull kotlinx.serialization.descriptors.f r2, int r3, short r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        C0(F0(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void I(@NotNull kotlinx.serialization.descriptors.f r2, int r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        B0(F0(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void J(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        D0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.d
    @NotNull
    public kotlinx.serialization.encoding.f K(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        return z0(F0(r3, r4), r3.d(r4));
    }

    @Override // kotlinx.serialization.encoding.f
    public final void L(double r3) {
        w0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.d
    public final <T> void N(@NotNull kotlinx.serialization.descriptors.f r3, int r4, @NotNull kotlinx.serialization.g<? super T> r5, @Nullable T r6) {
        Intrinsics.checkNotNullParameter(r3, "descriptor");
        Intrinsics.checkNotNullParameter(r5, "serializer");
        kotlinx.serialization.descriptors.h r0 = r3.d(r4).e();
        if (r3.j(r4) == false) goto L6;
        NullableMode r1 = NullableMode.OPTIONAL;
    L12:
        this.c = r1;
        r0(F0(r3, r4));
        s0(r5, r6);
        return;
    L6:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.c.a) == false) goto L8;
    L11:
        r1 = NullableMode.COLLECTION;
        goto L12
    L8:
        if (Intrinsics.c(r0, kotlinx.serialization.descriptors.i.b.a) == true) goto L11;
        r1 = NullableMode.ACCEPTABLE;
        goto L12
    }

    @Override // kotlinx.serialization.encoding.f
    public final void U(long r3) {
        B0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void X() {
        NullableMode r0 = this.c;
        if (r0 == NullableMode.ACCEPTABLE) goto L16;
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L7;
        String r2 = "'null' is not supported for optional properties in ProtoBuf";
    L15:
        throw new SerializationException(r2);
    L7:
        if (r1 != 2) goto L9;
        r2 = "'null' is not supported for collection types in ProtoBuf";
        goto L15
    L9:
        if (r1 == 3) goto L11;
        r2 = "'null' is not supported in ProtoBuf";
        goto L15
    L11:
        r2 = "'null' is not allowed for not-null properties";
        goto L15
    }

    @Override // kotlinx.serialization.encoding.d
    public final void Z(@NotNull kotlinx.serialization.descriptors.f r2, int r3, float r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        y0(F0(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void a0(char r3) {
        v0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.f
    @ExperimentalSerializationApi
    public void b0() {
        kotlinx.serialization.encoding.f.a.b(this);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void c(@NotNull kotlinx.serialization.descriptors.f r2) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        if (this.b < 0) goto L5;
        p0();
    L5:
        E0(r2);
    }

    @Override // kotlinx.serialization.encoding.f
    public abstract <T> void e(@NotNull kotlinx.serialization.g<? super T> r1, T r2);

    @Override // kotlinx.serialization.encoding.f
    public final void f(byte r3) {
        u0(q0(), r3);
    }

    @Override // kotlinx.serialization.encoding.d
    public final <T> void h0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, @NotNull kotlinx.serialization.g<? super T> r4, T r5) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        Intrinsics.checkNotNullParameter(r4, "serializer");
        this.c = NullableMode.NOT_NULL;
        r0(F0(r2, r3));
        e(r4, r5);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void i0(@NotNull kotlinx.serialization.descriptors.f r2, int r3, double r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        w0(F0(r2, r3), r4);
    }

    @Override // kotlinx.serialization.encoding.f
    public final void n(@NotNull kotlinx.serialization.descriptors.f r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "enumDescriptor");
        x0(q0(), r3, r4);
    }

    @Override // kotlinx.serialization.encoding.f
    @NotNull
    public kotlinx.serialization.encoding.f o(@NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r3, "inlineDescriptor");
        return z0(p0(), r3);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void r(@NotNull kotlinx.serialization.descriptors.f r2, int r3, char r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        v0(F0(r2, r3), r4);
    }

    @ExperimentalSerializationApi
    public <T> void s0(@NotNull kotlinx.serialization.g<? super T> r1, @Nullable T r2) {
        kotlinx.serialization.encoding.f.a.c(this, r1, r2);
    }

    @Override // kotlinx.serialization.encoding.d
    public final void t(@NotNull kotlinx.serialization.descriptors.f r2, int r3, byte r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        u0(F0(r2, r3), r4);
    }

    protected abstract void t0(long r1, boolean r3);

    protected abstract void u0(long r1, byte r3);

    @Override // kotlinx.serialization.encoding.f
    public final void v(short r3) {
        C0(q0(), r3);
    }

    protected abstract void v0(long r1, char r3);

    @Override // kotlinx.serialization.encoding.f
    public final void w(boolean r3) {
        t0(q0(), r3);
    }

    protected abstract void w0(long r1, double r3);

    @Override // kotlinx.serialization.encoding.f
    public final void x(float r3) {
        y0(q0(), r3);
    }

    protected abstract void x0(long r1, @NotNull kotlinx.serialization.descriptors.f r3, int r4);

    @Override // kotlinx.serialization.encoding.d
    public final void y(@NotNull kotlinx.serialization.descriptors.f r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "descriptor");
        A0(F0(r2, r3), r4);
    }

    protected abstract void y0(long r1, float r3);

    @NotNull
    protected kotlinx.serialization.encoding.f z0(long r2, @NotNull kotlinx.serialization.descriptors.f r4) {
        Intrinsics.checkNotNullParameter(r4, "inlineDescriptor");
        r0(r2);
        return this;
    }
}
