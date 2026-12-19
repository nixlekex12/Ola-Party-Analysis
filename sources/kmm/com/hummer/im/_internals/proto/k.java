package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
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
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class k {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final String g;
    private final int h;

    @NotNull
    private final byte[] i;

    @NotNull
    private final String j;
    private final long k;

    @NotNull
    private final String l;
    private final long m;

    @NotNull
    private final String n;

    @NotNull
    private final List<String> o;

    @NotNull
    private final Map<String, String> p;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<k> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.BroadCastMPChatRequest", r0, 16);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromIdType", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("fromId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("toIdType", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("toId", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("partitionId", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("retentionPeriod", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(15));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(16));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public k a(@NotNull kotlinx.serialization.encoding.e r46) {
            Intrinsics.checkNotNullParameter(r46, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r46.b(r1);
            if (r0.m() == false) goto L5;
            long r19 = r0.g(r1, 0);
            long r4 = r0.g(r1, 1);
            String r2 = r0.k(r1, 2);
            long r21 = r0.g(r1, 3);
            String r3 = r0.k(r1, 4);
            long r12 = r0.g(r1, 5);
            String r11 = r0.k(r1, 6);
            int r10 = r0.h(r1, 7);
            Object r14 = r0.z(r1, 8, kotlinx.serialization.internal.k.c, null);
            String r9 = r0.k(r1, 9);
            long r23 = r0.g(r1, 10);
            String r7 = r0.k(r1, 11);
            long r25 = r0.g(r1, 12);
            String r8 = r0.k(r1, 13);
            z1 r5 = z1.a;
            Object r6 = r0.z(r1, 14, new kotlinx.serialization.internal.f(r5), null);
            Object r13 = r0.z(r1, 15, new kotlinx.serialization.internal.t0(r5, r5), null);
            String r32 = r7;
            String r35 = r8;
            String r29 = r9;
            int r27 = r10;
            long r30 = r23;
            long r33 = r25;
            int r15 = 65535;
            String r26 = r11;
            long r24 = r12;
            String r28 = r3;
            Object r16 = r14;
            String r20 = r2;
            long r18 = r4;
            long r17 = r19;
        L31:
            r0.c(r1);
            return new k(r15, r17, r18, r20, r21, r28, r24, r26, r27, (byte[]) r16, r29, r30, r32, r33, r35, (List) r6, (Map) r13, null);
        L5:
            int r22 = 15;
            long r110 = 0;
            Object r31 = null;
            Object r34 = null;
            r16 = null;
            String r210 = null;
            String r211 = null;
            String r212 = null;
            String r213 = null;
            String r214 = null;
            String r215 = null;
            long r36 = 0;
            long r37 = 0;
            long r38 = 0;
            long r39 = 0;
            long r310 = 0;
            int r40 = 0;
            int r216 = 0;
            boolean r41 = true;
        L6:
            if (r41 == false) goto L30;
            int r111 = r0.S(r1);
            switch(r111) {
                case -1: goto L29;
                case 0: goto L26;
                case 1: goto L25;
                case 2: goto L24;
                case 3: goto L23;
                case 4: goto L22;
                case 5: goto L21;
                case 6: goto L20;
                case 7: goto L19;
                case 8: goto L18;
                case 9: goto L17;
                case 10: goto L16;
                case 11: goto L15;
                case 12: goto L14;
                case 13: goto L13;
                case 14: goto L12;
                case 15: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r111);
        L29:
            r22 = 15;
            r41 = false;
            goto L6
        L11:
            z1 r112 = z1.a;
            r31 = r0.z(r1, r22, new kotlinx.serialization.internal.t0(r112, r112), r31);
            r40 = r40 | 32768;
            goto L6
        L12:
            r34 = r0.z(r1, 14, new kotlinx.serialization.internal.f(z1.a), r34);
            r40 = r40 | 16384;
            goto L6
        L13:
            r215 = r0.k(r1, 13);
            r40 = r40 | Segment.SIZE;
            goto L6
        L14:
            r310 = r0.g(r1, 12);
            r40 = r40 | 4096;
        L27:
            r22 = 15;
            goto L6
        L15:
            r214 = r0.k(r1, 11);
            r40 = r40 | 2048;
            goto L27
        L16:
            r39 = r0.g(r1, 10);
            r40 = r40 | Segment.SHARE_MINIMUM;
            goto L27
        L17:
            r213 = r0.k(r1, 9);
            r40 = r40 | 512;
            goto L27
        L18:
            r16 = r0.z(r1, 8, kotlinx.serialization.internal.k.c, r16);
            r40 = r40 | 256;
            goto L27
        L19:
            r216 = r0.h(r1, 7);
            r40 = r40 | TJ.FLAG_FORCESSE3;
            goto L27
        L20:
            r212 = r0.k(r1, 6);
            r40 = r40 | 64;
            goto L27
        L21:
            r36 = r0.g(r1, 5);
            r40 = r40 | 32;
            goto L27
        L22:
            r211 = r0.k(r1, 4);
            r40 = r40 | 16;
            goto L27
        L23:
            r38 = r0.g(r1, 3);
            r40 = r40 | 8;
            goto L27
        L24:
            r210 = r0.k(r1, 2);
            r40 = r40 | 4;
            goto L27
        L25:
            r110 = r0.g(r1, 1);
            r40 = r40 | 2;
            goto L27
        L26:
            r37 = r0.g(r1, 0);
            r40 = r40 | 1;
            goto L27
        L30:
            r13 = r31;
            r6 = r34;
            r15 = r40;
            r18 = r110;
            r20 = r210;
            r27 = r216;
            r17 = r37;
            r29 = r213;
            r32 = r214;
            r24 = r36;
            r30 = r39;
            String r42 = r212;
            r28 = r211;
            r21 = r38;
            r33 = r310;
            r35 = r215;
            r26 = r42;
            goto L31
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull k r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            k.j(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, r2, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, r2, r1, r2, r1, r2, new kotlinx.serialization.internal.f(r2), new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (k) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    @Metadata
    public static final class b {

        @Nullable
        private k a;
        private long b;
        private long c;

        @NotNull
        private String d;
        private long e;

        @NotNull
        private String f;
        private long g;

        @NotNull
        private String h;
        private int i;

        @NotNull
        private byte[] j;

        @NotNull
        private String k;
        private long l;

        @NotNull
        private String m;
        private long n;

        @NotNull
        private String o;

        @NotNull
        private List<String> p;

        @NotNull
        private Map<String, String> q;

        public b() {
            this.d = "";
            this.f = "";
            this.h = "";
            this.j = new byte[0];
            this.k = "";
            this.m = "";
            this.o = "";
            this.p = kotlin.collections.r.m();
            this.q = kotlin.collections.j0.h();
        }

        @NotNull
        public final k a() {
            k r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new k(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (k) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(k.class)), r4);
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
        public final kotlinx.serialization.c<k> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public k() {
        this(0, 0, null, 0, null, 0, null, 0, null, null, 0, null, 0, null, null, null, 65535, null);
    }

    @Deprecated
    public /* synthetic */ k(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) String r15, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) String r21, @ProtoNumber(number = 8) int r22, @ProtoNumber(number = 9) byte[] r23, @ProtoNumber(number = 10) String r24, @ProtoNumber(number = 11) long r25, @ProtoNumber(number = 12) String r27, @ProtoNumber(number = 13) long r28, @ProtoNumber(number = 14) String r30, @ProtoNumber(number = 15) List r31, @ProtoNumber(number = 16) Map r32, u1 r33) {
        if ((r10 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r10, 0, a.a.getDescriptor());
    L6:
        if ((r10 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r10 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r10 & 4) != 0) goto L16;
        this.c = "";
    L18:
        if ((r10 & 8) != 0) goto L20;
        this.d = 0;
    L22:
        if ((r10 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r10 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r10 & 64) != 0) goto L32;
        this.g = "";
    L34:
        if ((r10 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
    L38:
        if ((r10 & 256) != 0) goto L40;
        this.i = new byte[0];
    L42:
        if ((r10 & 512) != 0) goto L44;
        this.j = "";
    L46:
        if ((r10 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = 0;
    L50:
        if ((r10 & 2048) != 0) goto L52;
        this.l = "";
    L54:
        if ((r10 & 4096) != 0) goto L56;
        this.m = 0;
    L58:
        if ((r10 & Segment.SIZE) != 0) goto L60;
        this.n = "";
    L62:
        if ((r10 & 16384) != 0) goto L64;
        List r2 = kotlin.collections.r.m();
    L65:
        this.o = r2;
        if ((r10 & 32768) != 0) goto L68;
        Map r1 = kotlin.collections.j0.h();
    L69:
        this.p = r1;
        return;
    L68:
        r1 = r32;
        goto L69
    L64:
        r2 = r31;
        goto L65
    L60:
        this.n = r30;
        goto L62
    L56:
        this.m = r28;
        goto L58
    L52:
        this.l = r27;
        goto L54
    L48:
        this.k = r25;
        goto L50
    L44:
        this.j = r24;
        goto L46
    L40:
        this.i = r23;
        goto L42
    L36:
        this.h = r22;
        goto L38
    L32:
        this.g = r21;
        goto L34
    L28:
        this.f = r19;
        goto L30
    L24:
        this.e = r18;
        goto L26
    L20:
        this.d = r16;
        goto L22
    L16:
        this.c = r15;
        goto L18
    L12:
        this.b = r13;
        goto L14
    L8:
        this.a = r11;
        goto L10
    }

    public k(long r13, long r15, @NotNull String r17, long r18, @NotNull String r20, long r21, @NotNull String r23, int r24, @NotNull byte[] r25, @NotNull String r26, long r27, @NotNull String r29, long r30, @NotNull String r32, @NotNull List<String> r33, @NotNull Map<String, String> r34) {
        Intrinsics.checkNotNullParameter(r17, "fromIdType");
        Intrinsics.checkNotNullParameter(r20, "toIdType");
        Intrinsics.checkNotNullParameter(r23, "partitionId");
        Intrinsics.checkNotNullParameter(r25, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r26, "uuid");
        Intrinsics.checkNotNullParameter(r29, "storeHistory");
        Intrinsics.checkNotNullParameter(r32, "extension");
        Intrinsics.checkNotNullParameter(r33, "targetUserTags");
        Intrinsics.checkNotNullParameter(r34, "extensions");
        this.a = r13;
        this.b = r15;
        this.c = r17;
        this.d = r18;
        this.e = r20;
        this.f = r21;
        this.g = r23;
        this.h = r24;
        this.i = r25;
        this.j = r26;
        this.k = r27;
        this.l = r29;
        this.m = r30;
        this.n = r32;
        this.o = r33;
        this.p = r34;
    }

    public /* synthetic */ k(long r23, long r25, String r27, long r28, String r30, long r31, String r33, int r34, byte[] r35, String r36, long r37, String r39, long r40, String r42, List r43, Map r44, int r45, DefaultConstructorMarker r46) {
        if ((r45 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r45 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r45 & 4) == 0) goto L13;
        String r1 = "";
    L15:
        if ((r45 & 8) == 0) goto L17;
        long r9 = 0;
    L19:
        if ((r45 & 16) == 0) goto L21;
        String r11 = "";
    L23:
        if ((r45 & 32) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r45 & 64) == 0) goto L29;
        String r14 = "";
    L31:
        if ((r45 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r3 = 0;
    L35:
        if ((r45 & 256) == 0) goto L37;
        byte[] r2 = new byte[0];
    L39:
        if ((r45 & 512) == 0) goto L41;
        String r15 = "";
    L43:
        if ((r45 & Segment.SHARE_MINIMUM) == 0) goto L45;
        long r18 = 0;
    L47:
        if ((r45 & 2048) == 0) goto L49;
        String r8 = "";
    L50:
        String r47 = r8;
        if ((r45 & 4096) == 0) goto L53;
        long r16 = 0;
    L55:
        if ((r45 & Segment.SIZE) == 0) goto L57;
        String r10 = "";
    L58:
        String r20 = r10;
        if ((r45 & 16384) == 0) goto L61;
        List r13 = kotlin.collections.r.m();
    L63:
        if ((r45 & 32768) == 0) goto L65;
        Map r0 = kotlin.collections.j0.h();
    L66:
        this(r4, r6, r1, r9, r11, r12, r14, r3, r2, r15, r18, r47, r16, r20, r13, r0);
        return;
    L65:
        r0 = r44;
        goto L66
    L61:
        r13 = r43;
        goto L63
    L57:
        r10 = r42;
        goto L58
    L53:
        r16 = r40;
        goto L55
    L49:
        r8 = r39;
        goto L50
    L45:
        r18 = r37;
        goto L47
    L41:
        r15 = r36;
        goto L43
    L37:
        r2 = r35;
        goto L39
    L33:
        r3 = r34;
        goto L35
    L29:
        r14 = r33;
        goto L31
    L25:
        r12 = r31;
        goto L27
    L21:
        r11 = r30;
        goto L23
    L17:
        r9 = r28;
        goto L19
    L13:
        r1 = r27;
        goto L15
    L9:
        r6 = r25;
        goto L11
    L5:
        r4 = r23;
        goto L7
    }

    @JvmStatic
    public static final void j(@NotNull k r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.C(r11, 2, r9.c);
    L30:
        if (r10.E(r11, 3) == false) goto L33;
    L31:
        boolean r6 = true;
    L36:
        if (r6 == false) goto L39;
        r10.I(r11, 3, r9.d);
    L39:
        if (r10.E(r11, 4) == false) goto L42;
    L40:
        boolean r7 = true;
    L45:
        if (r7 == false) goto L48;
        r10.C(r11, 4, r9.e);
    L48:
        if (r10.E(r11, 5) == false) goto L51;
    L49:
        boolean r8 = true;
    L54:
        if (r8 == false) goto L57;
        r10.I(r11, 5, r9.f);
    L57:
        if (r10.E(r11, 6) == false) goto L60;
    L58:
        boolean r12 = true;
    L63:
        if (r12 == false) goto L66;
        r10.C(r11, 6, r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r13 = true;
    L72:
        if (r13 == false) goto L75;
        r10.y(r11, 7, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r14 = true;
    L81:
        if (r14 == false) goto L84;
        r10.h0(r11, 8, kotlinx.serialization.internal.k.c, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        boolean r15 = true;
    L90:
        if (r15 == false) goto L93;
        r10.C(r11, 9, r9.j);
    L93:
        if (r10.E(r11, 10) == false) goto L96;
    L94:
        boolean r16 = true;
    L99:
        if (r16 == false) goto L102;
        r10.I(r11, 10, r9.k);
    L102:
        if (r10.E(r11, 11) == false) goto L105;
    L103:
        boolean r17 = true;
    L108:
        if (r17 == false) goto L111;
        r10.C(r11, 11, r9.l);
    L111:
        if (r10.E(r11, 12) == false) goto L114;
    L112:
        boolean r3 = true;
    L117:
        if (r3 == false) goto L120;
        r10.I(r11, 12, r9.m);
    L120:
        if (r10.E(r11, 13) == false) goto L123;
    L121:
        boolean r4 = true;
    L126:
        if (r4 == false) goto L129;
        r10.C(r11, 13, r9.n);
    L129:
        if (r10.E(r11, 14) == false) goto L132;
    L130:
        boolean r18 = true;
    L135:
        if (r18 == false) goto L138;
        r10.h0(r11, 14, new kotlinx.serialization.internal.f(z1.a), r9.o);
    L138:
        if (r10.E(r11, 15) == false) goto L141;
    L139:
        r0 = true;
    L143:
        if (r0 == false) goto L146;
        z1 r19 = z1.a;
        r10.h0(r11, 15, new kotlinx.serialization.internal.t0(r19, r19), r9.p);
        return;
    L146:
        return;
    L141:
        if (Intrinsics.c(r9.p, kotlin.collections.j0.h()) == true) goto L143;
    L132:
        if (Intrinsics.c(r9.o, kotlin.collections.r.m()) == false) goto L130;
        r18 = false;
        goto L135
    L123:
        if (Intrinsics.c(r9.n, "") == false) goto L121;
        r4 = false;
        goto L126
    L114:
        if (r9.m != 0) goto L112;
        r3 = false;
        goto L117
    L105:
        if (Intrinsics.c(r9.l, "") == false) goto L103;
        r17 = false;
        goto L108
    L96:
        if (r9.k != 0) goto L94;
        r16 = false;
        goto L99
    L87:
        if (Intrinsics.c(r9.j, "") == false) goto L85;
        r15 = false;
        goto L90
    L78:
        if (Intrinsics.c(r9.i, new byte[0]) == false) goto L76;
        r14 = false;
        goto L81
    L69:
        if (r9.h != 0) goto L67;
        r13 = false;
        goto L72
    L60:
        if (Intrinsics.c(r9.g, "") == false) goto L58;
        r12 = false;
        goto L63
    L51:
        if (r9.f != 0) goto L49;
        r8 = false;
        goto L54
    L42:
        if (Intrinsics.c(r9.e, "") == false) goto L40;
        r7 = false;
        goto L45
    L33:
        if (r9.d != 0) goto L31;
        r6 = false;
        goto L36
    L24:
        if (Intrinsics.c(r9.c, "") == false) goto L22;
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
        return this.i;
    }

    @NotNull
    public final String b() {
        return this.n;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.p;
    }

    public final long d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public final int f() {
        return this.h;
    }

    public final long g() {
        return this.f;
    }

    @NotNull
    public final String h() {
        return this.e;
    }

    @NotNull
    public final String i() {
        return this.j;
    }
}
