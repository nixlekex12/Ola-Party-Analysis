package com.hiyo.netlibbase.config;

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
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class g {

    @NotNull
    public static final b Companion = null;
    private long a;
    private long b;
    private long c;

    @Metadata
    @Deprecated
    public static final class a implements g0<g> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.TimeOutConfig", r0, 3);
            r1.l("connect_timeout", true);
            r1.l("write_timeout", true);
            r1.l("read_timeout", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public g a(@NotNull kotlinx.serialization.encoding.e r23) {
            Intrinsics.checkNotNullParameter(r23, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r23.b(r1);
            if (r0.m() == false) goto L5;
            long r6 = r0.g(r1, 0);
            long r4 = r0.g(r1, 1);
            long r19 = r0.g(r1, 2);
            long r17 = r4;
            long r15 = r6;
            int r14 = 7;
        L19:
            r0.c(r1);
            return new g(r14, r15, r17, r19, null);
        L5:
            long r7 = 0;
            long r8 = 0;
            long r10 = 0;
            int r2 = 0;
            boolean r12 = true;
        L6:
            if (r12 == false) goto L18;
            int r13 = r0.S(r1);
            if (r13 != (-1)) goto L9;
            r12 = false;
            goto L6
        L9:
            if (r13 != 0) goto L10;
            r10 = r0.g(r1, 0);
            r2 = r2 | 1;
            goto L6
        L10:
            if (r13 != 1) goto L11;
            r8 = r0.g(r1, 1);
            r2 = r2 | 2;
            goto L6
        L11:
            if (r13 != 2) goto L14;
            r7 = r0.g(r1, 2);
            r2 = r2 | 4;
            goto L6
        L14:
            throw new UnknownFieldException(r13);
        L18:
            r14 = r2;
            r19 = r7;
            r17 = r8;
            r15 = r10;
            goto L19
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            g.j(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z0 r1 = z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1};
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
            b(r1, (g) r2);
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
        public final kotlinx.serialization.c<g> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public g() {
        this(0, 0, 0, 7, null);
    }

    @Deprecated
    public /* synthetic */ g(int r3, @SerialName long r4, @SerialName long r6, @SerialName long r8, u1 r10) {
        if ((r3 & 0) == 0) goto L6;
        k1.a(r3, 0, a.a.getDescriptor());
    L6:
        if ((r3 & 1) != 0) goto L8;
        this.a = 15000;
    L10:
        if ((r3 & 2) != 0) goto L12;
        this.b = 15000;
    L14:
        if ((r3 & 4) != 0) goto L16;
        this.c = 15000;
        return;
    L16:
        this.c = r8;
        return;
    L12:
        this.b = r6;
        goto L14
    L8:
        this.a = r4;
        goto L10
    }

    public g(long r1, long r3, long r5) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
    }

    public /* synthetic */ g(long r7, long r9, long r11, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L5;
        long r2 = 15000;
    L7:
        if ((r13 & 2) == 0) goto L9;
        long r4 = 15000;
    L11:
        if ((r13 & 4) == 0) goto L13;
        long r12 = 15000;
    L14:
        this(r2, r4, r12);
        return;
    L13:
        r12 = r11;
        goto L14
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    @JvmStatic
    public static final void j(@NotNull g r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.I(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.I(r10, 1, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        r0 = true;
    L26:
        if (r0 == false) goto L29;
        r9.I(r10, 2, r8.c);
        return;
    L29:
        return;
    L24:
        if (r8.c == 15000) goto L26;
    L15:
        if (r8.b != 15000) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 15000) goto L4;
        r1 = false;
        goto L9
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public final long f() {
        return this.b;
    }

    public final void g(long r1) {
        this.a = r1;
    }

    public final void h(long r1) {
        this.c = r1;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    public final void i(long r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "TimeOutConfig(connectTimeout=" + this.a + ", writeTimeout=" + this.b + ", readTimeout=" + this.c + ')';
    }
}
