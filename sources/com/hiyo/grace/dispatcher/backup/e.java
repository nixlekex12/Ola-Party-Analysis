package com.hiyo.grace.dispatcher.backup;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class e {

    @NotNull
    public static final b Companion = null;
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    @Nullable
    private List<d> i;

    @Metadata
    @Deprecated
    public static final class a implements g0<e> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.dispatcher.backup.MonitorConfig", r0, 9);
            r1.l("defaultErrorCount", true);
            r1.l("defaultMaxErrorTimeLimit", true);
            r1.l("defaultQualityCheckDuration", true);
            r1.l("successRecoveryLevel", true);
            r1.l("successRecoveryAmount", true);
            r1.l("failureRecoveryLevel", true);
            r1.l("failureRecoveryAmount", true);
            r1.l("defaultQualityBasic", true);
            r1.l("hostTriggerConfigItems", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e a(@NotNull kotlinx.serialization.encoding.e r25) {
            Intrinsics.checkNotNullParameter(r25, "decoder");
            f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r25.b(r1);
            int r3 = 7;
            int r6 = 3;
            int r11 = 0;
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            int r10 = r0.h(r1, 1);
            int r9 = r0.h(r1, 2);
            int r7 = r0.h(r1, 3);
            int r8 = r0.h(r1, 4);
            int r5 = r0.h(r1, 5);
            int r4 = r0.h(r1, 6);
            int r12 = r0.h(r1, 7);
            Object r13 = r0.l(r1, 8, new kotlinx.serialization.internal.f(d.a.a), null);
            r11 = 511;
            int r14 = r2;
            int r19 = r12;
            int r18 = r4;
            int r17 = r5;
            int r15 = r7;
            int r16 = r8;
            int r110 = r9;
            int r111 = r10;
        L25:
            r0.c(r1);
            return new e(r11, r14, r111, r110, r15, r16, r17, r18, r19, (List) r13, null);
        L5:
            Object r112 = null;
            int r20 = 0;
            int r113 = 0;
            int r114 = 0;
            int r115 = 0;
            r15 = 0;
            r16 = 0;
            int r116 = 0;
            int r117 = 0;
            boolean r21 = true;
        L6:
            if (r21 == false) goto L24;
            int r22 = r0.S(r1);
            switch(r22) {
                case -1: goto L23;
                case 0: goto L21;
                case 1: goto L20;
                case 2: goto L19;
                case 3: goto L17;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r22);
        L19:
            r116 = r0.h(r1, 2);
            r11 = r11 | 4;
            goto L6
        L20:
            r117 = r0.h(r1, 1);
            r11 = r11 | 2;
        L22:
            r3 = 7;
            goto L6
        L21:
            r11 = r11 | 1;
            r20 = r0.h(r1, 0);
            goto L22
        L23:
            r3 = 7;
            r21 = false;
            goto L6
        L11:
            r112 = r0.l(r1, 8, new kotlinx.serialization.internal.f(d.a.a), r112);
            r11 = r11 | 256;
        L16:
            r6 = 3;
            goto L6
        L12:
            r113 = r0.h(r1, r3);
            r11 = r11 | TJ.FLAG_FORCESSE3;
            goto L16
        L13:
            r114 = r0.h(r1, 6);
            r11 = r11 | 64;
            goto L16
        L14:
            r115 = r0.h(r1, 5);
            r11 = r11 | 32;
            goto L16
        L15:
            r16 = r0.h(r1, 4);
            r11 = r11 | 16;
            goto L16
        L17:
            r15 = r0.h(r1, r6);
            r11 = r11 | 8;
            goto L6
        L24:
            r13 = r112;
            r19 = r113;
            r14 = r20;
            int r23 = r117;
            r18 = r114;
            r111 = r23;
            int r24 = r116;
            r17 = r115;
            r110 = r24;
            goto L25
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            e.p(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            p0 r1 = p0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r1, r1, r1, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(d.a.a))};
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
            b(r1, (e) r2);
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
        public final kotlinx.serialization.c<e> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public e() {
        this(0, 0, 0, 0, 0, 0, 0, 0, null, 511, null);
    }

    @Deprecated
    public /* synthetic */ e(int r2, @SerialName int r3, @SerialName int r4, @SerialName int r5, @SerialName int r6, @SerialName int r7, @SerialName int r8, @SerialName int r9, @SerialName int r10, @SerialName List r11, u1 r12) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        r3 = 20;
    L8:
        this.a = r3;
        if ((r2 & 2) != 0) goto L11;
        this.b = 120;
    L13:
        if ((r2 & 4) != 0) goto L15;
        this.c = 120;
    L17:
        if ((r2 & 8) != 0) goto L19;
        this.d = 10;
    L21:
        if ((r2 & 16) != 0) goto L23;
        this.e = 10;
    L25:
        if ((r2 & 32) != 0) goto L27;
        this.f = 3;
    L29:
        if ((r2 & 64) != 0) goto L31;
        this.g = 10;
    L33:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        this.h = 0;
    L37:
        if ((r2 & 256) != 0) goto L39;
        this.i = null;
        return;
    L39:
        this.i = r11;
        return;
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

    public e(int r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, @Nullable List<d> r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
    }

    public /* synthetic */ e(int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, List r18, int r19, DefaultConstructorMarker r20) {
        if ((r19 & 1) == 0) goto L5;
        int r1 = 20;
    L6:
        int r3 = 120;
        if ((r19 & 2) == 0) goto L9;
        int r2 = 120;
    L11:
        if ((r19 & 4) != 0) goto L14;
        r3 = r12;
    L14:
        int r5 = 10;
        if ((r19 & 8) == 0) goto L17;
        int r4 = 10;
    L19:
        if ((r19 & 16) == 0) goto L21;
        int r6 = 10;
    L23:
        if ((r19 & 32) == 0) goto L25;
        int r7 = 3;
    L27:
        if ((r19 & 64) != 0) goto L31;
        r5 = r16;
    L31:
        if ((r19 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r8 = 0;
    L35:
        if ((r19 & 256) == 0) goto L37;
        List r0 = null;
    L38:
        this(r1, r2, r3, r4, r6, r7, r5, r8, r0);
        return;
    L37:
        r0 = r18;
        goto L38
    L33:
        r8 = r17;
        goto L35
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r4 = r13;
        goto L19
    L9:
        r2 = r11;
        goto L11
    L5:
        r1 = r10;
        goto L6
    }

    @JvmStatic
    public static final void p(@NotNull e r6, @NotNull kotlinx.serialization.encoding.d r7, @NotNull f r8) {
        Intrinsics.checkNotNullParameter(r6, "self");
        Intrinsics.checkNotNullParameter(r7, "output");
        Intrinsics.checkNotNullParameter(r8, "serialDesc");
        boolean r0 = false;
        if (r7.E(r8, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r7.y(r8, 0, r6.a);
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
        r0 = true;
    L80:
        if (r0 == false) goto L83;
        r7.N(r8, 8, new kotlinx.serialization.internal.f(d.a.a), r6.i);
        return;
    L83:
        return;
    L78:
        if (r6.i == null) goto L80;
    L69:
        if (r6.h != 0) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r6.g != 10) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r6.f != 3) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r6.e != 10) goto L40;
        r5 = false;
        goto L45
    L33:
        if (r6.d != 10) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r6.c != 120) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r6.b != 120) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r6.a != 20) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.h;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.g;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (this.a == r6.a) goto L12;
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
        if (Intrinsics.c(this.i, r6.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final int f() {
        return this.f;
    }

    @Nullable
    public final List<d> g() {
        return this.i;
    }

    public final int h() {
        return this.e;
    }

    public int hashCode() {
        int r0 = ((((((((((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
        List<d> r1 = this.i;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final int i() {
        return this.d;
    }

    public final void j(int r1) {
        this.a = r1;
    }

    public final void k(int r1) {
        this.b = r1;
    }

    public final void l(int r1) {
        this.g = r1;
    }

    public final void m(int r1) {
        this.f = r1;
    }

    public final void n(int r1) {
        this.e = r1;
    }

    public final void o(int r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("MonitorConfig(defaultErrorCount=");
        r0.append(this.a);
        r0.append(", defaultMaxErrorTimeLimit=");
        r0.append(this.b);
        r0.append(", hostTriggerConfigItems=");
        List<d> r2 = this.i;
        if (r2 == null) goto L5;
        String r1 = r.r0(r2, ",", null, null, 0, null, null, 62, null);
    L6:
        r0.append(r1);
        r0.append(')');
        return r0.toString();
    L5:
        r1 = null;
        goto L6
    }
}
