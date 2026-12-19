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
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public final class c extends com.hiyo.netlibbase.config.a {

    @NotNull
    public static final b Companion = null;

    @Nullable
    private e n;
    private boolean o;
    private int p;

    @Metadata
    @Deprecated
    public static final class a implements g0<c> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.CronetConfig", r0, 14);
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
            r1.l("quic_config", true);
            r1.l("native_timeout", true);
            r1.l("websocket_buffer", true);
            b = r1;
        }

        private a() {
        }

        @NotNull
        public c a(@NotNull kotlinx.serialization.encoding.e r31) {
            Intrinsics.checkNotNullParameter(r31, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r31.b(r1);
            int r6 = 10;
            Object r3 = null;
            if (r0.m() == false) goto L5;
            g.a r2 = g.a.a;
            Object r4 = r0.z(r1, 0, r2, null);
            Object r15 = r0.z(r1, 1, r2, null);
            Object r14 = r0.z(r1, 2, r2, null);
            Object r11 = r0.z(r1, 3, r2, null);
            Object r13 = r0.z(r1, 4, r2, null);
            Object r5 = r0.z(r1, 5, r2, null);
            boolean r9 = r0.d0(r1, 6);
            boolean r8 = r0.d0(r1, 7);
            boolean r10 = r0.d0(r1, 8);
            boolean r7 = r0.d0(r1, 9);
            Object r12 = r0.l(r1, 10, new kotlinx.serialization.internal.f(z1.a), null);
            Object r16 = r0.l(r1, 11, e.a.a, null);
            boolean r20 = r0.d0(r1, 12);
            boolean r17 = r7;
            boolean r25 = r8;
            boolean r26 = r9;
            boolean r18 = r10;
            int r21 = r0.h(r1, 13);
            int r19 = 16383;
        L32:
            r0.c(r1);
            return new c(r19, (g) r4, (g) r15, (g) r14, (g) r11, (g) r13, (g) r5, r26, r25, r18, r17, (List) r12, (e) r16, r20, r21, null);
        L5:
            int r22 = 13;
            Object r23 = null;
            Object r24 = null;
            Object r110 = null;
            Object r111 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            int r27 = 0;
            boolean r28 = false;
            boolean r29 = false;
            r25 = false;
            r26 = false;
            boolean r210 = false;
            int r211 = 0;
            boolean r212 = true;
        L6:
            if (r212 == false) goto L31;
            int r30 = r0.S(r1);
            switch(r30) {
                case -1: goto L30;
                case 0: goto L27;
                case 1: goto L26;
                case 2: goto L25;
                case 3: goto L24;
                case 4: goto L23;
                case 5: goto L22;
                case 6: goto L20;
                case 7: goto L19;
                case 8: goto L17;
                case 9: goto L16;
                case 10: goto L15;
                case 11: goto L14;
                case 12: goto L12;
                case 13: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r30);
        L14:
            r110 = r0.l(r1, 11, e.a.a, r110);
            r27 = r27 | 2048;
        L18:
            r22 = 13;
            goto L6
        L15:
            r112 = r0.l(r1, r6, new kotlinx.serialization.internal.f(z1.a), r112);
            r27 = r27 | Segment.SHARE_MINIMUM;
            goto L18
        L16:
            r29 = r0.d0(r1, 9);
            r27 = r27 | 512;
            goto L18
        L17:
            r210 = r0.d0(r1, 8);
            r27 = r27 | 256;
            goto L18
        L19:
            r25 = r0.d0(r1, 7);
            r27 = r27 | TJ.FLAG_FORCESSE3;
        L21:
            r22 = 13;
            goto L6
        L20:
            r26 = r0.d0(r1, 6);
            r27 = r27 | 64;
            goto L21
        L22:
            r111 = r0.z(r1, 5, g.a.a, r111);
            r27 = r27 | 32;
        L28:
            r22 = 13;
            r6 = 10;
            goto L6
        L23:
            r113 = r0.z(r1, 4, g.a.a, r113);
            r27 = r27 | 16;
            goto L28
        L24:
            r114 = r0.z(r1, 3, g.a.a, r114);
            r27 = r27 | 8;
            goto L28
        L25:
            r23 = r0.z(r1, 2, g.a.a, r23);
            r27 = r27 | 4;
            goto L28
        L26:
            r24 = r0.z(r1, 1, g.a.a, r24);
            r27 = r27 | 2;
            goto L28
        L27:
            r3 = r0.z(r1, 0, g.a.a, r3);
            r27 = r27 | 1;
            goto L28
        L30:
            r6 = 10;
            r212 = false;
            goto L6
        L11:
            r211 = r0.h(r1, r22);
            r27 = r27 | Segment.SIZE;
            goto L6
        L12:
            r28 = r0.d0(r1, 12);
            r27 = r27 | 4096;
            goto L6
        L31:
            r19 = r27;
            r5 = r111;
            r11 = r114;
            r20 = r28;
            r17 = r29;
            r18 = r210;
            r21 = r211;
            r15 = r24;
            r12 = r112;
            r13 = r113;
            r14 = r23;
            r4 = r3;
            r16 = r110;
            goto L32
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            c.t(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            g.a r1 = g.a.a;
            i r2 = i.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r1, r2, r2, r2, r2, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a)), kotlinx.serialization.builtins.a.t(e.a.a), r2, p0.a};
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
            b(r1, (c) r2);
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
        public final kotlinx.serialization.c<c> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public c() {
    }

    @Deprecated
    public /* synthetic */ c(int r17, @SerialName g r18, @SerialName g r19, @SerialName g r20, @SerialName g r21, @SerialName g r22, @SerialName g r23, @SerialName boolean r24, @SerialName boolean r25, @SerialName boolean r26, @SerialName boolean r27, @SerialName List r28, @SerialName e r29, @SerialName boolean r30, @SerialName int r31, u1 r32) {
        if ((r17 & 0) == 0) goto L5;
        k1.a(r17, 0, a.a.getDescriptor());
    L5:
        super(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r32);
        if ((r17 & 2048) != 0) goto L8;
        e r0 = null;
    L9:
        this.n = r0;
        if ((r17 & 4096) != 0) goto L12;
        int r1 = 0;
        this.o = false;
    L14:
        if ((r17 & Segment.SIZE) == 0) goto L17;
        r1 = r31;
    L17:
        this.p = r1;
        return;
    L12:
        r1 = 0;
        this.o = r30;
        goto L14
    L8:
        r0 = r29;
        goto L9
    }

    @JvmStatic
    public static final void t(@NotNull c r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
        Intrinsics.checkNotNullParameter(r5, "self");
        Intrinsics.checkNotNullParameter(r6, "output");
        Intrinsics.checkNotNullParameter(r7, "serialDesc");
        com.hiyo.netlibbase.config.a.p(r5, r6, r7);
        boolean r2 = false;
        if (r6.E(r7, 11) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r6.N(r7, 11, e.a.a, r5.n);
    L12:
        if (r6.E(r7, 12) == false) goto L15;
    L13:
        boolean r3 = true;
    L18:
        if (r3 == false) goto L21;
        r6.B(r7, 12, r5.o);
    L21:
        if (r6.E(r7, 13) == false) goto L24;
    L22:
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        r6.y(r7, 13, r5.p);
        return;
    L29:
        return;
    L24:
        if (r5.p == 0) goto L26;
    L15:
        if (r5.o == true) goto L13;
        r3 = false;
        goto L18
    L6:
        if (r5.n != null) goto L4;
        r1 = false;
        goto L9
    }

    public final boolean q() {
        return this.o;
    }

    @Nullable
    public final e r() {
        return this.n;
    }

    public final int s() {
        return this.p;
    }
}
