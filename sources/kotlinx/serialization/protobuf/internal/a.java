package kotlinx.serialization.protobuf.internal;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    private byte[] a;
    private final int b;
    private int c;

    public a(@NotNull byte[] r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "array");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(byte[] r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = r1.length;
    L5:
        this(r1, r2);
    }

    private final void a(int r4) {
        if (r4 > c()) goto L6;
        return;
    L6:
        throw new SerializationException("Unexpected EOF, available " + c() + " bytes, requested: " + r4);
    }

    private final void b() {
        throw new SerializationException("Unexpected EOF");
    }

    private final int h() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= 32) goto L10;
        int r2 = d();
        r1 = r1 | ((r2 & 127) << r0);
        if ((r2 & TJ.FLAG_FORCESSE3) == 0) goto L7;
        r0 = r0 + 7;
        goto L4
    L7:
        return r1;
    L10:
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 32 bits)");
    }

    private final long j() {
        long r0 = 0;
        int r2 = 0;
    L4:
        if (r2 >= 64) goto L10;
        int r3 = d();
        r0 = r0 | (((long) (r3 & 127)) << r2);
        if ((r3 & TJ.FLAG_FORCESSE3) == 0) goto L7;
        r2 = r2 + 7;
        goto L4
    L7:
        return r0;
    L10:
        throw new SerializationException("Input stream is malformed: Varint too long (exceeded 64 bits)");
    }

    public final int c() {
        return this.b - this.c;
    }

    public final int d() {
        int r0 = this.c;
        if (r0 >= this.b) goto L5;
        byte[] r1 = this.a;
        this.c = r0 + 1;
        return r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L5:
        return -1;
    }

    @NotNull
    public final byte[] e(int r6) {
        a(r6);
        byte[] r0 = new byte[r6];
        int r1 = this.b;
        int r2 = this.c;
        if ((r1 - r2) >= r6) goto L5;
        r6 = r1 - r2;
    L5:
        kotlin.collections.j.g(this.a, r0, 0, r2, r2 + r6);
        this.c += r6;
        return r0;
    }

    @NotNull
    public final String f(int r7) {
        byte[] r0 = this.a;
        int r1 = this.c;
        String r2 = kotlin.text.h.v(r0, r1, r1 + r7, false, 4, null);
        this.c += r7;
        return r2;
    }

    public final int g() {
        if (this.c != this.b) goto L5;
        b();
    L5:
        int r0 = this.c;
        byte[] r1 = this.a;
        int r2 = r0 + 1;
        byte r3 = r1[r0];
        if (r3 < 0) goto L10;
        this.c = r2;
        return r3;
    L10:
        if ((this.b - r0) <= 1) goto L16;
        int r4 = r2 + 1;
        int r5 = (r1[r2] << 7) ^ r3;
        if (r5 >= 0) goto L16;
        this.c = r4;
        return r5 ^ (-128);
    L16:
        return h();
    }

    public final long i(boolean r8) {
        if (this.c != this.b) goto L8;
        if (r8 == false) goto L7;
        return -1;
    L7:
        b();
    L8:
        int r9 = this.c;
        byte[] r0 = this.a;
        int r1 = r9 + 1;
        long r2 = r0[r9];
        if (r2 < 0) goto L13;
        this.c = r1;
        return r2;
    L13:
        if ((this.b - r9) <= 1) goto L19;
        int r10 = r1 + 1;
        long r3 = (((long) r0[r1]) << 7) ^ r2;
        if (r3 >= 0) goto L19;
        this.c = r10;
        return r3 ^ (-128);
    L19:
        return j();
    }

    @NotNull
    public final a k(int r4) {
        a(r4);
        a r0 = new a(this.a, this.c + r4);
        r0.c = this.c;
        this.c += r4;
        return r0;
    }
}
