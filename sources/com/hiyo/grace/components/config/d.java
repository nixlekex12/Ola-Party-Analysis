package com.hiyo.grace.components.config;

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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
@Serializable
public final class d {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private GlobalNetFlow a;

    @Nullable
    private GlobalNetFlow b;

    @Nullable
    private GlobalNetFlow c;

    @Nullable
    private GlobalNetFlow d;

    @Nullable
    private GlobalNetFlow e;

    @Nullable
    private GlobalNetFlow f;

    @Nullable
    private GlobalNetFlow g;

    @Nullable
    private GlobalNetFlow h;

    @Nullable
    private GlobalNetFlow i;

    @Nullable
    private GlobalNetFlow j;

    @Nullable
    private GlobalNetFlow k;

    @Metadata
    @Deprecated
    public static final class a implements g0<d> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.config.NetFlowConfig", r0, 11);
            r1.l("default_v2", true);
            r1.l("image", true);
            r1.l("download", true);
            r1.l("websocket", true);
            r1.l("general", true);
            r1.l("login", true);
            r1.l("http", true);
            r1.l("http_rpc", true);
            r1.l("video", true);
            r1.l("upload", true);
            r1.l("web", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public d a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            int r3 = 10;
            Object r14 = null;
            if (r0.m() == false) goto L5;
            GlobalNetFlow.a r2 = GlobalNetFlow.a.a;
            Object r12 = r0.l(r1, 0, r2, null);
            Object r13 = r0.l(r1, 1, r2, null);
            Object r11 = r0.l(r1, 2, r2, null);
            Object r8 = r0.l(r1, 3, r2, null);
            Object r10 = r0.l(r1, 4, r2, null);
            Object r7 = r0.l(r1, 5, r2, null);
            Object r6 = r0.l(r1, 6, r2, null);
            Object r5 = r0.l(r1, 7, r2, null);
            Object r9 = r0.l(r1, 8, r2, null);
            Object r4 = r0.l(r1, 9, r2, null);
            Object r15 = r0.l(r1, 10, r2, null);
            Object r16 = r13;
            Object r17 = r8;
            Object r18 = r7;
            Object r19 = r5;
            Object r20 = r4;
            int r21 = 2047;
        L26:
            r0.c(r1);
            return new d(r21, (GlobalNetFlow) r12, (GlobalNetFlow) r16, (GlobalNetFlow) r11, (GlobalNetFlow) r17, (GlobalNetFlow) r10, (GlobalNetFlow) r18, (GlobalNetFlow) r6, (GlobalNetFlow) r19, (GlobalNetFlow) r9, (GlobalNetFlow) r20, (GlobalNetFlow) r15, null);
        L5:
            r20 = null;
            Object r23 = null;
            r19 = null;
            r18 = null;
            Object r24 = null;
            Object r110 = null;
            Object r111 = null;
            Object r112 = null;
            r17 = null;
            r16 = null;
            int r25 = 0;
            boolean r26 = true;
        L6:
            if (r26 == false) goto L25;
            int r27 = r0.S(r1);
            switch(r27) {
                case -1: goto L24;
                case 0: goto L21;
                case 1: goto L20;
                case 2: goto L19;
                case 3: goto L18;
                case 4: goto L17;
                case 5: goto L16;
                case 6: goto L15;
                case 7: goto L14;
                case 8: goto L13;
                case 9: goto L12;
                case 10: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r27);
        L24:
            r3 = 10;
            r26 = false;
            goto L6
        L11:
            r24 = r0.l(r1, r3, GlobalNetFlow.a.a, r24);
            r25 = r25 | Segment.SHARE_MINIMUM;
            goto L6
        L12:
            r20 = r0.l(r1, 9, GlobalNetFlow.a.a, r20);
            r25 = r25 | 512;
        L22:
            r3 = 10;
            goto L6
        L13:
            r23 = r0.l(r1, 8, GlobalNetFlow.a.a, r23);
            r25 = r25 | 256;
            goto L22
        L14:
            r19 = r0.l(r1, 7, GlobalNetFlow.a.a, r19);
            r25 = r25 | TJ.FLAG_FORCESSE3;
            goto L22
        L15:
            r110 = r0.l(r1, 6, GlobalNetFlow.a.a, r110);
            r25 = r25 | 64;
            goto L22
        L16:
            r18 = r0.l(r1, 5, GlobalNetFlow.a.a, r18);
            r25 = r25 | 32;
            goto L22
        L17:
            r111 = r0.l(r1, 4, GlobalNetFlow.a.a, r111);
            r25 = r25 | 16;
            goto L22
        L18:
            r17 = r0.l(r1, 3, GlobalNetFlow.a.a, r17);
            r25 = r25 | 8;
            goto L22
        L19:
            r112 = r0.l(r1, 2, GlobalNetFlow.a.a, r112);
            r25 = r25 | 4;
            goto L22
        L20:
            r16 = r0.l(r1, 1, GlobalNetFlow.a.a, r16);
            r25 = r25 | 2;
            goto L22
        L21:
            r14 = r0.l(r1, 0, GlobalNetFlow.a.a, r14);
            r25 = r25 | 1;
            goto L22
        L25:
            r21 = r25;
            r15 = r24;
            r9 = r23;
            r6 = r110;
            r10 = r111;
            r11 = r112;
            r12 = r14;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            d.l(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            GlobalNetFlow.a r1 = GlobalNetFlow.a.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1)};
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
    }

    @Deprecated
    public /* synthetic */ d(int r2, @SerialName GlobalNetFlow r3, @SerialName GlobalNetFlow r4, @SerialName GlobalNetFlow r5, @SerialName GlobalNetFlow r6, @SerialName GlobalNetFlow r7, @SerialName GlobalNetFlow r8, @SerialName GlobalNetFlow r9, @SerialName GlobalNetFlow r10, @SerialName GlobalNetFlow r11, @SerialName GlobalNetFlow r12, @SerialName GlobalNetFlow r13, u1 r14) {
        if ((r2 & 0) == 0) goto L6;
        k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = null;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = null;
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = null;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = null;
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.e = null;
    L26:
        if ((r2 & 32) != 0) goto L28;
        this.f = null;
    L30:
        if ((r2 & 64) != 0) goto L32;
        this.g = null;
    L34:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = null;
    L38:
        if ((r2 & 256) != 0) goto L40;
        this.i = null;
    L42:
        if ((r2 & 512) != 0) goto L44;
        this.j = null;
    L46:
        if ((r2 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = null;
        return;
    L48:
        this.k = r13;
        return;
    L44:
        this.j = r12;
        goto L46
    L40:
        this.i = r11;
        goto L42
    L36:
        this.h = r10;
        goto L38
    L32:
        this.g = r9;
        goto L34
    L28:
        this.f = r8;
        goto L30
    L24:
        this.e = r7;
        goto L26
    L20:
        this.d = r6;
        goto L22
    L16:
        this.c = r5;
        goto L18
    L12:
        this.b = r4;
        goto L14
    L8:
        this.a = r3;
        goto L10
    }

    @JvmStatic
    public static final void l(@NotNull d r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        boolean r0 = false;
        if (r6.E(r7, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 0, GlobalNetFlow.a.a, r5.a);
    L12:
        if (r6.E(r7, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r6.N(r7, 1, GlobalNetFlow.a.a, r5.b);
    L21:
        if (r6.E(r7, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r6.N(r7, 2, GlobalNetFlow.a.a, r5.c);
    L30:
        if (r6.E(r7, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r6.N(r7, 3, GlobalNetFlow.a.a, r5.d);
    L39:
        if (r6.E(r7, 4) == false) goto L42;
    L40:
        boolean r8 = true;
    L45:
        if (r8 == false) goto L48;
        r6.N(r7, 4, GlobalNetFlow.a.a, r5.e);
    L48:
        if (r6.E(r7, 5) == false) goto L51;
    L49:
        boolean r9 = true;
    L54:
        if (r9 == false) goto L57;
        r6.N(r7, 5, GlobalNetFlow.a.a, r5.f);
    L57:
        if (r6.E(r7, 6) == false) goto L60;
    L58:
        boolean r10 = true;
    L63:
        if (r10 == false) goto L66;
        r6.N(r7, 6, GlobalNetFlow.a.a, r5.g);
    L66:
        if (r6.E(r7, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r6.N(r7, 7, GlobalNetFlow.a.a, r5.h);
    L75:
        if (r6.E(r7, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r6.N(r7, 8, GlobalNetFlow.a.a, r5.i);
    L84:
        if (r6.E(r7, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r6.N(r7, 9, GlobalNetFlow.a.a, r5.j);
    L93:
        if (r6.E(r7, 10) == false) goto L96;
    L94:
        r0 = true;
    L98:
        if (r0 == false) goto L101;
        r6.N(r7, 10, GlobalNetFlow.a.a, r5.k);
        return;
    L101:
        return;
    L96:
        if (r5.k == null) goto L98;
    L87:
        if (r5.j != null) goto L85;
        r13 = false;
        goto L90
    L78:
        if (r5.i != null) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r5.h != null) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r5.g != null) goto L58;
        r10 = false;
        goto L63
    L51:
        if (r5.f != null) goto L49;
        r9 = false;
        goto L54
    L42:
        if (r5.e != null) goto L40;
        r8 = false;
        goto L45
    L33:
        if (r5.d != null) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r5.c != null) goto L22;
        r3 = false;
        goto L27
    L15:
        if (r5.b != null) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r5.a != null) goto L4;
        r1 = false;
        goto L9
    }

    @Nullable
    public final GlobalNetFlow a() {
        return this.a;
    }

    @Nullable
    public final GlobalNetFlow b() {
        return this.c;
    }

    @Nullable
    public final GlobalNetFlow c() {
        return this.e;
    }

    @Nullable
    public final GlobalNetFlow d() {
        return this.g;
    }

    @Nullable
    public final GlobalNetFlow e() {
        return this.h;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r6.j) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.k, r6.k) == true) goto L41;
        return false;
    L41:
        return true;
    }

    @Nullable
    public final GlobalNetFlow f() {
        return this.b;
    }

    @Nullable
    public final GlobalNetFlow g() {
        return this.f;
    }

    @Nullable
    public final GlobalNetFlow h() {
        return this.j;
    }

    public int hashCode() {
        GlobalNetFlow r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        GlobalNetFlow r4 = this.b;
        if (r4 == null) goto L9;
        int r5 = r4.hashCode();
    L10:
        int r6 = (r3 + r5) * 31;
        GlobalNetFlow r7 = this.c;
        if (r7 == null) goto L13;
        int r8 = r7.hashCode();
    L14:
        int r9 = (r6 + r8) * 31;
        GlobalNetFlow r10 = this.d;
        if (r10 == null) goto L17;
        int r11 = r10.hashCode();
    L18:
        int r12 = (r9 + r11) * 31;
        GlobalNetFlow r13 = this.e;
        if (r13 == null) goto L21;
        int r14 = r13.hashCode();
    L22:
        int r15 = (r12 + r14) * 31;
        GlobalNetFlow r16 = this.f;
        if (r16 == null) goto L25;
        int r17 = r16.hashCode();
    L26:
        int r18 = (r15 + r17) * 31;
        GlobalNetFlow r19 = this.g;
        if (r19 == null) goto L29;
        int r20 = r19.hashCode();
    L30:
        int r21 = (r18 + r20) * 31;
        GlobalNetFlow r22 = this.h;
        if (r22 == null) goto L33;
        int r23 = r22.hashCode();
    L34:
        int r24 = (r21 + r23) * 31;
        GlobalNetFlow r25 = this.i;
        if (r25 == null) goto L37;
        int r26 = r25.hashCode();
    L38:
        int r27 = (r24 + r26) * 31;
        GlobalNetFlow r28 = this.j;
        if (r28 == null) goto L41;
        int r29 = r28.hashCode();
    L42:
        int r30 = (r27 + r29) * 31;
        GlobalNetFlow r31 = this.k;
        if (r31 == null) goto L46;
        r1 = r31.hashCode();
    L46:
        return r30 + r1;
    L41:
        r29 = 0;
        goto L42
    L37:
        r26 = 0;
        goto L38
    L33:
        r23 = 0;
        goto L34
    L29:
        r20 = 0;
        goto L30
    L25:
        r17 = 0;
        goto L26
    L21:
        r14 = 0;
        goto L22
    L17:
        r11 = 0;
        goto L18
    L13:
        r8 = 0;
        goto L14
    L9:
        r5 = 0;
        goto L10
    L5:
        r2 = 0;
        goto L6
    }

    @Nullable
    public final GlobalNetFlow i() {
        return this.i;
    }

    @Nullable
    public final GlobalNetFlow j() {
        return this.k;
    }

    @Nullable
    public final GlobalNetFlow k() {
        return this.d;
    }
}
