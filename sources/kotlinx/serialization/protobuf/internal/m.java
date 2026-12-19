package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m {

    @NotNull
    private final kotlinx.serialization.protobuf.internal.a a;

    @JvmField
    public int b;

    @JvmField
    public int c;
    private boolean d;
    private int e;

    @Metadata
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ProtoIntegerType.values().length];
            r0[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            r0[ProtoIntegerType.SIGNED.ordinal()] = 2;
            r0[ProtoIntegerType.FIXED.ordinal()] = 3;
            a = r0;
        }
    }

    public m(@NotNull kotlinx.serialization.protobuf.internal.a r2) {
        Intrinsics.checkNotNullParameter(r2, "input");
        this.a = r2;
        this.b = -1;
        this.c = -1;
    }

    private final int A(int r2) {
        if (r2 != (-1)) goto L5;
        this.b = -1;
        this.c = -1;
        return -1;
    L5:
        int r0 = r2 >>> 3;
        this.b = r0;
        this.c = r2 & 7;
        return r0;
    }

    private final void a(int r4) {
        if (r4 < 0) goto L5;
        return;
    L5:
        throw new ProtobufDecodingException("Unexpected negative length: " + r4);
    }

    private final int b(ProtoIntegerType r3) {
        int r4 = a.a[r3.ordinal()];
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L15;
        if (r4 != 3) goto L10;
        return s();
    L10:
        throw new NoWhenBranchMatchedException();
    L15:
        return e(this.a);
    L13:
        return (int) this.a.i(false);
    }

    static /* synthetic */ int c(m r0, ProtoIntegerType r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = ProtoIntegerType.DEFAULT;
    L6:
        return r0.b(r1);
    }

    private final long d(ProtoIntegerType r3) {
        int r4 = a.a[r3.ordinal()];
        if (r4 == 1) goto L13;
        if (r4 == 2) goto L15;
        if (r4 != 3) goto L10;
        return u();
    L10:
        throw new NoWhenBranchMatchedException();
    L15:
        return f(this.a);
    L13:
        return this.a.i(false);
    }

    private final int e(kotlinx.serialization.protobuf.internal.a r3) {
        int r4 = r3.g();
        int r0 = (((r4 << 31) >> 31) ^ r4) >> 1;
        return (r4 & Integer.MIN_VALUE) ^ r0;
    }

    private final long f(kotlinx.serialization.protobuf.internal.a r7) {
        long r0 = r7.i(false);
        long r2 = (((r0 << 63) >> 63) ^ r0) >> 1;
        return (r0 & Long.MIN_VALUE) ^ r2;
    }

    private final int s() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= 4) goto L6;
        r1 = r1 | ((this.a.d() & 255) << (r0 * 8));
        r0 = r0 + 1;
        goto L4
    L6:
        return r1;
    }

    private final long u() {
        long r0 = 0;
        int r2 = 0;
    L4:
        if (r2 >= 8) goto L6;
        r0 = r0 | (((long) (this.a.d() & 255)) << (r2 * 8));
        r2 = r2 + 1;
        goto L4
    L6:
        return r0;
    }

    public final boolean g() {
        if (this.d == false) goto L5;
    L7:
        return false;
    L5:
        if (this.a.c() != 0) goto L7;
        return true;
    }

    @NotNull
    public final kotlinx.serialization.protobuf.internal.a h() {
        if (this.c != 2) goto L7;
        return i();
    L7:
        throw new ProtobufDecodingException("Expected wire type 2, but found " + this.c);
    }

    @NotNull
    public final kotlinx.serialization.protobuf.internal.a i() {
        int r0 = c(this, null, 1, null);
        a(r0);
        return this.a.k(r0);
    }

    public final void j() {
        this.d = true;
        int r0 = (this.b << 3) | this.c;
        A(this.e);
        this.e = r0;
    }

    @NotNull
    public final byte[] k() {
        if (this.c != 2) goto L7;
        return l();
    L7:
        throw new ProtobufDecodingException("Expected wire type 2, but found " + this.c);
    }

    @NotNull
    public final byte[] l() {
        int r0 = c(this, null, 1, null);
        a(r0);
        return this.a.e(r0);
    }

    public final double m() {
        if (this.c != 1) goto L7;
        kotlin.jvm.internal.r r0 = kotlin.jvm.internal.r.a;
        return Double.longBitsToDouble(u());
    L7:
        throw new ProtobufDecodingException("Expected wire type 1, but found " + this.c);
    }

    public final double n() {
        kotlin.jvm.internal.r r0 = kotlin.jvm.internal.r.a;
        return Double.longBitsToDouble(u());
    }

    public final float o() {
        if (this.c != 5) goto L7;
        s r0 = s.a;
        return Float.intBitsToFloat(s());
    L7:
        throw new ProtobufDecodingException("Expected wire type 5, but found " + this.c);
    }

    public final float p() {
        s r0 = s.a;
        return Float.intBitsToFloat(s());
    }

    public final int q(@NotNull ProtoIntegerType r4) {
        Intrinsics.checkNotNullParameter(r4, "format");
        if (r4 != ProtoIntegerType.FIXED) goto L5;
        int r0 = 5;
    L7:
        if (this.c != r0) goto L11;
        return b(r4);
    L11:
        throw new ProtobufDecodingException("Expected wire type " + r0 + ", but found " + this.c);
    L5:
        r0 = 0;
        goto L7
    }

    public final int r() {
        return c(this, null, 1, null);
    }

    public final long t(@NotNull ProtoIntegerType r4) {
        Intrinsics.checkNotNullParameter(r4, "format");
        if (r4 != ProtoIntegerType.FIXED) goto L5;
        int r0 = 1;
    L7:
        if (this.c != r0) goto L11;
        return d(r4);
    L11:
        throw new ProtobufDecodingException("Expected wire type " + r0 + ", but found " + this.c);
    L5:
        r0 = 0;
        goto L7
    }

    public final long v() {
        return d(ProtoIntegerType.DEFAULT);
    }

    @NotNull
    public final String w() {
        if (this.c != 2) goto L7;
        int r0 = c(this, null, 1, null);
        a(r0);
        return this.a.f(r0);
    L7:
        throw new ProtobufDecodingException("Expected wire type 2, but found " + this.c);
    }

    @NotNull
    public final String x() {
        int r0 = c(this, null, 1, null);
        a(r0);
        return this.a.f(r0);
    }

    public final int y() {
        if (this.d == false) goto L6;
        this.d = false;
        int r0 = (this.b << 3) | this.c;
        int r1 = A(this.e);
        this.e = r0;
        return r1;
    L6:
        this.e = (this.b << 3) | this.c;
        return A((int) this.a.i(true));
    }

    public final void z() {
        int r0 = this.c;
        if (r0 != 0) goto L5;
        ProtoIntegerType r1 = ProtoIntegerType.DEFAULT;
    L16:
        q(r1);
        return;
    L5:
        if (r0 != 1) goto L7;
        t(ProtoIntegerType.FIXED);
        return;
    L7:
        if (r0 != 2) goto L9;
        k();
        return;
    L9:
        if (r0 != 5) goto L12;
        r1 = ProtoIntegerType.FIXED;
        goto L16
    L12:
        throw new ProtobufDecodingException("Unsupported start group or end group wire type: " + this.c);
    }
}
