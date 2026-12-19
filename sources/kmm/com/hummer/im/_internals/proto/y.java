package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class y {

    @NotNull
    public static final b Companion = null;
    private final int a;

    @NotNull
    private final byte[] b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final boolean f;
    private final int g;
    private final int h;
    private final int i;
    private final boolean j;
    private final int k;
    private final boolean l;
    private final int m;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<y> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.HistoryProto.HistoryMsg", r0, 13);
            r1.l("action", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("timeStamp", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("owner", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("markRevoked", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("replyCount", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("replyType", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("markReplyRevoked", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("revokeType", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("markRead", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("attribute", true);
            r1.r(new ProtoNumber.Impl(13));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public y a(@NotNull kotlinx.serialization.encoding.e r35) {
            Intrinsics.checkNotNullParameter(r35, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r35.b(r1);
            int r4 = 11;
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            Object r3 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, null);
            long r13 = r0.g(r1, 2);
            String r10 = r0.k(r1, 3);
            String r12 = r0.k(r1, 4);
            boolean r9 = r0.d0(r1, 5);
            int r8 = r0.h(r1, 6);
            int r7 = r0.h(r1, 7);
            int r11 = r0.h(r1, 8);
            boolean r6 = r0.d0(r1, 9);
            int r5 = r0.h(r1, 10);
            int r16 = r2;
            boolean r28 = r0.d0(r1, 11);
            int r27 = r5;
            boolean r26 = r6;
            int r24 = r7;
            int r23 = r8;
            boolean r22 = r9;
            String r20 = r10;
            int r25 = r11;
            String r21 = r12;
            long r18 = r13;
            int r29 = r0.h(r1, 12);
            int r15 = 8191;
        L28:
            r0.c(r1);
            return new y(r15, r16, (byte[]) r3, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, null);
        L5:
            int r14 = 12;
            r3 = null;
            String r210 = null;
            String r211 = null;
            long r212 = 0;
            int r17 = 0;
            r15 = 0;
            boolean r19 = false;
            int r110 = 0;
            boolean r111 = false;
            int r112 = 0;
            int r213 = 0;
            boolean r214 = false;
            int r215 = 0;
            int r216 = 0;
            boolean r217 = true;
        L6:
            if (r217 == false) goto L27;
            int r113 = r0.S(r1);
            switch(r113) {
                case -1: goto L26;
                case 0: goto L24;
                case 1: goto L23;
                case 2: goto L22;
                case 3: goto L20;
                case 4: goto L19;
                case 5: goto L18;
                case 6: goto L17;
                case 7: goto L16;
                case 8: goto L15;
                case 9: goto L14;
                case 10: goto L13;
                case 11: goto L12;
                case 12: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r113);
        L22:
            r212 = r0.g(r1, 2);
            r15 = r15 | 4;
            goto L6
        L23:
            r3 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, r3);
            r15 = r15 | 2;
        L25:
            r14 = 12;
            r4 = 11;
            goto L6
        L24:
            r17 = r0.h(r1, 0);
            r15 = r15 | 1;
            goto L25
        L26:
            r14 = 12;
            r217 = false;
            goto L6
        L11:
            r216 = r0.h(r1, r14);
            r15 = r15 | 4096;
            goto L6
        L12:
            r19 = r0.d0(r1, r4);
            r15 = r15 | 2048;
            goto L6
        L13:
            r110 = r0.h(r1, 10);
            r15 = r15 | Segment.SHARE_MINIMUM;
            goto L6
        L14:
            r111 = r0.d0(r1, 9);
            r15 = r15 | 512;
            goto L6
        L15:
            r215 = r0.h(r1, 8);
            r15 = r15 | 256;
            goto L6
        L16:
            r112 = r0.h(r1, 7);
            r15 = r15 | TJ.FLAG_FORCESSE3;
            goto L6
        L17:
            r213 = r0.h(r1, 6);
            r15 = r15 | 64;
            goto L6
        L18:
            r214 = r0.d0(r1, 5);
            r15 = r15 | 32;
            goto L6
        L19:
            r211 = r0.k(r1, 4);
            r15 = r15 | 16;
            goto L6
        L20:
            r210 = r0.k(r1, 3);
            r15 = r15 | 8;
            goto L6
        L27:
            r28 = r19;
            r29 = r216;
            r16 = r17;
            r27 = r110;
            String r31 = r211;
            r26 = r111;
            long r32 = r212;
            r24 = r112;
            r23 = r213;
            r18 = r32;
            r20 = r210;
            r25 = r215;
            r22 = r214;
            r21 = r31;
            goto L28
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull y r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            y.k(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.k.c, kotlinx.serialization.internal.z0.a, r2, r2, r3, r1, r1, r1, r3, r1, r3, r1};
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
            b(r1, (y) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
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
        public final kotlinx.serialization.c<y> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new b(null);
    }

    public y() {
        this(0, null, 0, null, null, false, 0, 0, 0, false, 0, false, 0, 8191, null);
    }

    @Deprecated
    public /* synthetic */ y(int r7, @ProtoNumber(number = 1) int r8, @ProtoNumber(number = 2) byte[] r9, @ProtoNumber(number = 3) long r10, @ProtoNumber(number = 4) String r12, @ProtoNumber(number = 5) String r13, @ProtoNumber(number = 6) boolean r14, @ProtoNumber(number = 7) int r15, @ProtoNumber(number = 8) int r16, @ProtoNumber(number = 9) int r17, @ProtoNumber(number = 10) boolean r18, @ProtoNumber(number = 11) int r19, @ProtoNumber(number = 12) boolean r20, @ProtoNumber(number = 13) int r21, u1 r22) {
        if ((r7 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r7, 0, a.a.getDescriptor());
    L6:
        if ((r7 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r7 & 2) != 0) goto L12;
        this.b = new byte[0];
    L14:
        if ((r7 & 4) != 0) goto L16;
        long r4 = 0;
    L17:
        this.c = r4;
        if ((r7 & 8) != 0) goto L20;
        this.d = "";
    L22:
        if ((r7 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r7 & 32) != 0) goto L28;
        this.f = false;
    L30:
        if ((r7 & 64) != 0) goto L32;
        this.g = 0;
    L34:
        if ((r7 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
    L38:
        if ((r7 & 256) != 0) goto L40;
        this.i = 0;
    L42:
        if ((r7 & 512) != 0) goto L44;
        this.j = false;
    L46:
        if ((r7 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = 0;
    L50:
        if ((r7 & 2048) != 0) goto L52;
        this.l = false;
    L54:
        if ((r7 & 4096) != 0) goto L56;
        this.m = 0;
        return;
    L56:
        this.m = r21;
        return;
    L52:
        this.l = r20;
        goto L54
    L48:
        this.k = r19;
        goto L50
    L44:
        this.j = r18;
        goto L46
    L40:
        this.i = r17;
        goto L42
    L36:
        this.h = r16;
        goto L38
    L32:
        this.g = r15;
        goto L34
    L28:
        this.f = r14;
        goto L30
    L24:
        this.e = r13;
        goto L26
    L20:
        this.d = r12;
        goto L22
    L16:
        r4 = r10;
        goto L17
    L12:
        this.b = r9;
        goto L14
    L8:
        this.a = r8;
        goto L10
    }

    public y(int r2, @NotNull byte[] r3, long r4, @NotNull String r6, @NotNull String r7, boolean r8, int r9, int r10, int r11, boolean r12, int r13, boolean r14, int r15) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r6, "uuid");
        Intrinsics.checkNotNullParameter(r7, "owner");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
        this.l = r14;
        this.m = r15;
    }

    public /* synthetic */ y(int r16, byte[] r17, long r18, String r20, String r21, boolean r22, int r23, int r24, int r25, boolean r26, int r27, boolean r28, int r29, int r30, DefaultConstructorMarker r31) {
        int r2 = 0;
        if ((r30 & 1) == 0) goto L5;
        int r1 = 0;
    L7:
        if ((r30 & 2) == 0) goto L9;
        byte[] r3 = new byte[0];
    L11:
        if ((r30 & 4) == 0) goto L13;
        long r4 = 0;
    L14:
        String r7 = "";
        if ((r30 & 8) == 0) goto L17;
        String r6 = "";
    L19:
        if ((r30 & 16) != 0) goto L23;
        r7 = r21;
    L23:
        if ((r30 & 32) == 0) goto L25;
        boolean r8 = false;
    L27:
        if ((r30 & 64) == 0) goto L29;
        int r9 = 0;
    L31:
        if ((r30 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r10 = 0;
    L35:
        if ((r30 & 256) == 0) goto L37;
        int r11 = 0;
    L39:
        if ((r30 & 512) == 0) goto L41;
        boolean r12 = false;
    L43:
        if ((r30 & Segment.SHARE_MINIMUM) == 0) goto L45;
        int r13 = 0;
    L47:
        if ((r30 & 2048) == 0) goto L49;
        boolean r14 = false;
    L51:
        if ((r30 & 4096) != 0) goto L54;
        r2 = r29;
    L54:
        this(r1, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13, r14, r2);
        return;
    L49:
        r14 = r28;
        goto L51
    L45:
        r13 = r27;
        goto L47
    L41:
        r12 = r26;
        goto L43
    L37:
        r11 = r25;
        goto L39
    L33:
        r10 = r24;
        goto L35
    L29:
        r9 = r23;
        goto L31
    L25:
        r8 = r22;
        goto L27
    L17:
        r6 = r20;
        goto L19
    L13:
        r4 = r18;
        goto L14
    L9:
        r3 = r17;
        goto L11
    L5:
        r1 = r16;
        goto L7
    }

    @JvmStatic
    public static final void k(@NotNull y r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.y(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.h0(r10, 1, kotlinx.serialization.internal.k.c, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r9.I(r10, 2, r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r9.C(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r9.C(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.B(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.y(r10, 6, r8.g);
    L66:
        if (r9.E(r10, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r9.y(r10, 7, r8.h);
    L75:
        if (r9.E(r10, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r9.y(r10, 8, r8.i);
    L84:
        if (r9.E(r10, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r9.B(r10, 9, r8.j);
    L93:
        if (r9.E(r10, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r9.y(r10, 10, r8.k);
    L102:
        if (r9.E(r10, 11) == false) goto L105;
    L103:
        boolean r15 = true;
    L108:
        if (r15 == false) goto L111;
        r9.B(r10, 11, r8.l);
    L111:
        if (r9.E(r10, 12) == false) goto L114;
    L112:
        r0 = true;
    L116:
        if (r0 == false) goto L119;
        r9.y(r10, 12, r8.m);
        return;
    L119:
        return;
    L114:
        if (r8.m == 0) goto L116;
    L105:
        if (r8.l == true) goto L103;
        r15 = false;
        goto L108
    L96:
        if (r8.k != 0) goto L94;
        r14 = false;
        goto L99
    L87:
        if (r8.j == true) goto L85;
        r13 = false;
        goto L90
    L78:
        if (r8.i != 0) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r8.h != 0) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r8.g != 0) goto L58;
        r7 = false;
        goto L63
    L51:
        if (r8.f == true) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, "") == false) goto L40;
        r5 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, "") == false) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r8.c != 0) goto L22;
        r3 = false;
        goto L27
    L15:
        if (Intrinsics.c(r8.b, new byte[0]) == false) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.m;
    }

    @NotNull
    public final byte[] c() {
        return this.b;
    }

    public final boolean d() {
        return this.l;
    }

    public final boolean e() {
        return this.j;
    }

    public final boolean f() {
        return this.f;
    }

    public final int g() {
        return this.h;
    }

    public final int h() {
        return this.i;
    }

    public final int i() {
        return this.k;
    }

    public final long j() {
        return this.c;
    }
}
