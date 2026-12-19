package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.protobuf.ProtoNumber;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class g {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;
    private final long e;
    private final int f;

    @NotNull
    private final byte[] g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @NotNull
    private final Map<String, String> j;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<g> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.AppSessionChatRequest", r0, 10);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toUidType", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("toUid", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(10));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public g a(@NotNull kotlinx.serialization.encoding.e r33) {
            Intrinsics.checkNotNullParameter(r33, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r33.b(r1);
            int r3 = 9;
            int r7 = 3;
            if (r0.m() == false) goto L5;
            long r13 = r0.g(r1, 0);
            long r15 = r0.g(r1, 1);
            long r10 = r0.g(r1, 2);
            String r2 = r0.k(r1, 3);
            long r17 = r0.g(r1, 4);
            int r6 = r0.h(r1, 5);
            Object r5 = r0.z(r1, 6, kotlinx.serialization.internal.k.c, null);
            String r4 = r0.k(r1, 7);
            String r8 = r0.k(r1, 8);
            z1 r9 = z1.a;
            Object r11 = r0.z(r1, 9, new kotlinx.serialization.internal.t0(r9, r9), null);
            String r19 = r2;
            String r24 = r4;
            int r22 = r6;
            String r25 = r8;
            long r20 = r17;
            int r12 = 1023;
            long r18 = r10;
        L26:
            r0.c(r1);
            return new g(r12, r13, r15, r18, r19, r20, r22, (byte[]) r5, r24, r25, (Map) r11, null);
        L5:
            long r14 = 0;
            Object r16 = null;
            Object r110 = null;
            String r111 = null;
            String r112 = null;
            String r113 = null;
            long r21 = 0;
            long r23 = 0;
            long r26 = 0;
            int r27 = 0;
            r12 = 0;
            boolean r28 = true;
        L6:
            if (r28 == false) goto L25;
            int r114 = r0.S(r1);
            switch(r114) {
                case -1: goto L24;
                case 0: goto L22;
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L18;
                case 4: goto L16;
                case 5: goto L15;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L12;
                case 9: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r114);
        L20:
            r14 = r0.g(r1, 2);
            r12 = r12 | 4;
            goto L6
        L21:
            r23 = r0.g(r1, 1);
            r12 = r12 | 2;
        L23:
            r3 = 9;
            goto L6
        L22:
            r21 = r0.g(r1, 0);
            r12 = r12 | 1;
            goto L23
        L24:
            r3 = 9;
            r28 = false;
            goto L6
        L11:
            z1 r29 = z1.a;
            r16 = r0.z(r1, r3, new kotlinx.serialization.internal.t0(r29, r29), r16);
            r12 = r12 | 512;
        L17:
            r7 = 3;
            goto L6
        L12:
            r113 = r0.k(r1, 8);
            r12 = r12 | 256;
            goto L17
        L13:
            r112 = r0.k(r1, 7);
            r12 = r12 | TJ.FLAG_FORCESSE3;
            goto L17
        L14:
            r110 = r0.z(r1, 6, kotlinx.serialization.internal.k.c, r110);
            r12 = r12 | 64;
            goto L17
        L15:
            r27 = r0.h(r1, 5);
            r12 = r12 | 32;
            goto L17
        L16:
            r26 = r0.g(r1, 4);
            r12 = r12 | 16;
            goto L17
        L18:
            r111 = r0.k(r1, r7);
            r12 = r12 | 8;
            goto L6
        L25:
            r11 = r16;
            r5 = r110;
            r19 = r111;
            long r210 = r23;
            r22 = r27;
            long r30 = r26;
            r24 = r112;
            r25 = r113;
            r18 = r14;
            r13 = r21;
            r15 = r210;
            r20 = r30;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            g.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r2, r1, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, r2, r2, new kotlinx.serialization.internal.t0(r2, r2)};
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
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {
        private long a;
        private long b;
        private long c;

        @NotNull
        private String d;
        private long e;
        private int f;

        @NotNull
        private byte[] g;

        @NotNull
        private String h;

        @NotNull
        private String i;

        @NotNull
        private Map<String, String> j;

        @Nullable
        private g k;

        public b() {
            this.d = "";
            this.g = new byte[0];
            this.h = "";
            this.i = "";
            this.j = kotlin.collections.j0.h();
        }

        @NotNull
        public final g a() {
            g r1 = this.k;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new g(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.g = r2;
            return this;
        }

        @NotNull
        public final b d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "extension");
            this.i = r2;
            return this;
        }

        @NotNull
        public final b e(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "extensions");
            this.j = r2;
            return this;
        }

        @NotNull
        public final b f(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b g(int r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "toUidType");
            this.d = r2;
            return this;
        }

        @NotNull
        public final b i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
            this.h = r2;
            return this;
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final kotlinx.serialization.c<g> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public g() {
        this(0, 0, 0, null, 0, 0, null, null, null, null, 1023, null);
    }

    @Deprecated
    public /* synthetic */ g(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) String r16, @ProtoNumber(number = 5) long r17, @ProtoNumber(number = 6) int r19, @ProtoNumber(number = 7) byte[] r20, @ProtoNumber(number = 8) String r21, @ProtoNumber(number = 9) String r22, @ProtoNumber(number = 10) Map r23, u1 r24) {
        if ((r9 & 0) == 0) goto L5;
        kotlinx.serialization.internal.k1.a(r9, 0, a.a.getDescriptor());
    L5:
        long r4 = 0;
        if ((r9 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r9 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r9 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r9 & 8) != 0) goto L20;
        this.d = "";
    L22:
        if ((r9 & 16) == 0) goto L25;
        r4 = r17;
    L25:
        this.e = r4;
        if ((r9 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r9 & 64) != 0) goto L32;
        this.g = new byte[0];
    L34:
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = "";
    L38:
        if ((r9 & 256) != 0) goto L40;
        this.i = "";
    L42:
        if ((r9 & 512) != 0) goto L44;
        Map r1 = kotlin.collections.j0.h();
    L45:
        this.j = r1;
        return;
    L44:
        r1 = r23;
        goto L45
    L40:
        this.i = r22;
        goto L42
    L36:
        this.h = r21;
        goto L38
    L32:
        this.g = r20;
        goto L34
    L28:
        this.f = r19;
        goto L30
    L20:
        this.d = r16;
        goto L22
    L16:
        this.c = r14;
        goto L18
    L12:
        this.b = r12;
        goto L14
    L8:
        this.a = r10;
        goto L10
    }

    public g(long r2, long r4, long r6, @NotNull String r8, long r9, int r11, @NotNull byte[] r12, @NotNull String r13, @NotNull String r14, @NotNull Map<String, String> r15) {
        Intrinsics.checkNotNullParameter(r8, "toUidType");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r13, "uuid");
        Intrinsics.checkNotNullParameter(r14, "extension");
        Intrinsics.checkNotNullParameter(r15, "extensions");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
        this.f = r11;
        this.g = r12;
        this.h = r13;
        this.i = r14;
        this.j = r15;
    }

    public /* synthetic */ g(long r16, long r18, long r20, String r22, long r23, int r25, byte[] r26, String r27, String r28, Map r29, int r30, DefaultConstructorMarker r31) {
        long r2 = 0;
        if ((r30 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r30 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r30 & 4) == 0) goto L13;
        long r8 = 0;
    L14:
        String r10 = "";
        if ((r30 & 8) == 0) goto L17;
        String r1 = "";
    L19:
        if ((r30 & 16) != 0) goto L23;
        r2 = r23;
    L23:
        if ((r30 & 32) == 0) goto L25;
        int r11 = 0;
    L27:
        if ((r30 & 64) == 0) goto L29;
        byte[] r12 = new byte[0];
    L31:
        if ((r30 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r13 = "";
    L35:
        if ((r30 & 256) != 0) goto L39;
        r10 = r28;
    L39:
        if ((r30 & 512) == 0) goto L41;
        Map r0 = kotlin.collections.j0.h();
    L42:
        this(r4, r6, r8, r1, r2, r11, r12, r13, r10, r0);
        return;
    L41:
        r0 = r29;
        goto L42
    L33:
        r13 = r27;
        goto L35
    L29:
        r12 = r26;
        goto L31
    L25:
        r11 = r25;
        goto L27
    L17:
        r1 = r22;
        goto L19
    L13:
        r8 = r20;
        goto L14
    L9:
        r6 = r18;
        goto L11
    L5:
        r4 = r16;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull g r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
        Intrinsics.checkNotNullParameter(r9, "self");
        Intrinsics.checkNotNullParameter(r10, "output");
        Intrinsics.checkNotNullParameter(r11, "serialDesc");
        boolean r0 = false;
        if (r10.E(r11, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r10.I(r11, 0, r9.a);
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
        boolean r5 = true;
    L27:
        if (r5 == false) goto L30;
        r10.I(r11, 2, r9.c);
    L30:
        if (r10.E(r11, 3) == false) goto L33;
    L31:
        boolean r6 = true;
    L36:
        if (r6 == false) goto L39;
        r10.C(r11, 3, r9.d);
    L39:
        if (r10.E(r11, 4) == false) goto L42;
    L40:
        boolean r3 = true;
    L45:
        if (r3 == false) goto L48;
        r10.I(r11, 4, r9.e);
    L48:
        if (r10.E(r11, 5) == false) goto L51;
    L49:
        boolean r4 = true;
    L54:
        if (r4 == false) goto L57;
        r10.y(r11, 5, r9.f);
    L57:
        if (r10.E(r11, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r10.h0(r11, 6, kotlinx.serialization.internal.k.c, r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r8 = true;
    L72:
        if (r8 == false) goto L75;
        r10.C(r11, 7, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r10.C(r11, 8, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        r0 = true;
    L89:
        if (r0 == false) goto L92;
        z1 r13 = z1.a;
        r10.h0(r11, 9, new kotlinx.serialization.internal.t0(r13, r13), r9.j);
        return;
    L92:
        return;
    L87:
        if (Intrinsics.c(r9.j, kotlin.collections.j0.h()) == true) goto L89;
    L78:
        if (Intrinsics.c(r9.i, "") == false) goto L76;
        r12 = false;
        goto L81
    L69:
        if (Intrinsics.c(r9.h, "") == false) goto L67;
        r8 = false;
        goto L72
    L60:
        if (Intrinsics.c(r9.g, new byte[0]) == false) goto L58;
        r7 = false;
        goto L63
    L51:
        if (r9.f != 0) goto L49;
        r4 = false;
        goto L54
    L42:
        if (r9.e != 0) goto L40;
        r3 = false;
        goto L45
    L33:
        if (Intrinsics.c(r9.d, "") == false) goto L31;
        r6 = false;
        goto L36
    L24:
        if (r9.c != 0) goto L22;
        r5 = false;
        goto L27
    L15:
        if (r9.b != 0) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r9.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final byte[] a() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(g.class)), this);
    }
}
