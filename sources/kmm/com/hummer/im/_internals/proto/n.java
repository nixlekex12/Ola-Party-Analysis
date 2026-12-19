package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.api.ConnectionResult;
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
public final class n {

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
    private final List<Long> g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;
    private final int j;

    @NotNull
    private final byte[] k;

    @Nullable
    private final ImProto.d l;

    @NotNull
    private final String m;
    private final long n;

    @NotNull
    private final List<Long> o;

    @NotNull
    private final String p;
    private final long q;

    @NotNull
    private final String r;

    @Nullable
    private final ImProto.e s;

    @NotNull
    private final Map<String, String> t;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<n> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.FanoutMPChatRequest", r0, 20);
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
            r1.l("toUids", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("partitionId", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("retentionPeriod", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("disableOsPushUids", true);
            r1.r(new ProtoNumber.Impl(15));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(16));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(17));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(18));
            r1.l("osPushOptions", false);
            r1.r(new ProtoNumber.Impl(19));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(20));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public n a(@NotNull kotlinx.serialization.encoding.e r52) {
            Intrinsics.checkNotNullParameter(r52, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r52.b(r1);
            int r5 = 8;
            if (r0.m() == false) goto L5;
            long r23 = r0.g(r1, 0);
            long r7 = r0.g(r1, 1);
            String r2 = r0.k(r1, 2);
            long r25 = r0.g(r1, 3);
            String r3 = r0.k(r1, 4);
            long r27 = r0.g(r1, 5);
            kotlinx.serialization.internal.z0 r6 = kotlinx.serialization.internal.z0.a;
            Object r4 = r0.z(r1, 6, new kotlinx.serialization.internal.f(r6), null);
            String r13 = r0.k(r1, 7);
            String r8 = r0.k(r1, 8);
            int r12 = r0.h(r1, 9);
            Object r11 = r0.z(r1, 10, kotlinx.serialization.internal.k.c, null);
            Object r10 = r0.l(r1, 11, ImProto.d.a.a, null);
            String r14 = r0.k(r1, 12);
            long r21 = r0.g(r1, 13);
            Object r9 = r0.z(r1, 14, new kotlinx.serialization.internal.f(r6), null);
            String r15 = r0.k(r1, 15);
            long r18 = r0.g(r1, 16);
            String r16 = r0.k(r1, 17);
            Object r17 = r0.l(r1, 18, ImProto.e.a.a, null);
            z1 r19 = z1.a;
            Object r20 = r0.z(r1, 19, new kotlinx.serialization.internal.t0(r19, r19), null);
            String r40 = r16;
            String r33 = r14;
            String r37 = r15;
            long r38 = r18;
            long r34 = r21;
            int r110 = 1048575;
            String r22 = r2;
            long r111 = r23;
            long r24 = r25;
            long r26 = r27;
            String r28 = r13;
            String r29 = r3;
            long r112 = r7;
            String r210 = r8;
            int r30 = r12;
        L38:
            r0.c(r1);
            return new n(r110, r111, r112, r22, r24, r29, r26, (List) r4, r28, r210, r30, (byte[]) r11, (ImProto.d) r10, r33, r34, (List) r9, r37, r38, r40, (ImProto.e) r17, (Map) r20, null);
        L5:
            int r31 = 19;
            long r211 = 0;
            Object r32 = null;
            Object r35 = null;
            Object r36 = null;
            Object r39 = null;
            Object r41 = null;
            Object r113 = null;
            String r212 = null;
            String r213 = null;
            r28 = null;
            r210 = null;
            String r310 = null;
            String r311 = null;
            String r312 = null;
            r38 = 0;
            long r42 = 0;
            long r43 = 0;
            long r44 = 0;
            long r46 = 0;
            int r45 = 0;
            int r313 = 0;
            boolean r48 = true;
        L6:
            if (r48 == false) goto L37;
            int r114 = r0.S(r1);
            switch(r114) {
                case -1: goto L36;
                case 0: goto L33;
                case 1: goto L32;
                case 2: goto L31;
                case 3: goto L30;
                case 4: goto L29;
                case 5: goto L28;
                case 6: goto L27;
                case 7: goto L25;
                case 8: goto L24;
                case 9: goto L23;
                case 10: goto L22;
                case 11: goto L21;
                case 12: goto L20;
                case 13: goto L19;
                case 14: goto L18;
                case 15: goto L16;
                case 16: goto L15;
                case 17: goto L14;
                case 18: goto L12;
                case 19: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r114);
        L36:
            r31 = 19;
            r48 = false;
            goto L6
        L11:
            z1 r115 = z1.a;
            r113 = r0.z(r1, r31, new kotlinx.serialization.internal.t0(r115, r115), r113);
            int r116 = 524288;
        L13:
            r45 = r45 | r116;
            goto L6
        L12:
            r35 = r0.l(r1, 18, ImProto.e.a.a, r35);
            r116 = 262144;
            goto L13
        L14:
            r312 = r0.k(r1, 17);
            r45 = r45 | 131072;
            goto L6
        L15:
            r38 = r0.g(r1, 16);
            int r117 = 65536;
        L17:
            r45 = r45 | r117;
        L26:
            r31 = 19;
            goto L6
        L16:
            r311 = r0.k(r1, 15);
            r117 = 32768;
            goto L17
        L18:
            r32 = r0.z(r1, 14, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r32);
            r45 = r45 | 16384;
            goto L26
        L19:
            r42 = r0.g(r1, 13);
            r45 = r45 | Segment.SIZE;
            goto L26
        L20:
            r310 = r0.k(r1, 12);
            r45 = r45 | 4096;
            goto L26
        L21:
            r36 = r0.l(r1, 11, ImProto.d.a.a, r36);
            r45 = r45 | 2048;
            goto L26
        L22:
            r39 = r0.z(r1, 10, kotlinx.serialization.internal.k.c, r39);
            r45 = r45 | Segment.SHARE_MINIMUM;
            goto L26
        L23:
            r313 = r0.h(r1, 9);
            r45 = r45 | 512;
            goto L26
        L24:
            r210 = r0.k(r1, r5);
            r45 = r45 | 256;
            goto L26
        L25:
            r28 = r0.k(r1, 7);
            r45 = r45 | TJ.FLAG_FORCESSE3;
            goto L26
        L27:
            r41 = r0.z(r1, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r41);
            r45 = r45 | 64;
        L34:
            r31 = 19;
            r5 = 8;
            goto L6
        L28:
            r46 = r0.g(r1, 5);
            r45 = r45 | 32;
            goto L34
        L29:
            r213 = r0.k(r1, 4);
            r45 = r45 | 16;
            goto L34
        L30:
            r44 = r0.g(r1, 3);
            r45 = r45 | 8;
            goto L34
        L31:
            r212 = r0.k(r1, 2);
            r45 = r45 | 4;
            goto L34
        L32:
            r211 = r0.g(r1, 1);
            r45 = r45 | 2;
            goto L34
        L33:
            r43 = r0.g(r1, 0);
            r45 = r45 | 1;
            goto L34
        L37:
            r17 = r35;
            r10 = r36;
            r11 = r39;
            r110 = r45;
            r4 = r41;
            r112 = r211;
            r22 = r212;
            r29 = r213;
            r30 = r313;
            r111 = r43;
            r24 = r44;
            r26 = r46;
            r9 = r32;
            r20 = r113;
            r37 = r311;
            r33 = r310;
            long r49 = r42;
            r40 = r312;
            r34 = r49;
            goto L38
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull n r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            n.k(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, new kotlinx.serialization.internal.f(r1), r2, r2, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, kotlinx.serialization.builtins.a.t(ImProto.d.a.a), r2, r1, new kotlinx.serialization.internal.f(r1), r2, r1, r2, kotlinx.serialization.builtins.a.t(ImProto.e.a.a), new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (n) r2);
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

        @NotNull
        private String c;
        private long d;

        @NotNull
        private String e;
        private long f;

        @NotNull
        private List<Long> g;

        @NotNull
        private String h;

        @NotNull
        private String i;
        private int j;

        @NotNull
        private byte[] k;

        @Nullable
        private ImProto.d l;

        @NotNull
        private String m;
        private long n;

        @NotNull
        private List<Long> o;

        @NotNull
        private String p;
        private long q;

        @NotNull
        private String r;

        @Nullable
        private ImProto.e s;

        @NotNull
        private Map<String, String> t;

        @Nullable
        private n u;

        public b() {
            this.c = "";
            this.e = "";
            this.g = kotlin.collections.r.m();
            this.h = "";
            this.i = "";
            this.k = new byte[0];
            this.m = "";
            this.o = kotlin.collections.r.m();
            this.p = "";
            this.r = "";
            this.t = kotlin.collections.j0.h();
        }

        @NotNull
        public final n a() {
            n r1 = this.u;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new n(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.u = (n) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(n.class)), r4);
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
        public final kotlinx.serialization.c<n> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ n(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) String r14, @ProtoNumber(number = 4) long r15, @ProtoNumber(number = 5) String r17, @ProtoNumber(number = 6) long r18, @ProtoNumber(number = 7) List r20, @ProtoNumber(number = 8) String r21, @ProtoNumber(number = 9) String r22, @ProtoNumber(number = 10) int r23, @ProtoNumber(number = 11) byte[] r24, @ProtoNumber(number = 12) ImProto.d r25, @ProtoNumber(number = 13) String r26, @ProtoNumber(number = 14) long r27, @ProtoNumber(number = 15) List r29, @ProtoNumber(number = 16) String r30, @ProtoNumber(number = 17) long r31, @ProtoNumber(number = 18) String r33, @ProtoNumber(number = ConnectionResult.SERVICE_MISSING_PERMISSION) ImProto.e r34, @ProtoNumber(number = 20) Map r35, u1 r36) {
        if (264192 == (r9 & 264192)) goto L6;
        kotlinx.serialization.internal.k1.a(r9, 264192, a.a.getDescriptor());
    L6:
        if ((r9 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r9 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r9 & 4) != 0) goto L16;
        this.c = "";
    L18:
        if ((r9 & 8) != 0) goto L20;
        this.d = 0;
    L22:
        if ((r9 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r9 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r9 & 64) != 0) goto L32;
        List r2 = kotlin.collections.r.m();
    L33:
        this.g = r2;
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = "";
    L38:
        if ((r9 & 256) != 0) goto L40;
        this.i = "";
    L42:
        if ((r9 & 512) != 0) goto L44;
        this.j = 0;
    L46:
        if ((r9 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = new byte[0];
    L49:
        this.l = r25;
        if ((r9 & 4096) != 0) goto L52;
        this.m = "";
    L54:
        if ((r9 & Segment.SIZE) != 0) goto L56;
        this.n = 0;
    L58:
        if ((r9 & 16384) != 0) goto L60;
        List r3 = kotlin.collections.r.m();
    L61:
        this.o = r3;
        if ((32768 & r9) != 0) goto L64;
        this.p = "";
    L66:
        if ((65536 & r9) != 0) goto L68;
        this.q = 0;
    L70:
        if ((131072 & r9) != 0) goto L72;
        this.r = "";
    L73:
        this.s = r34;
        if ((r9 & 524288) != 0) goto L76;
        Map r1 = kotlin.collections.j0.h();
    L77:
        this.t = r1;
        return;
    L76:
        r1 = r35;
        goto L77
    L72:
        this.r = r33;
        goto L73
    L68:
        this.q = r31;
        goto L70
    L64:
        this.p = r30;
        goto L66
    L60:
        r3 = r29;
        goto L61
    L56:
        this.n = r27;
        goto L58
    L52:
        this.m = r26;
        goto L54
    L48:
        this.k = r24;
        goto L49
    L44:
        this.j = r23;
        goto L46
    L40:
        this.i = r22;
        goto L42
    L36:
        this.h = r21;
        goto L38
    L32:
        r2 = r20;
        goto L33
    L28:
        this.f = r18;
        goto L30
    L24:
        this.e = r17;
        goto L26
    L20:
        this.d = r15;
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

    public n(long r15, long r17, @NotNull String r19, long r20, @NotNull String r22, long r23, @NotNull List<Long> r25, @NotNull String r26, @NotNull String r27, int r28, @NotNull byte[] r29, @Nullable ImProto.d r30, @NotNull String r31, long r32, @NotNull List<Long> r34, @NotNull String r35, long r36, @NotNull String r38, @Nullable ImProto.e r39, @NotNull Map<String, String> r40) {
        Intrinsics.checkNotNullParameter(r19, "fromIdType");
        Intrinsics.checkNotNullParameter(r22, "toIdType");
        Intrinsics.checkNotNullParameter(r25, "toUids");
        Intrinsics.checkNotNullParameter(r26, "partitionId");
        Intrinsics.checkNotNullParameter(r27, "topic");
        Intrinsics.checkNotNullParameter(r29, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r31, "uuid");
        Intrinsics.checkNotNullParameter(r34, "disableOsPushUids");
        Intrinsics.checkNotNullParameter(r35, "storeHistory");
        Intrinsics.checkNotNullParameter(r38, "extension");
        Intrinsics.checkNotNullParameter(r40, "extensions");
        this.a = r15;
        this.b = r17;
        this.c = r19;
        this.d = r20;
        this.e = r22;
        this.f = r23;
        this.g = r25;
        this.h = r26;
        this.i = r27;
        this.j = r28;
        this.k = r29;
        this.l = r30;
        this.m = r31;
        this.n = r32;
        this.o = r34;
        this.p = r35;
        this.q = r36;
        this.r = r38;
        this.s = r39;
        this.t = r40;
    }

    @JvmStatic
    public static final void k(@NotNull n r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.h0(r11, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r13 = true;
    L72:
        if (r13 == false) goto L75;
        r10.C(r11, 7, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r14 = true;
    L81:
        if (r14 == false) goto L84;
        r10.C(r11, 8, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        boolean r15 = true;
    L90:
        if (r15 == false) goto L93;
        r10.y(r11, 9, r9.j);
    L93:
        if (r10.E(r11, 10) == false) goto L96;
    L94:
        boolean r16 = true;
    L99:
        if (r16 == false) goto L101;
        r10.h0(r11, 10, kotlinx.serialization.internal.k.c, r9.k);
    L101:
        r10.N(r11, 11, ImProto.d.a.a, r9.l);
        if (r10.E(r11, 12) == false) goto L105;
    L103:
        boolean r17 = true;
    L108:
        if (r17 == false) goto L111;
        r10.C(r11, 12, r9.m);
    L111:
        if (r10.E(r11, 13) == false) goto L114;
    L112:
        boolean r18 = true;
    L117:
        if (r18 == false) goto L120;
        r10.I(r11, 13, r9.n);
    L120:
        if (r10.E(r11, 14) == false) goto L123;
    L121:
        boolean r19 = true;
    L126:
        if (r19 == false) goto L129;
        r10.h0(r11, 14, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.o);
    L129:
        if (r10.E(r11, 15) == false) goto L132;
    L130:
        boolean r20 = true;
    L135:
        if (r20 == false) goto L138;
        r10.C(r11, 15, r9.p);
    L138:
        if (r10.E(r11, 16) == false) goto L141;
    L139:
        boolean r3 = true;
    L144:
        if (r3 == false) goto L147;
        r10.I(r11, 16, r9.q);
    L147:
        if (r10.E(r11, 17) == false) goto L150;
    L148:
        boolean r4 = true;
    L153:
        if (r4 == false) goto L155;
        r10.C(r11, 17, r9.r);
    L155:
        r10.N(r11, 18, ImProto.e.a.a, r9.s);
        if (r10.E(r11, 19) == false) goto L159;
    L157:
        r0 = true;
    L161:
        if (r0 == false) goto L164;
        z1 r21 = z1.a;
        r10.h0(r11, 19, new kotlinx.serialization.internal.t0(r21, r21), r9.t);
        return;
    L164:
        return;
    L159:
        if (Intrinsics.c(r9.t, kotlin.collections.j0.h()) == true) goto L161;
    L150:
        if (Intrinsics.c(r9.r, "") == false) goto L148;
        r4 = false;
        goto L153
    L141:
        if (r9.q != 0) goto L139;
        r3 = false;
        goto L144
    L132:
        if (Intrinsics.c(r9.p, "") == false) goto L130;
        r20 = false;
        goto L135
    L123:
        if (Intrinsics.c(r9.o, kotlin.collections.r.m()) == false) goto L121;
        r19 = false;
        goto L126
    L114:
        if (r9.n != 0) goto L112;
        r18 = false;
        goto L117
    L105:
        if (Intrinsics.c(r9.m, "") == false) goto L103;
        r17 = false;
        goto L108
    L96:
        if (Intrinsics.c(r9.k, new byte[0]) == false) goto L94;
        r16 = false;
        goto L99
    L87:
        if (r9.j != 0) goto L85;
        r15 = false;
        goto L90
    L78:
        if (Intrinsics.c(r9.i, "") == false) goto L76;
        r14 = false;
        goto L81
    L69:
        if (Intrinsics.c(r9.h, "") == false) goto L67;
        r13 = false;
        goto L72
    L60:
        if (Intrinsics.c(r9.g, kotlin.collections.r.m()) == false) goto L58;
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
        return this.k;
    }

    @NotNull
    public final String b() {
        return this.r;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.t;
    }

    public final long d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public final int f() {
        return this.j;
    }

    @Nullable
    public final ImProto.d g() {
        return this.l;
    }

    public final long h() {
        return this.f;
    }

    @NotNull
    public final String i() {
        return this.e;
    }

    @NotNull
    public final String j() {
        return this.m;
    }
}
