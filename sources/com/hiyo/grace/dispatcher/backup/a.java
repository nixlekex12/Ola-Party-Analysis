package com.hiyo.grace.dispatcher.backup;

import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.k;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class a {

    @NotNull
    public static final b Companion = null;
    private long a;
    private boolean b;

    @NotNull
    private List<Long> c;

    @NotNull
    private e d;

    @Nullable
    private List<String> e;

    @NotNull
    private List<Long> f;

    /* JADX INFO: renamed from: com.hiyo.grace.dispatcher.backup.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0492a implements g0<a> {

        @NotNull
        public static final C0492a a = null;
        public static final /* synthetic */ f b = null;

        static {
            C0492a r0 = new C0492a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dispatcher.backup.BackupServiceConfig", r0, 6);
            r1.l("localExpiredTime", true);
            r1.l("enable", true);
            r1.l("errorCodeWhiteList", true);
            r1.l("monitorConfig", true);
            r1.l("hostBackList", true);
            r1.l("qualityCodeWhiteList", true);
            b = r1;
        }

        private C0492a() {
        }

        @NotNull
        public a a(@NotNull kotlinx.serialization.encoding.e r21) {
            Intrinsics.checkNotNullParameter(r21, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r21.b(r1);
            int r8 = 1;
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            boolean r2 = r0.d0(r1, 1);
            z0 r11 = z0.a;
            Object r6 = r0.z(r1, 2, new kotlinx.serialization.internal.f(r11), null);
            Object r4 = r0.z(r1, 3, e.a.a, null);
            Object r5 = r0.l(r1, 4, new kotlinx.serialization.internal.f(z1.a), null);
            Object r3 = r0.z(r1, 5, new kotlinx.serialization.internal.f(r11), null);
            boolean r14 = r2;
            long r12 = r9;
            int r13 = 63;
        L21:
            r0.c(r1);
            return new a(r13, r12, r14, (List) r6, (e) r4, (List) r5, (List) r3, null);
        L5:
            Object r15 = null;
            Object r16 = null;
            long r17 = 0;
            boolean r7 = false;
            boolean r18 = true;
            Object r10 = null;
            Object r19 = null;
            int r20 = 0;
        L6:
            if (r18 == false) goto L20;
            int r22 = r0.S(r1);
            switch(r22) {
                case -1: goto L19;
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L13;
                case 4: goto L12;
                case 5: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r22);
        L18:
            r17 = r0.g(r1, 0);
            r20 = r20 | 1;
            goto L6
        L19:
            r18 = false;
            goto L6
        L11:
            r16 = r0.z(r1, 5, new kotlinx.serialization.internal.f(z0.a), r16);
            r20 = r20 | 32;
        L15:
            r8 = 1;
            goto L6
        L12:
            r15 = r0.l(r1, 4, new kotlinx.serialization.internal.f(z1.a), r15);
            r20 = r20 | 16;
            goto L15
        L13:
            r19 = r0.z(r1, 3, e.a.a, r19);
            r20 = r20 | 8;
            goto L15
        L14:
            r10 = r0.z(r1, 2, new kotlinx.serialization.internal.f(z0.a), r10);
            r20 = r20 | 4;
            goto L15
        L16:
            r7 = r0.d0(r1, r8);
            r20 = r20 | 2;
            goto L6
        L20:
            r6 = r10;
            r4 = r19;
            r5 = r15;
            r3 = r16;
            r12 = r17;
            r14 = r7;
            r13 = r20;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.g(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            z0 r1 = z0.a;
            return new kotlinx.serialization.c[]{r1, i.a, new kotlinx.serialization.internal.f(r1), e.a.a, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a)), new kotlinx.serialization.internal.f(r1)};
        }

        @Override // kotlinx.serialization.b
        public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
            return a(r1);
        }

        @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
        @NotNull
        public f getDescriptor() {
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
            return C0492a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
        this(0, false, null, null, null, null, 63, null);
    }

    @Deprecated
    public /* synthetic */ a(int r18, @SerialName long r19, @SerialName boolean r21, @SerialName List r22, @SerialName e r23, @SerialName List r24, @SerialName List r25, u1 r26) {
        if ((r18 & 0) == 0) goto L6;
        k1.a(r18, 0, C0492a.a.getDescriptor());
    L6:
        if ((r18 & 1) != 0) goto L8;
        long r4 = 86400;
    L9:
        this.a = r4;
        if ((r18 & 2) != 0) goto L12;
        this.b = true;
    L14:
        if ((r18 & 4) != 0) goto L16;
        List r2 = r.g(new Long[]{404L, -118L, 400L, 401L});
    L17:
        this.c = r2;
        if ((r18 & 8) != 0) goto L20;
        e r3 = new e(0, 0, 0, 0, 0, 0, 0, 0, null, 511, null);
    L21:
        this.d = r3;
        if ((r18 & 16) != 0) goto L24;
        List r5 = null;
    L25:
        this.e = r5;
        if ((r18 & 32) != 0) goto L28;
        List r1 = r.g(new Long[]{1000L});
        r.A(r1, new k(4000, 5000));
    L29:
        this.f = r1;
        return;
    L28:
        r1 = r25;
        goto L29
    L24:
        r5 = r24;
        goto L25
    L20:
        r3 = r23;
        goto L21
    L16:
        r2 = r22;
        goto L17
    L12:
        this.b = r21;
        goto L14
    L8:
        r4 = r19;
        goto L9
    }

    public a(long r2, boolean r4, @NotNull List<Long> r5, @NotNull e r6, @Nullable List<String> r7, @NotNull List<Long> r8) {
        Intrinsics.checkNotNullParameter(r5, "errorCodeWhiteList");
        Intrinsics.checkNotNullParameter(r6, "monitorConfig");
        Intrinsics.checkNotNullParameter(r8, "qualityCodeWhiteList");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
    }

    public /* synthetic */ a(long r20, boolean r22, List r23, e r24, List r25, List r26, int r27, DefaultConstructorMarker r28) {
        if ((r27 & 1) == 0) goto L5;
        long r0 = 86400;
    L7:
        if ((r27 & 2) == 0) goto L9;
        boolean r2 = true;
    L11:
        if ((r27 & 4) == 0) goto L13;
        List r4 = r.g(new Long[]{404L, -118L, 400L, 401L});
    L15:
        if ((r27 & 8) == 0) goto L17;
        e r6 = new e(0, 0, 0, 0, 0, 0, 0, 0, null, 511, null);
    L19:
        if ((r27 & 16) == 0) goto L21;
        List r7 = null;
    L23:
        if ((r27 & 32) == 0) goto L25;
        List r3 = r.g(new Long[]{1000L});
        r.A(r3, new k(4000, 5000));
    L26:
        this(r0, r2, r4, r6, r7, r3);
        return;
    L25:
        r3 = r26;
        goto L26
    L21:
        r7 = r25;
        goto L23
    L17:
        r6 = r24;
        goto L19
    L13:
        r4 = r23;
        goto L15
    L9:
        r2 = r22;
        goto L11
    L5:
        r0 = r20;
        goto L7
    }

    @JvmStatic
    public static final void g(@NotNull a r21, @NotNull kotlinx.serialization.encoding.d r22, @NotNull f r23) {
        Intrinsics.checkNotNullParameter(r21, "self");
        Intrinsics.checkNotNullParameter(r22, "output");
        Intrinsics.checkNotNullParameter(r23, "serialDesc");
        boolean r3 = false;
        if (r22.E(r23, 0) == false) goto L6;
    L4:
        boolean r4 = true;
    L9:
        if (r4 == false) goto L12;
        r22.I(r23, 0, r21.a);
    L12:
        if (r22.E(r23, 1) == false) goto L15;
    L13:
        boolean r5 = true;
    L18:
        if (r5 == false) goto L21;
        r22.B(r23, 1, r21.b);
    L21:
        if (r22.E(r23, 2) == false) goto L24;
    L22:
        boolean r6 = true;
    L27:
        if (r6 == false) goto L30;
        r22.h0(r23, 2, new kotlinx.serialization.internal.f(z0.a), r21.c);
    L30:
        if (r22.E(r23, 3) == false) goto L33;
    L31:
        boolean r7 = true;
    L36:
        if (r7 == false) goto L39;
        r22.h0(r23, 3, e.a.a, r21.d);
    L39:
        if (r22.E(r23, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r22.N(r23, 4, new kotlinx.serialization.internal.f(z1.a), r21.e);
    L48:
        if (r22.E(r23, 5) == false) goto L50;
    L49:
        r3 = true;
    L53:
        if (r3 == false) goto L56;
        r22.h0(r23, 5, new kotlinx.serialization.internal.f(z0.a), r21.f);
        return;
    L56:
        return;
    L50:
        List<Long> r9 = r21.f;
        ArrayList r10 = r.g(new Long[]{1000L});
        r.A(r10, new k(4000, 5000));
        if (Intrinsics.c(r9, r10) == true) goto L53;
    L42:
        if (r21.e != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (Intrinsics.c(r21.d, new e(0, 0, 0, 0, 0, 0, 0, 0, null, 511, null)) == false) goto L31;
        r7 = false;
        goto L36
    L24:
        if (Intrinsics.c(r21.c, r.g(new Long[]{404L, -118L, 400L, 401L})) == false) goto L22;
        r6 = false;
        goto L27
    L15:
        if (r21.b != true) goto L13;
        r5 = false;
        goto L18
    L6:
        if (r21.a != 86400) goto L4;
        r4 = false;
        goto L9
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final List<Long> b() {
        return this.c;
    }

    @Nullable
    public final List<String> c() {
        return this.e;
    }

    public final long d() {
        return this.a;
    }

    @NotNull
    public final e e() {
        return this.d;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final List<Long> f() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (((((r0 + r2) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        List<String> r4 = this.e;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return ((r3 + r5) * 31) + this.f.hashCode();
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "BackupServiceConfig(localExpiredTime=" + this.a + ", enable=" + this.b + ", errorCodeWhiteList=" + this.c + ", monitorConfig=" + this.d + ", hostBackList=" + this.e + ", qualityCodeWhiteList=" + this.f + ')';
    }
}
