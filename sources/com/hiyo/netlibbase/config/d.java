package com.hiyo.netlibbase.config;

import java.util.List;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class d extends com.hiyo.netlibbase.config.a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private com.hiyo.netlibbase.config.b n;

    @Metadata
    @Deprecated
    public static final class a implements g0<d> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.OkHttpConfig", r0, 12);
            r1.l("timeout_config_default", true);
            r1.l("timeout_config_wifi", true);
            r1.l("timeout_config_5g", true);
            r1.l("timeout_config_4g", true);
            r1.l("timeout_config_3g", true);
            r1.l("timeout_config_2g", true);
            r1.l("enable_cache", true);
            r1.l("enable_http2", true);
            r1.l("enable_switch_timeout", true);
            r1.l("trust_all_cert", true);
            r1.l("trust_cert_hosts", true);
            r1.l("connectionpool_config", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public d a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            int r4 = 10;
            int r5 = 9;
            int r15 = 0;
            if (r0.m() == false) goto L5;
            g.a r2 = g.a.a;
            Object r16 = r0.z(r1, 0, r2, null);
            Object r13 = r0.z(r1, 1, r2, null);
            Object r12 = r0.z(r1, 2, r2, null);
            Object r9 = r0.z(r1, 3, r2, null);
            Object r11 = r0.z(r1, 4, r2, null);
            Object r3 = r0.z(r1, 5, r2, null);
            boolean r7 = r0.d0(r1, 6);
            boolean r6 = r0.d0(r1, 7);
            boolean r8 = r0.d0(r1, 8);
            boolean r10 = r0.d0(r1, 9);
            Object r14 = r0.l(r1, 10, new kotlinx.serialization.internal.f(z1.a), null);
            Object r17 = r0.l(r1, 11, com.hiyo.netlibbase.config.b.a.a, null);
            boolean r18 = r10;
            boolean r19 = r7;
            boolean r110 = r8;
            Object r20 = r16;
            boolean r111 = r6;
            int r21 = 4095;
        L29:
            r0.c(r1);
            return new d(r21, (g) r20, (g) r13, (g) r12, (g) r9, (g) r11, (g) r3, r19, r111, r110, r18, (List) r14, (com.hiyo.netlibbase.config.b) r17, null);
        L5:
            int r23 = 11;
            Object r24 = null;
            Object r25 = null;
            Object r26 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            boolean r27 = false;
            boolean r117 = false;
            boolean r118 = false;
            r110 = false;
            boolean r28 = true;
        L6:
            if (r28 == false) goto L28;
            int r29 = r0.S(r1);
            switch(r29) {
                case -1: goto L27;
                case 0: goto L24;
                case 1: goto L23;
                case 2: goto L21;
                case 3: goto L20;
                case 4: goto L19;
                case 5: goto L18;
                case 6: goto L16;
                case 7: goto L15;
                case 8: goto L14;
                case 9: goto L13;
                case 10: goto L12;
                case 11: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r29);
        L27:
            r4 = 10;
            r5 = 9;
            r28 = false;
            goto L6
        L11:
            r24 = r0.l(r1, r23, com.hiyo.netlibbase.config.b.a.a, r24);
            r15 = r15 | 2048;
            goto L6
        L12:
            r25 = r0.l(r1, r4, new kotlinx.serialization.internal.f(z1.a), r25);
            r15 = r15 | Segment.SHARE_MINIMUM;
        L17:
            r23 = 11;
            goto L6
        L13:
            r27 = r0.d0(r1, r5);
            r15 = r15 | 512;
            goto L17
        L14:
            r110 = r0.d0(r1, 8);
            r15 = r15 | 256;
            goto L17
        L15:
            r117 = r0.d0(r1, 7);
            r15 = r15 | TJ.FLAG_FORCESSE3;
            goto L17
        L16:
            r118 = r0.d0(r1, 6);
            r15 = r15 | 64;
            goto L17
        L18:
            r112 = r0.z(r1, 5, g.a.a, r112);
            r15 = r15 | 32;
        L22:
            r23 = 11;
            r4 = 10;
            goto L6
        L19:
            r26 = r0.z(r1, 4, g.a.a, r26);
            r15 = r15 | 16;
            goto L22
        L20:
            r113 = r0.z(r1, 3, g.a.a, r113);
            r15 = r15 | 8;
            goto L22
        L21:
            r114 = r0.z(r1, 2, g.a.a, r114);
            r15 = r15 | 4;
            goto L22
        L23:
            r15 = r15 | 2;
            r116 = r0.z(r1, 1, g.a.a, r116);
        L25:
            r23 = 11;
            r4 = 10;
            r5 = 9;
            goto L6
        L24:
            r15 = r15 | 1;
            r115 = r0.z(r1, 0, g.a.a, r115);
            goto L25
        L28:
            r20 = r115;
            r3 = r112;
            r21 = r15;
            r11 = r26;
            r9 = r113;
            r12 = r114;
            r111 = r117;
            r19 = r118;
            r18 = r27;
            r13 = r116;
            r17 = r24;
            r14 = r25;
            goto L29
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            d.r(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            g.a r1 = g.a.a;
            i r2 = i.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r1, r2, r2, r2, r2, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a)), kotlinx.serialization.builtins.a.t(com.hiyo.netlibbase.config.b.a.a)};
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
        this.n = new com.hiyo.netlibbase.config.b();
    }

    @Deprecated
    public /* synthetic */ d(int r17, @SerialName g r18, @SerialName g r19, @SerialName g r20, @SerialName g r21, @SerialName g r22, @SerialName g r23, @SerialName boolean r24, @SerialName boolean r25, @SerialName boolean r26, @SerialName boolean r27, @SerialName List r28, @SerialName com.hiyo.netlibbase.config.b r29, u1 r30) {
        if ((r17 & 0) == 0) goto L5;
        k1.a(r17, 0, a.a.getDescriptor());
    L5:
        super(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r30);
        if ((r17 & 2048) != 0) goto L8;
        com.hiyo.netlibbase.config.b r0 = new com.hiyo.netlibbase.config.b();
    L9:
        this.n = r0;
        return;
    L8:
        r0 = r29;
        goto L9
    }

    @JvmStatic
    public static final void r(@NotNull d r4, @NotNull kotlinx.serialization.encoding.d r5, @NotNull kotlinx.serialization.descriptors.f r6) {
        Intrinsics.checkNotNullParameter(r4, "self");
        Intrinsics.checkNotNullParameter(r5, "output");
        Intrinsics.checkNotNullParameter(r6, "serialDesc");
        com.hiyo.netlibbase.config.a.p(r4, r5, r6);
        boolean r2 = true;
        if (r5.E(r6, 11) == false) goto L6;
    L9:
        if (r2 == false) goto L12;
        r5.N(r6, 11, com.hiyo.netlibbase.config.b.a.a, r4.n);
        return;
    L12:
        return;
    L6:
        if (Intrinsics.c(r4.n, new com.hiyo.netlibbase.config.b()) == false) goto L9;
        r2 = false;
        goto L9
    }

    @Override // com.hiyo.netlibbase.config.BaseNetConfig
    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (Intrinsics.c(d.class, r4.getClass()) == false) goto L15;
        if (super.equals(r4) == true) goto L14;
        return false;
    L14:
        return Intrinsics.c(this.n, ((d) r4).n);
    }

    @Override // com.hiyo.netlibbase.config.BaseNetConfig
    public int hashCode() {
        int r0 = super.hashCode() * 31;
        com.hiyo.netlibbase.config.b r1 = this.n;
        int r2 = 0;
        if (r1 == null) goto L7;
        if (r1 == null) goto L7;
        r2 = r1.hashCode();
    L7:
        return r0 + r2;
    }

    @Nullable
    public final com.hiyo.netlibbase.config.b q() {
        return this.n;
    }
}
