package com.hiyo.grace.dispatcher.backup;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class d {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private String a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;

    @Metadata
    @Deprecated
    public static final class a implements g0<d> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dispatcher.backup.HostTriggerConfigItem", r0, 10);
            r1.l("host", true);
            r1.l("maxErrorCount", true);
            r1.l("errorTimeLimit", true);
            r1.l("qualityCheckDuration", true);
            r1.l("successRecoveryLevel", true);
            r1.l("successRecoveryAmount", true);
            r1.l("failureRecoveryLevel", true);
            r1.l("failureRecoveryAmount", true);
            r1.l("qualityBasic", true);
            r1.l("flow", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public d a(@NotNull kotlinx.serialization.encoding.e r26) {
            Intrinsics.checkNotNullParameter(r26, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r26.b(r1);
            int r12 = 0;
            if (r0.m() == false) goto L5;
            String r2 = r0.k(r1, 0);
            int r11 = r0.h(r1, 1);
            int r10 = r0.h(r1, 2);
            int r7 = r0.h(r1, 3);
            int r9 = r0.h(r1, 4);
            int r6 = r0.h(r1, 5);
            int r5 = r0.h(r1, 6);
            int r4 = r0.h(r1, 7);
            int r8 = r0.h(r1, 8);
            String r14 = r2;
            int r23 = r0.h(r1, 9);
            int r21 = r4;
            int r20 = r5;
            int r19 = r6;
            int r17 = r7;
            int r22 = r8;
            int r18 = r9;
            int r16 = r10;
            int r15 = r11;
            int r13 = 1023;
        L24:
            r0.c(r1);
            return new d(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, null);
        L5:
            String r3 = null;
            int r110 = 0;
            int r111 = 0;
            int r112 = 0;
            int r113 = 0;
            r17 = 0;
            int r114 = 0;
            int r115 = 0;
            int r24 = 0;
            int r25 = 0;
            boolean r27 = true;
        L6:
            if (r27 == false) goto L23;
            int r116 = r0.S(r1);
            switch(r116) {
                case -1: goto L21;
                case 0: goto L20;
                case 1: goto L19;
                case 2: goto L18;
                case 3: goto L17;
                case 4: goto L16;
                case 5: goto L15;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L12;
                case 9: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r116);
        L19:
            r25 = r0.h(r1, 1);
            r12 = r12 | 2;
            goto L6
        L20:
            r12 = r12 | 1;
            r3 = r0.k(r1, 0);
            goto L6
        L11:
            r110 = r0.h(r1, 9);
            r12 = r12 | 512;
            goto L6
        L12:
            r114 = r0.h(r1, 8);
            r12 = r12 | 256;
            goto L6
        L13:
            r111 = r0.h(r1, 7);
            r12 = r12 | TJ.FLAG_FORCESSE3;
            goto L6
        L14:
            r112 = r0.h(r1, 6);
            r12 = r12 | 64;
            goto L6
        L15:
            r113 = r0.h(r1, 5);
            r12 = r12 | 32;
            goto L6
        L16:
            r115 = r0.h(r1, 4);
            r12 = r12 | 16;
            goto L6
        L17:
            r17 = r0.h(r1, 3);
            r12 = r12 | 8;
            goto L6
        L18:
            r24 = r0.h(r1, 2);
            r12 = r12 | 4;
            goto L6
        L21:
            r27 = false;
            goto L6
        L23:
            r23 = r110;
            r22 = r114;
            r18 = r115;
            r13 = r12;
            r19 = r113;
            r16 = r24;
            r20 = r112;
            r15 = r25;
            r21 = r111;
            r14 = r3;
            goto L24
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            d.k(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            p0 r1 = p0.a;
            return new kotlinx.serialization.c[]{z1.a, r1, r1, r1, r1, r1, r1, r1, r1, r1};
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
            b(r1, (d) r2);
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
        public final kotlinx.serialization.c<d> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public d() {
        this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, null);
    }

    @Deprecated
    public /* synthetic */ d(int r2, @SerialName String r3, @SerialName int r4, @SerialName int r5, @SerialName int r6, @SerialName int r7, @SerialName int r8, @SerialName int r9, @SerialName int r10, @SerialName int r11, @SerialName int r12, u1 r13) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = "";
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = 20;
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = 120;
    L17:
        if ((r2 & 8) != 0) goto L19;
        this.d = 120;
    L21:
        if ((r2 & 16) != 0) goto L23;
        this.e = 10;
    L25:
        if ((r2 & 32) != 0) goto L27;
        this.f = 10;
    L29:
        if ((r2 & 64) != 0) goto L31;
        this.g = 3;
    L33:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        this.h = 10;
    L37:
        if ((r2 & 256) != 0) goto L39;
        this.i = 0;
    L41:
        if ((r2 & 512) != 0) goto L43;
        this.j = 100;
        return;
    L43:
        this.j = r12;
        return;
    L39:
        this.i = r11;
        goto L41
    L35:
        this.h = r10;
        goto L37
    L31:
        this.g = r9;
        goto L33
    L27:
        this.f = r8;
        goto L29
    L23:
        this.e = r7;
        goto L25
    L19:
        this.d = r6;
        goto L21
    L15:
        this.c = r5;
        goto L17
    L11:
        this.b = r4;
        goto L13
    }

    public d(@NotNull String r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r2, "host");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
    }

    public /* synthetic */ d(String r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, DefaultConstructorMarker r22) {
        if ((r21 & 1) == 0) goto L5;
        String r1 = "";
    L7:
        if ((r21 & 2) == 0) goto L9;
        int r2 = 20;
    L10:
        int r4 = 120;
        if ((r21 & 4) == 0) goto L13;
        int r3 = 120;
    L15:
        if ((r21 & 8) != 0) goto L18;
        r4 = r14;
    L18:
        int r6 = 10;
        if ((r21 & 16) == 0) goto L21;
        int r5 = 10;
    L23:
        if ((r21 & 32) == 0) goto L25;
        int r7 = 10;
    L27:
        if ((r21 & 64) == 0) goto L29;
        int r8 = 3;
    L31:
        if ((r21 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        r6 = r18;
    L35:
        if ((r21 & 256) == 0) goto L37;
        int r9 = 0;
    L39:
        if ((r21 & 512) == 0) goto L41;
        int r0 = 100;
    L42:
        this(r1, r2, r3, r4, r5, r7, r8, r6, r9, r0);
        return;
    L41:
        r0 = r20;
        goto L42
    L37:
        r9 = r19;
        goto L39
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r5 = r15;
        goto L23
    L13:
        r3 = r13;
        goto L15
    L9:
        r2 = r12;
        goto L10
    L5:
        r1 = r11;
        goto L7
    }

    @JvmStatic
    public static final void k(@NotNull d r6, @NotNull kotlinx.serialization.encoding.d r7, @NotNull f r8) {
        Intrinsics.checkNotNullParameter(r6, "self");
        Intrinsics.checkNotNullParameter(r7, "output");
        Intrinsics.checkNotNullParameter(r8, "serialDesc");
        boolean r0 = false;
        if (r7.E(r8, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r7.C(r8, 0, r6.a);
    L12:
        if (r7.E(r8, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r7.y(r8, 1, r6.b);
    L21:
        if (r7.E(r8, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r7.y(r8, 2, r6.c);
    L30:
        if (r7.E(r8, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r7.y(r8, 3, r6.d);
    L39:
        if (r7.E(r8, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r7.y(r8, 4, r6.e);
    L48:
        if (r7.E(r8, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r7.y(r8, 5, r6.f);
    L57:
        if (r7.E(r8, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r7.y(r8, 6, r6.g);
    L66:
        if (r7.E(r8, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r7.y(r8, 7, r6.h);
    L75:
        if (r7.E(r8, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r7.y(r8, 8, r6.i);
    L84:
        if (r7.E(r8, 9) == false) goto L87;
    L85:
        r0 = true;
    L89:
        if (r0 == false) goto L92;
        r7.y(r8, 9, r6.j);
        return;
    L92:
        return;
    L87:
        if (r6.j == 100) goto L89;
    L78:
        if (r6.i != 0) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r6.h != 10) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r6.g != 3) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r6.f != 10) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r6.e != 10) goto L40;
        r5 = false;
        goto L45
    L33:
        if (r6.d != 120) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r6.c != 120) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r6.b != 20) goto L13;
        r2 = false;
        goto L18
    L6:
        if (Intrinsics.c(r6.a, "") == false) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.h;
    }

    public final int c() {
        return this.g;
    }

    public final int d() {
        return this.j;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (this.g == r6.g) goto L30;
        return false;
    L30:
        if (this.h == r6.h) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (this.j == r6.j) goto L38;
        return false;
    L38:
        return true;
    }

    public final int f() {
        return this.b;
    }

    public final int g() {
        return this.i;
    }

    public final int h() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j;
    }

    public final int i() {
        return this.f;
    }

    public final int j() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "HostTriggerConfigItem(host='" + this.a + "', maxErrorCount=" + this.b + ", errorTimeLimit=" + this.c + ", flow=" + this.j + ')';
    }
}
