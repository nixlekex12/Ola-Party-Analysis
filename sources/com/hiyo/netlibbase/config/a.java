package com.hiyo.netlibbase.config;

import com.hiyo.grace.p0;
import com.hiyo.grace.u0;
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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@Serializable
public class a extends BaseNetConfig {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private final g m;

    /* JADX INFO: renamed from: com.hiyo.netlibbase.config.a$a, reason: collision with other inner class name */
    @Metadata
    @Deprecated
    public static final class C0506a implements g0<a> {

        @NotNull
        public static final C0506a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            C0506a r0 = new C0506a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.netlibbase.config.BaseTimeoutConfig", r0, 11);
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
            b = r1;
        }

        private C0506a() {
        }

        @NotNull
        public a a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            int r3 = 10;
            int r4 = 9;
            int r5 = 7;
            int r14 = 0;
            if (r0.m() == false) goto L5;
            g.a r2 = g.a.a;
            Object r15 = r0.z(r1, 0, r2, null);
            Object r12 = r0.z(r1, 1, r2, null);
            Object r11 = r0.z(r1, 2, r2, null);
            Object r8 = r0.z(r1, 3, r2, null);
            Object r10 = r0.z(r1, 4, r2, null);
            Object r6 = r0.z(r1, 5, r2, null);
            boolean r7 = r0.d0(r1, 6);
            boolean r9 = r0.d0(r1, 7);
            boolean r13 = r0.d0(r1, 8);
            boolean r16 = r0.d0(r1, 9);
            Object r17 = r0.l(r1, 10, new kotlinx.serialization.internal.f(z1.a), null);
            boolean r18 = r16;
            boolean r19 = r7;
            boolean r110 = r13;
            Object r20 = r15;
            boolean r111 = r9;
            int r21 = 2047;
        L27:
            r0.c(r1);
            return new a(r21, (g) r20, (g) r12, (g) r11, (g) r8, (g) r10, (g) r6, r19, r111, r110, r18, (List) r17, null);
        L5:
            Object r23 = null;
            Object r24 = null;
            Object r112 = null;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            boolean r25 = false;
            boolean r117 = false;
            boolean r118 = false;
            r110 = false;
            boolean r119 = true;
        L6:
            if (r119 == false) goto L26;
            int r26 = r0.S(r1);
            switch(r26) {
                case -1: goto L25;
                case 0: goto L22;
                case 1: goto L21;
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
            throw new UnknownFieldException(r26);
        L15:
            r118 = r0.d0(r1, 6);
            r14 = r14 | 64;
            goto L6
        L16:
            r112 = r0.z(r1, 5, g.a.a, r112);
            r14 = r14 | 32;
        L20:
            r3 = 10;
            r4 = 9;
            goto L6
        L17:
            r24 = r0.z(r1, 4, g.a.a, r24);
            r14 = r14 | 16;
            goto L20
        L18:
            r113 = r0.z(r1, 3, g.a.a, r113);
            r14 = r14 | 8;
            goto L20
        L19:
            r114 = r0.z(r1, 2, g.a.a, r114);
            r14 = r14 | 4;
            goto L20
        L21:
            r14 = r14 | 2;
            r116 = r0.z(r1, 1, g.a.a, r116);
            r3 = 10;
            r4 = 9;
            r5 = 7;
            goto L6
        L25:
            r4 = 9;
            r5 = 7;
            r119 = false;
            goto L6
        L11:
            r23 = r0.l(r1, r3, new kotlinx.serialization.internal.f(z1.a), r23);
            r14 = r14 | Segment.SHARE_MINIMUM;
        L23:
            r5 = 7;
            goto L6
        L12:
            r25 = r0.d0(r1, r4);
            r14 = r14 | 512;
            goto L23
        L13:
            r110 = r0.d0(r1, 8);
            r14 = r14 | 256;
            goto L23
        L14:
            r117 = r0.d0(r1, r5);
            r14 = r14 | TJ.FLAG_FORCESSE3;
            goto L6
        L22:
            r14 = r14 | 1;
            r115 = r0.z(r1, 0, g.a.a, r115);
            r3 = 10;
            r4 = 9;
            goto L23
        L26:
            r17 = r23;
            boolean r27 = r118;
            r18 = r25;
            r6 = r112;
            r10 = r24;
            r8 = r113;
            r11 = r114;
            r12 = r116;
            r20 = r115;
            r21 = r14;
            r111 = r117;
            r19 = r27;
            goto L27
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            a.p(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            g.a r1 = g.a.a;
            i r2 = i.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r1, r2, r2, r2, r2, kotlinx.serialization.builtins.a.t(new kotlinx.serialization.internal.f(z1.a))};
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
            return C0506a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public a() {
        this.m = new g(0, 0, 0, 7, null);
    }

    @Deprecated
    public /* synthetic */ a(int r3, @SerialName g r4, @SerialName g r5, @SerialName g r6, @SerialName g r7, @SerialName g r8, @SerialName g r9, @SerialName boolean r10, @SerialName boolean r11, @SerialName boolean r12, @SerialName boolean r13, @SerialName List r14, u1 r15) {
        if ((r3 & 0) == 0) goto L5;
        k1.a(r3, 0, C0506a.a.getDescriptor());
    L5:
        super(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
        this.m = new g(0, 0, 0, 7, null);
    }

    private final g o(int r2) {
        if (d() == false) goto L21;
        if (r2 == 1) goto L26;
        if (r2 == 2) goto L25;
        if (r2 == 3) goto L24;
        if (r2 == 4) goto L23;
        if (r2 != 5) goto L21;
        return i();
    L23:
        return h();
    L24:
        return g();
    L25:
        return f();
    L26:
        return j();
    L21:
        return e();
    }

    @JvmStatic
    public static final void p(@NotNull a r1, @NotNull kotlinx.serialization.encoding.d r2, @NotNull kotlinx.serialization.descriptors.f r3) {
        Intrinsics.checkNotNullParameter(r1, "self");
        Intrinsics.checkNotNullParameter(r2, "output");
        Intrinsics.checkNotNullParameter(r3, "serialDesc");
        BaseNetConfig.m(r1, r2, r3);
    }

    @NotNull
    public final g n(@NotNull p0 r11, int r12) {
        Intrinsics.checkNotNullParameter(r11, "context");
        g r13 = o(r12);
        long r0 = r13.a();
        long r2 = r13.b();
        long r4 = r13.c();
        u0 r14 = r11.b().w();
        if (r14.b() <= 0) goto L5;
        g r15 = this.m;
        r0 = r14.b();
    L6:
        r15.g(r0);
        if (r14.m() <= 0) goto L9;
        this.m.h(r14.m());
    L11:
        if (r14.n() <= 0) goto L13;
        this.m.i(r14.n());
    L15:
        return this.m;
    L13:
        this.m.i(r2);
        goto L15
    L9:
        this.m.h(r4);
        goto L11
    L5:
        r15 = this.m;
        goto L6
    }
}
