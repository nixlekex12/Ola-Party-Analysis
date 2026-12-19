package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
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
public final class r {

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
    private final long g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;
    private final int j;

    @NotNull
    private final byte[] k;

    @NotNull
    private final List<Long> l;

    @Nullable
    private final ImProto.d m;

    @NotNull
    private final String n;
    private final long o;

    @NotNull
    private final String p;
    private final long q;

    @NotNull
    private final String r;

    @NotNull
    private final List<String> s;

    @Nullable
    private final ImProto.e t;

    @NotNull
    private final Map<String, String> u;

    @NotNull
    private final String v;

    @NotNull
    private final List<String> w;

    @Nullable
    private final ReplyProto.c x;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<r> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.MultiCastMPChatRequest", r0, 24);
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
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("partitionId", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("osPushUids", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("retentionPeriod", true);
            r1.r(new ProtoNumber.Impl(15));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(16));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(17));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(18));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(19));
            r1.l("osPushOptions", false);
            r1.r(new ProtoNumber.Impl(21));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(22));
            r1.l("toIdRegion", true);
            r1.r(new ProtoNumber.Impl(23));
            r1.l("statTags", true);
            r1.r(new ProtoNumber.Impl(24));
            r1.l("replyInfo", false);
            r1.r(new ProtoNumber.Impl(25));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public r a(@NotNull kotlinx.serialization.encoding.e r54) {
            Intrinsics.checkNotNullParameter(r54, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r54.b(r1);
            int r10 = 11;
            if (r0.m() == false) goto L5;
            long r23 = r0.g(r1, 0);
            long r7 = r0.g(r1, 1);
            String r2 = r0.k(r1, 2);
            long r25 = r0.g(r1, 3);
            String r3 = r0.k(r1, 4);
            long r27 = r0.g(r1, 5);
            long r14 = r0.g(r1, 6);
            String r4 = r0.k(r1, 7);
            String r5 = r0.k(r1, 8);
            int r6 = r0.h(r1, 9);
            Object r11 = r0.z(r1, 10, kotlinx.serialization.internal.k.c, null);
            Object r12 = r0.z(r1, 11, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), null);
            Object r13 = r0.l(r1, 12, ImProto.d.a.a, null);
            String r15 = r0.k(r1, 13);
            long r20 = r0.g(r1, 14);
            String r9 = r0.k(r1, 15);
            long r30 = r0.g(r1, 16);
            String r8 = r0.k(r1, 17);
            String r18 = r3;
            z1 r16 = z1.a;
            Object r17 = r0.z(r1, 18, new kotlinx.serialization.internal.f(r16), null);
            Object r19 = r0.l(r1, 19, ImProto.e.a.a, null);
            Object r21 = r0.z(r1, 20, new kotlinx.serialization.internal.t0(r16, r16), null);
            String r22 = r0.k(r1, 21);
            Object r24 = r0.z(r1, 22, new kotlinx.serialization.internal.f(r16), null);
            String r36 = r22;
            Object r26 = r12;
            long r40 = r14;
            Object r110 = r21;
            long r46 = r25;
            long r48 = r27;
            Object r111 = r24;
            int r28 = 16777215;
            String r29 = r9;
            Object r112 = r13;
            String r210 = r15;
            String r113 = r2;
            long r211 = r20;
            String r212 = r4;
            long r31 = r23;
            Object r114 = r0.l(r1, 23, ReplyProto.c.a.a, null);
            String r213 = r5;
            int r214 = r6;
            Object r32 = r11;
            long r115 = r7;
            Object r33 = r17;
            String r34 = r8;
        L43:
            r0.c(r1);
            return new r(r28, r31, r115, r113, r46, r18, r48, r40, r212, r213, r214, (byte[]) r32, (List) r26, (ImProto.d) r112, r210, r211, r29, r30, r34, (List) r33, (ImProto.e) r19, (Map) r110, r36, (List) r111, (ReplyProto.c) r114, null);
        L5:
            long r215 = 0;
            Object r35 = null;
            Object r37 = null;
            r19 = null;
            Object r38 = null;
            Object r39 = null;
            r114 = null;
            r111 = null;
            r110 = null;
            String r216 = null;
            String r217 = null;
            String r218 = null;
            String r219 = null;
            String r310 = null;
            String r311 = null;
            String r312 = null;
            String r313 = null;
            r40 = 0;
            long r42 = 0;
            long r44 = 0;
            r46 = 0;
            r48 = 0;
            long r50 = 0;
            int r41 = 0;
            int r43 = 0;
            boolean r52 = true;
        L6:
            if (r52 == false) goto L42;
            int r45 = r0.S(r1);
            switch(r45) {
                case -1: goto L41;
                case 0: goto L38;
                case 1: goto L37;
                case 2: goto L36;
                case 3: goto L35;
                case 4: goto L34;
                case 5: goto L33;
                case 6: goto L32;
                case 7: goto L31;
                case 8: goto L30;
                case 9: goto L28;
                case 10: goto L27;
                case 11: goto L25;
                case 12: goto L24;
                case 13: goto L23;
                case 14: goto L22;
                case 15: goto L20;
                case 16: goto L19;
                case 17: goto L18;
                case 18: goto L16;
                case 19: goto L15;
                case 20: goto L14;
                case 21: goto L13;
                case 22: goto L12;
                case 23: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r45);
        L41:
            r52 = false;
            goto L6
        L11:
            r114 = r0.l(r1, 23, ReplyProto.c.a.a, r114);
            r41 = r41 | 8388608;
            goto L6
        L12:
            r111 = r0.z(r1, 22, new kotlinx.serialization.internal.f(z1.a), r111);
            int r47 = 4194304;
        L17:
            r41 = r41 | r47;
            goto L6
        L13:
            r313 = r0.k(r1, 21);
            r47 = 2097152;
            goto L17
        L14:
            z1 r116 = z1.a;
            r110 = r0.z(r1, 20, new kotlinx.serialization.internal.t0(r116, r116), r110);
            r47 = 1048576;
            goto L17
        L15:
            r19 = r0.l(r1, 19, ImProto.e.a.a, r19);
            r47 = 524288;
            goto L17
        L16:
            r37 = r0.z(r1, 18, new kotlinx.serialization.internal.f(z1.a), r37);
            r47 = 262144;
            goto L17
        L18:
            r312 = r0.k(r1, 17);
            int r117 = 131072;
        L21:
            r41 = r41 | r117;
            goto L6
        L19:
            r50 = r0.g(r1, 16);
            r117 = 65536;
            goto L21
        L20:
            r311 = r0.k(r1, 15);
            r117 = 32768;
            goto L21
        L22:
            r42 = r0.g(r1, 14);
            r41 = r41 | 16384;
            goto L6
        L23:
            r310 = r0.k(r1, 13);
            r41 = r41 | Segment.SIZE;
            goto L6
        L24:
            r38 = r0.l(r1, 12, ImProto.d.a.a, r38);
            r41 = r41 | 4096;
            goto L6
        L25:
            r39 = r0.z(r1, r10, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r39);
            r41 = r41 | 2048;
            goto L6
        L27:
            r35 = r0.z(r1, 10, kotlinx.serialization.internal.k.c, r35);
            r41 = r41 | Segment.SHARE_MINIMUM;
            goto L6
        L28:
            r43 = r0.h(r1, 9);
            r41 = r41 | 512;
            goto L6
        L30:
            r219 = r0.k(r1, 8);
            r41 = r41 | 256;
        L39:
            r10 = 11;
            goto L6
        L31:
            r218 = r0.k(r1, 7);
            r41 = r41 | TJ.FLAG_FORCESSE3;
            goto L39
        L32:
            r40 = r0.g(r1, 6);
            r41 = r41 | 64;
            goto L39
        L33:
            r48 = r0.g(r1, 5);
            r41 = r41 | 32;
            goto L39
        L34:
            r217 = r0.k(r1, 4);
            r41 = r41 | 16;
            goto L39
        L35:
            r46 = r0.g(r1, 3);
            r41 = r41 | 8;
            goto L39
        L36:
            r216 = r0.k(r1, 2);
            r41 = r41 | 4;
            goto L39
        L37:
            r215 = r0.g(r1, 1);
            r41 = r41 | 2;
            goto L39
        L38:
            r44 = r0.g(r1, 0);
            r41 = r41 | 1;
            goto L39
        L42:
            r32 = r35;
            r33 = r37;
            r112 = r38;
            r26 = r39;
            r28 = r41;
            r214 = r43;
            r115 = r215;
            r113 = r216;
            r18 = r217;
            r212 = r218;
            r213 = r219;
            r210 = r310;
            r29 = r311;
            r34 = r312;
            r36 = r313;
            r211 = r42;
            r31 = r44;
            r30 = r50;
            goto L43
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull r r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            r.l(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, r1, r2, r2, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, new kotlinx.serialization.internal.f(r1), kotlinx.serialization.builtins.a.t(ImProto.d.a.a), r2, r1, r2, r1, r2, new kotlinx.serialization.internal.f(r2), kotlinx.serialization.builtins.a.t(ImProto.e.a.a), new kotlinx.serialization.internal.t0(r2, r2), r2, new kotlinx.serialization.internal.f(r2), kotlinx.serialization.builtins.a.t(ReplyProto.c.a.a)};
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
            b(r1, (r) r2);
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
        private long g;

        @NotNull
        private String h;

        @NotNull
        private String i;
        private int j;

        @NotNull
        private byte[] k;

        @NotNull
        private List<Long> l;

        @Nullable
        private ImProto.d m;

        @NotNull
        private String n;
        private long o;

        @NotNull
        private String p;
        private long q;

        @NotNull
        private String r;

        @NotNull
        private List<String> s;

        @Nullable
        private ImProto.e t;

        @NotNull
        private Map<String, String> u;

        @NotNull
        private String v;

        @NotNull
        private List<String> w;

        @Nullable
        private ReplyProto.c x;

        @Nullable
        private r y;

        public b() {
            this.c = "";
            this.e = "";
            this.h = "";
            this.i = "";
            this.k = new byte[0];
            this.l = kotlin.collections.r.m();
            this.n = "";
            this.p = "";
            this.r = "";
            this.s = kotlin.collections.r.m();
            this.u = kotlin.collections.j0.h();
            this.v = "";
            this.w = kotlin.collections.r.m();
        }

        @NotNull
        public final r a() {
            r r1 = this.y;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new r(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.y = (r) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(r.class)), r4);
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
        public final kotlinx.serialization.c<r> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ r(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) String r14, @ProtoNumber(number = 4) long r15, @ProtoNumber(number = 5) String r17, @ProtoNumber(number = 6) long r18, @ProtoNumber(number = 7) long r20, @ProtoNumber(number = 8) String r22, @ProtoNumber(number = 9) String r23, @ProtoNumber(number = 10) int r24, @ProtoNumber(number = 11) byte[] r25, @ProtoNumber(number = 12) List r26, @ProtoNumber(number = 13) ImProto.d r27, @ProtoNumber(number = 14) String r28, @ProtoNumber(number = 15) long r29, @ProtoNumber(number = 16) String r31, @ProtoNumber(number = 17) long r32, @ProtoNumber(number = 18) String r34, @ProtoNumber(number = ConnectionResult.SERVICE_MISSING_PERMISSION) List r35, @ProtoNumber(number = 21) ImProto.e r36, @ProtoNumber(number = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE) Map r37, @ProtoNumber(number = 23) String r38, @ProtoNumber(number = 24) List r39, @ProtoNumber(number = AvailableCode.ERROR_ON_ACTIVITY_RESULT) ReplyProto.c r40, u1 r41) {
        if (8916992 == (r9 & 8916992)) goto L6;
        kotlinx.serialization.internal.k1.a(r9, 8916992, a.a.getDescriptor());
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
        this.g = 0;
    L34:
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
    L50:
        if ((r9 & 2048) != 0) goto L52;
        List r2 = kotlin.collections.r.m();
    L53:
        this.l = r2;
        this.m = r27;
        if ((r9 & Segment.SIZE) != 0) goto L56;
        this.n = "";
    L58:
        if ((r9 & 16384) != 0) goto L60;
        this.o = 0;
    L62:
        if ((32768 & r9) != 0) goto L64;
        this.p = "";
    L66:
        if ((65536 & r9) != 0) goto L68;
        this.q = 0;
    L70:
        if ((131072 & r9) != 0) goto L72;
        this.r = "";
    L74:
        if ((262144 & r9) != 0) goto L76;
        List r3 = kotlin.collections.r.m();
    L77:
        this.s = r3;
        this.t = r36;
        if ((1048576 & r9) != 0) goto L80;
        Map r4 = kotlin.collections.j0.h();
    L81:
        this.u = r4;
        if ((2097152 & r9) != 0) goto L84;
        this.v = "";
    L86:
        if ((r9 & 4194304) != 0) goto L88;
        List r1 = kotlin.collections.r.m();
    L89:
        this.w = r1;
        this.x = r40;
        return;
    L88:
        r1 = r39;
        goto L89
    L84:
        this.v = r38;
        goto L86
    L80:
        r4 = r37;
        goto L81
    L76:
        r3 = r35;
        goto L77
    L72:
        this.r = r34;
        goto L74
    L68:
        this.q = r32;
        goto L70
    L64:
        this.p = r31;
        goto L66
    L60:
        this.o = r29;
        goto L62
    L56:
        this.n = r28;
        goto L58
    L52:
        r2 = r26;
        goto L53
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
        this.g = r20;
        goto L34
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

    public r(long r17, long r19, @NotNull String r21, long r22, @NotNull String r24, long r25, long r27, @NotNull String r29, @NotNull String r30, int r31, @NotNull byte[] r32, @NotNull List<Long> r33, @Nullable ImProto.d r34, @NotNull String r35, long r36, @NotNull String r38, long r39, @NotNull String r41, @NotNull List<String> r42, @Nullable ImProto.e r43, @NotNull Map<String, String> r44, @NotNull String r45, @NotNull List<String> r46, @Nullable ReplyProto.c r47) {
        Intrinsics.checkNotNullParameter(r21, "fromIdType");
        Intrinsics.checkNotNullParameter(r24, "toIdType");
        Intrinsics.checkNotNullParameter(r29, "topic");
        Intrinsics.checkNotNullParameter(r30, "partitionId");
        Intrinsics.checkNotNullParameter(r32, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r33, "osPushUids");
        Intrinsics.checkNotNullParameter(r35, "uuid");
        Intrinsics.checkNotNullParameter(r38, "storeHistory");
        Intrinsics.checkNotNullParameter(r41, "extension");
        Intrinsics.checkNotNullParameter(r42, "targetUserTags");
        Intrinsics.checkNotNullParameter(r44, "extensions");
        Intrinsics.checkNotNullParameter(r45, "toIdRegion");
        Intrinsics.checkNotNullParameter(r46, "statTags");
        this.a = r17;
        this.b = r19;
        this.c = r21;
        this.d = r22;
        this.e = r24;
        this.f = r25;
        this.g = r27;
        this.h = r29;
        this.i = r30;
        this.j = r31;
        this.k = r32;
        this.l = r33;
        this.m = r34;
        this.n = r35;
        this.o = r36;
        this.p = r38;
        this.q = r39;
        this.r = r41;
        this.s = r42;
        this.t = r43;
        this.u = r44;
        this.v = r45;
        this.w = r46;
        this.x = r47;
    }

    @JvmStatic
    public static final void l(@NotNull r r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.I(r11, 6, r9.g);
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
        if (r16 == false) goto L102;
        r10.h0(r11, 10, kotlinx.serialization.internal.k.c, r9.k);
    L102:
        if (r10.E(r11, 11) == false) goto L105;
    L103:
        boolean r17 = true;
    L108:
        if (r17 == false) goto L110;
        r10.h0(r11, 11, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.l);
    L110:
        r10.N(r11, 12, ImProto.d.a.a, r9.m);
        if (r10.E(r11, 13) == false) goto L114;
    L112:
        boolean r18 = true;
    L117:
        if (r18 == false) goto L120;
        r10.C(r11, 13, r9.n);
    L120:
        if (r10.E(r11, 14) == false) goto L123;
    L121:
        boolean r19 = true;
    L126:
        if (r19 == false) goto L129;
        r10.I(r11, 14, r9.o);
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
        if (r4 == false) goto L156;
        r10.C(r11, 17, r9.r);
    L156:
        if (r10.E(r11, 18) == false) goto L159;
    L157:
        boolean r21 = true;
    L162:
        if (r21 == false) goto L164;
        r10.h0(r11, 18, new kotlinx.serialization.internal.f(z1.a), r9.s);
    L164:
        r10.N(r11, 19, ImProto.e.a.a, r9.t);
        if (r10.E(r11, 20) == false) goto L168;
    L166:
        boolean r22 = true;
    L171:
        if (r22 == false) goto L174;
        z1 r23 = z1.a;
        r10.h0(r11, 20, new kotlinx.serialization.internal.t0(r23, r23), r9.u);
    L174:
        if (r10.E(r11, 21) == false) goto L177;
    L175:
        boolean r24 = true;
    L180:
        if (r24 == false) goto L183;
        r10.C(r11, 21, r9.v);
    L183:
        if (r10.E(r11, 22) == false) goto L186;
    L184:
        r0 = true;
    L188:
        if (r0 == false) goto L190;
        r10.h0(r11, 22, new kotlinx.serialization.internal.f(z1.a), r9.w);
    L190:
        r10.N(r11, 23, ReplyProto.c.a.a, r9.x);
        return;
    L186:
        if (Intrinsics.c(r9.w, kotlin.collections.r.m()) == true) goto L188;
    L177:
        if (Intrinsics.c(r9.v, "") == false) goto L175;
        r24 = false;
        goto L180
    L168:
        if (Intrinsics.c(r9.u, kotlin.collections.j0.h()) == false) goto L166;
        r22 = false;
        goto L171
    L159:
        if (Intrinsics.c(r9.s, kotlin.collections.r.m()) == false) goto L157;
        r21 = false;
        goto L162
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
        if (r9.o != 0) goto L121;
        r19 = false;
        goto L126
    L114:
        if (Intrinsics.c(r9.n, "") == false) goto L112;
        r18 = false;
        goto L117
    L105:
        if (Intrinsics.c(r9.l, kotlin.collections.r.m()) == false) goto L103;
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
        if (r9.g != 0) goto L58;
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
        return this.u;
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
        return this.m;
    }

    @Nullable
    public final ReplyProto.c h() {
        return this.x;
    }

    public final long i() {
        return this.f;
    }

    @NotNull
    public final String j() {
        return this.e;
    }

    @NotNull
    public final String k() {
        return this.n;
    }
}
