package kshark.internal;

import com.inmobi.commons.core.configs.AdConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class f {

    @NotNull
    private final kshark.m.a.AbstractC2811a.b a;
    private final int b;
    private int c;

    public f(@NotNull kshark.m.a.AbstractC2811a.b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "record");
        this.a = r2;
        this.b = r3;
    }

    private final long a(int r1, byte[] r2) {
        return r2[r1];
    }

    private final long c(int r3, byte[] r4) {
        int r0 = r3 + 1;
        int r1 = r0 + 1;
        return ((((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r4[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private final long d(int r8, byte[] r9) {
        int r0 = r8 + 1;
        long r1 = (((long) r9[r8]) & 255) << 56;
        int r10 = r0 + 1;
        int r2 = r10 + 1;
        long r3 = (r1 | ((((long) r9[r0]) & 255) << 48)) | ((((long) r9[r10]) & 255) << 40);
        int r11 = r2 + 1;
        long r4 = r3 | ((((long) r9[r2]) & 255) << 32);
        int r5 = r11 + 1;
        long r6 = r4 | ((((long) r9[r11]) & 255) << 24);
        int r12 = r5 + 1;
        long r7 = r6 | ((((long) r9[r5]) & 255) << 16);
        int r13 = r12 + 1;
        long r14 = r7 | ((((long) r9[r12]) & 255) << 8);
        return (((long) r9[r13]) & 255) | r14;
    }

    private final long e(int r2, byte[] r3) {
        return ((r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r3[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    public final long b() {
        int r0 = this.b;
        if (r0 != 1) goto L5;
        long r1 = a(this.c, this.a.a());
    L16:
        this.c += this.b;
        return r1;
    L5:
        if (r0 != 2) goto L7;
        r1 = e(this.c, this.a.a());
        goto L16
    L7:
        if (r0 != 4) goto L9;
        r1 = c(this.c, this.a.a());
        goto L16
    L9:
        if (r0 != 8) goto L12;
        r1 = d(this.c, this.a.a());
        goto L16
    L12:
        throw new IllegalStateException("ID Length must be 1, 2, 4, or 8".toString());
    }

    public final void f(int r2) {
        this.c += r2;
    }
}
