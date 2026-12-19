package kshark.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class o {
    private final int a;
    private final boolean b;
    private final int c;
    private final double d;
    private final int e;

    @Nullable
    private byte[] f;

    @NotNull
    private final a g;
    private int h;
    private int i;
    private int j;

    @Metadata
    public final class a {
        final /* synthetic */ o a;

        public a(o r1) {
            this.a = r1;
        }

        public final void a(byte r5) {
            int r0 = o.e(this.a);
            o r1 = this.a;
            o.h(r1, o.e(r1) + 1);
            boolean r2 = false;
            if (r0 >= 0) goto L5;
        L7:
            o r3 = this.a;
            if (r2 == false) goto L12;
            int r4 = ((o.a(r3) - 1) * o.b(this.a)) + r0;
            byte[] r6 = o.c(this.a);
            Intrinsics.e(r6);
            r6[r4] = r5;
            return;
        L12:
            throw new IllegalArgumentException(("Index " + r0 + " should be between 0 and " + o.b(r3)).toString());
        L5:
            if (r0 > o.b(this.a)) goto L7;
            r2 = true;
            goto L7
        }

        public final void b(long r2) {
            if (o.d(this.a) == false) goto L5;
            d(r2);
            return;
        L5:
            c((int) r2);
        }

        public final void c(int r5) {
            int r0 = o.e(this.a);
            o r1 = this.a;
            o.h(r1, o.e(r1) + 4);
            if (r0 >= 0) goto L5;
        L7:
            boolean r2 = false;
        L8:
            o r3 = this.a;
            if (r2 == false) goto L12;
            int r4 = ((o.a(r3) - 1) * o.b(this.a)) + r0;
            byte[] r6 = o.c(this.a);
            Intrinsics.e(r6);
            int r7 = r4 + 1;
            r6[r4] = (byte) ((r5 >>> 24) & 255);
            int r8 = r7 + 1;
            r6[r7] = (byte) ((r5 >>> 16) & 255);
            r6[r8] = (byte) ((r5 >>> 8) & 255);
            r6[r8 + 1] = (byte) (r5 & 255);
            return;
        L12:
            StringBuilder r9 = new StringBuilder();
            r9.append("Index ");
            r9.append(r0);
            r9.append(" should be between 0 and ");
            r9.append(o.b(r3) - 4);
            throw new IllegalArgumentException(r9.toString().toString());
        L5:
            if (r0 > (o.b(this.a) - 4)) goto L7;
            r2 = true;
            goto L8
        }

        public final void d(long r9) {
            int r0 = o.e(this.a);
            o r1 = this.a;
            o.h(r1, o.e(r1) + 8);
            if (r0 >= 0) goto L5;
        L7:
            boolean r2 = false;
        L8:
            o r4 = this.a;
            if (r2 == false) goto L13;
            int r3 = ((o.a(r4) - 1) * o.b(this.a)) + r0;
            byte[] r5 = o.c(this.a);
            Intrinsics.e(r5);
            int r6 = r3 + 1;
            r5[r3] = (byte) ((r9 >>> 56) & 255);
            int r7 = r6 + 1;
            r5[r6] = (byte) ((r9 >>> 48) & 255);
            int r8 = r7 + 1;
            r5[r7] = (byte) ((r9 >>> 40) & 255);
            int r10 = r8 + 1;
            r5[r8] = (byte) ((r9 >>> 32) & 255);
            int r11 = r10 + 1;
            r5[r10] = (byte) ((r9 >>> 24) & 255);
            int r12 = r11 + 1;
            r5[r11] = (byte) ((r9 >>> 16) & 255);
            r5[r12] = (byte) ((r9 >>> 8) & 255);
            r5[r12 + 1] = (byte) (r9 & 255);
            return;
        L13:
            throw new IllegalArgumentException(("Index " + r0 + " should be between 0 and " + (o.b(r4) - 8)).toString());
        L5:
            if (r0 > (o.b(this.a) - 8)) goto L7;
            r2 = true;
            goto L8
        }

        public final void e(long r9, int r11) {
            int r0 = o.e(this.a);
            o r1 = this.a;
            o.h(r1, o.e(r1) + r11);
            if (r0 >= 0) goto L5;
        L7:
            boolean r2 = false;
        L8:
            o r3 = this.a;
            if (r2 == false) goto L17;
            int r4 = ((o.a(r3) - 1) * o.b(this.a)) + r0;
            byte[] r5 = o.c(this.a);
            Intrinsics.e(r5);
            int r12 = (r11 - 1) * 8;
        L12:
            if (r12 < 8) goto L14;
            r5[r4] = (byte) (255 & (r9 >>> r12));
            r12 = r12 - 8;
            r4 = r4 + 1;
            goto L12
        L14:
            r5[r4] = (byte) (r9 & 255);
            return;
        L17:
            throw new IllegalArgumentException(("Index " + r0 + " should be between 0 and " + (o.b(r3) - r11)).toString());
        L5:
            if (r0 > (o.b(this.a) - r11)) goto L7;
            r2 = true;
            goto L8
        }
    }

    @Metadata
    public static final class b implements kshark.internal.aosp.a {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        @Override // kshark.internal.aosp.a
        public int a(int r2, @NotNull byte[] r3, int r4, @NotNull byte[] r5, int r6) {
            Intrinsics.checkNotNullParameter(r3, "o1Array");
            Intrinsics.checkNotNullParameter(r5, "o2Array");
            if (o.d(this.a) == false) goto L6;
            return Intrinsics.i(o.g(this.a, r3, r4 * r2), o.g(this.a, r5, r6 * r2));
        L6:
            return Intrinsics.h(o.f(this.a, r3, r4 * r2), o.f(this.a, r5, r6 * r2));
        }
    }

    public o(int r1, boolean r2, int r3, double r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        if (r2 == false) goto L5;
        int r5 = 8;
    L6:
        this.e = r1 + r5;
        this.g = new a(this);
        return;
    L5:
        r5 = 4;
        goto L6
    }

    public /* synthetic */ o(int r7, boolean r8, int r9, double r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        int r3 = 4;
    L7:
        if ((r12 & 8) == 0) goto L9;
        r10 = 2.0d;
    L9:
        this(r7, r8, r3, r10);
        return;
    L5:
        r3 = r9;
        goto L7
    }

    public static final /* synthetic */ int a(o r0) {
        return r0.i;
    }

    public static final /* synthetic */ int b(o r0) {
        return r0.e;
    }

    public static final /* synthetic */ byte[] c(o r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean d(o r0) {
        return r0.b;
    }

    public static final /* synthetic */ int e(o r0) {
        return r0.h;
    }

    public static final /* synthetic */ int f(o r0, byte[] r1, int r2) {
        return r0.l(r1, r2);
    }

    public static final /* synthetic */ long g(o r0, byte[] r1, int r2) {
        return r0.m(r1, r2);
    }

    public static final /* synthetic */ void h(o r0, int r1) {
        r0.h = r1;
    }

    private final void j(int r4) {
        int r0 = this.e;
        byte[] r5 = new byte[r4 * r0];
        System.arraycopy(this.f, 0, r5, 0, this.i * r0);
        this.f = r5;
    }

    private final int l(byte[] r3, int r4) {
        int r0 = r4 + 1;
        int r1 = r0 + 1;
        int r5 = ((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r3[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r2 = r1 + 1;
        int r6 = r5 | ((r3[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r6;
    }

    private final long m(byte[] r8, int r9) {
        int r0 = r9 + 1;
        long r1 = (((long) r8[r9]) & 255) << 56;
        int r10 = r0 + 1;
        int r2 = r10 + 1;
        long r3 = (r1 | ((((long) r8[r0]) & 255) << 48)) | ((((long) r8[r10]) & 255) << 40);
        int r11 = r2 + 1;
        long r4 = r3 | ((((long) r8[r2]) & 255) << 32);
        int r5 = r11 + 1;
        long r6 = r4 | ((((long) r8[r11]) & 255) << 24);
        int r12 = r5 + 1;
        long r7 = r6 | ((((long) r8[r5]) & 255) << 16);
        int r13 = r12 + 1;
        long r14 = r7 | ((((long) r8[r12]) & 255) << 8);
        return (((long) r8[r13]) & 255) | r14;
    }

    @NotNull
    public final a i(long r5) {
        if (this.f != null) goto L5;
        int r0 = this.c;
        this.j = r0;
        this.f = new byte[r0 * this.e];
    L8:
        this.i++;
        this.h = 0;
        this.g.b(r5);
        return this.g;
    L5:
        int r1 = this.j;
        if (r1 != this.i) goto L8;
        int r2 = (int) (((double) r1) * this.d);
        j(r2);
        this.j = r2;
        goto L8
    }

    @NotNull
    public final SortedBytesMap k() {
        if (this.i == 0) goto L5;
        byte[] r0 = this.f;
        Intrinsics.e(r0);
        kshark.internal.aosp.b.i.j(r0, 0, this.i, this.e, new b(this));
        int r2 = r0.length;
        int r3 = this.i;
        int r4 = this.e;
        if (r2 <= (r3 * r4)) goto L9;
        r0 = Arrays.copyOf(r0, r3 * r4);
        Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, newSize)");
    L9:
        this.f = null;
        this.i = 0;
        return new SortedBytesMap(this.b, this.a, r0);
    L5:
        return new SortedBytesMap(this.b, this.a, new byte[0]);
    }
}
