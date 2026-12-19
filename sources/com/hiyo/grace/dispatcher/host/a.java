package com.hiyo.grace.dispatcher.host;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final b Companion = null;
    private int a;
    private long b;
    private long c;
    private int d;
    private long e;

    /* JADX INFO: renamed from: com.hiyo.grace.dispatcher.host.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0494a implements g0<a> {

        @NotNull
        public static final C0494a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            C0494a r0 = new C0494a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dispatcher.host.DomainDetectorServiceConfig", r0, 5);
            r1.l("maxDetectTimes", true);
            r1.l("detectInterval", true);
            r1.l("connectTimeout", true);
            r1.l("connectTimes", true);
            r1.l("connectInterval", true);
            b = r1;
        }

        private C0494a() {
        }

        @NotNull
        public a a(@NotNull kotlinx.serialization.encoding.e r29) {
            Intrinsics.checkNotNullParameter(r29, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r29.b(r1);
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            long r6 = r0.g(r1, 1);
            long r8 = r0.g(r1, 2);
            int r19 = r2;
            int r24 = r0.h(r1, 3);
            long r25 = r0.g(r1, 4);
            long r20 = r6;
            long r22 = r8;
            int r18 = 31;
        L25:
            r0.c(r1);
            return new a(r18, r19, r20, r22, r24, r25, null);
        L5:
            long r11 = 0;
            long r13 = 0;
            int r3 = 0;
            int r15 = 0;
            boolean r16 = true;
            long r9 = 0;
            int r10 = 0;
        L6:
            if (r16 == false) goto L24;
            int r7 = r0.S(r1);
            if (r7 != (-1)) goto L9;
            r16 = false;
            goto L6
        L9:
            if (r7 != 0) goto L10;
            r3 = r0.h(r1, 0);
            r15 = r15 | 1;
            goto L6
        L10:
            if (r7 != 1) goto L12;
            r11 = r0.g(r1, 1);
            r15 = r15 | 2;
            goto L6
        L12:
            if (r7 == 2) goto L19;
            if (r7 == 3) goto L18;
            if (r7 != 4) goto L17;
            r9 = r0.g(r1, 4);
            r15 = r15 | 16;
            goto L6
        L17:
            throw new UnknownFieldException(r7);
        L18:
            r10 = r0.h(r1, 3);
            r15 = r15 | 8;
            goto L6
        L19:
            r13 = r0.g(r1, 2);
            r15 = r15 | 4;
            goto L6
        L24:
            r19 = r3;
            r24 = r10;
            r25 = r9;
            r20 = r11;
            r22 = r13;
            r18 = r15;
            goto L25
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.f(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            p0 r1 = p0.a;
            z0 r2 = z0.a;
            return new kotlinx.serialization.c[]{r1, r2, r2, r1, r2};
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
            b(r1, (a) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<a> serializer() {
            return C0494a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    @Deprecated
    public /* synthetic */ a(int r2, @SerialName int r3, @SerialName long r4, @SerialName long r6, @SerialName int r8, @SerialName long r9, u1 r11) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, C0494a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = 3;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = 180;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = 15000;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = 3;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.e = 5;
        return;
    L24:
        this.e = r9;
        return;
    L20:
        this.d = r8;
        goto L22
    L16:
        this.c = r6;
        goto L18
    L12:
        this.b = r4;
        goto L14
    L8:
        this.a = r3;
        goto L10
    }

    public a(int r1, long r2, long r4, int r6, long r7) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r6;
        this.e = r7;
    }

    public /* synthetic */ a(int r6, long r7, long r9, int r11, long r12, int r14, DefaultConstructorMarker r15) {
        int r0 = 3;
        if ((r14 & 1) == 0) goto L5;
        int r16 = 3;
    L7:
        if ((r14 & 2) == 0) goto L9;
        r7 = 180;
    L9:
        long r1 = r7;
        if ((r14 & 4) == 0) goto L12;
        r9 = 15000;
    L12:
        long r3 = r9;
        if ((r14 & 8) != 0) goto L17;
        r0 = r11;
    L17:
        if ((r14 & 16) == 0) goto L19;
        r12 = 5;
    L19:
        long r13 = r12;
        this(r16, r1, r3, r0, r13);
        return;
    L5:
        r16 = r6;
        goto L7
    }

    @JvmStatic
    public static final void f(@NotNull a r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
        Intrinsics.checkNotNullParameter(r9, "self");
        Intrinsics.checkNotNullParameter(r10, "output");
        Intrinsics.checkNotNullParameter(r11, "serialDesc");
        boolean r0 = false;
        if (r10.E(r11, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r10.y(r11, 0, r9.a);
    L12:
        if (r10.E(r11, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r10.I(r11, 1, r9.b);
    L21:
        if (r10.E(r11, 2) == false) goto L24;
    L22:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L30;
        r10.I(r11, 2, r9.c);
    L30:
        if (r10.E(r11, 3) == false) goto L33;
    L31:
        boolean r3 = true;
    L36:
        if (r3 == false) goto L39;
        r10.y(r11, 3, r9.d);
    L39:
        if (r10.E(r11, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        r10.I(r11, 4, r9.e);
        return;
    L47:
        return;
    L42:
        if (r9.e == 5) goto L44;
    L33:
        if (r9.d != 3) goto L31;
        r3 = false;
        goto L36
    L24:
        if (r9.c != 15000) goto L22;
        r4 = false;
        goto L27
    L15:
        if (r9.b != 180) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r9.a != 3) goto L4;
        r1 = false;
        goto L9
    }

    public final long a() {
        return this.e;
    }

    public final long b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final long d() {
        return this.b;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    }

    @NotNull
    public String toString() {
        return "DomainDetectorServiceConfig(maxDetectTimes=" + this.a + ", detectInterval=" + this.b + ", connectTimeout=" + this.c + ", connectTimes=" + this.d + ", connectInterval=" + this.e + ')';
    }
}
