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
public final class s {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;
    private final int g;

    @NotNull
    private final byte[] h;

    @NotNull
    private final List<Long> i;

    @Nullable
    private final ImProto.d j;

    @NotNull
    private final String k;
    private final int l;

    @NotNull
    private final String m;
    private final long n;

    @NotNull
    private final String o;

    @NotNull
    private final List<String> p;

    @NotNull
    private final Map<String, String> q;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<s> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.MultiCastP2PChatRequest", r0, 17);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("partitionId", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("osPushUids", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("retentionPeriod", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(15));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(16));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(17));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public s a(@NotNull kotlinx.serialization.encoding.e r44) {
            Intrinsics.checkNotNullParameter(r44, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r44.b(r1);
            int r8 = 10;
            if (r0.m() == false) goto L5;
            long r20 = r0.g(r1, 0);
            long r4 = r0.g(r1, 1);
            long r2 = r0.g(r1, 2);
            long r22 = r0.g(r1, 3);
            String r13 = r0.k(r1, 4);
            String r12 = r0.k(r1, 5);
            int r11 = r0.h(r1, 6);
            Object r10 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, null);
            Object r7 = r0.z(r1, 8, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), null);
            Object r9 = r0.l(r1, 9, ImProto.d.a.a, null);
            String r14 = r0.k(r1, 10);
            int r15 = r0.h(r1, 11);
            String r16 = r0.k(r1, 12);
            long r18 = r0.g(r1, 13);
            String r6 = r0.k(r1, 14);
            z1 r3 = z1.a;
            Object r5 = r0.z(r1, 15, new kotlinx.serialization.internal.f(r3), null);
            Object r17 = r0.z(r1, 16, new kotlinx.serialization.internal.t0(r3, r3), null);
            String r34 = r6;
            int r25 = r11;
            String r24 = r12;
            int r30 = r15;
            String r31 = r16;
            long r32 = r18;
            long r19 = r20;
            long r21 = r22;
            long r110 = r2;
            long r111 = r4;
            int r112 = 131071;
            String r29 = r14;
            String r23 = r13;
        L34:
            r0.c(r1);
            return new s(r112, r19, r111, r110, r21, r23, r24, r25, (byte[]) r10, (List) r7, (ImProto.d) r9, r29, r30, r31, r32, r34, (List) r5, (Map) r17, null);
        L5:
            int r26 = 16;
            long r27 = 0;
            Object r28 = null;
            Object r33 = null;
            Object r35 = null;
            String r36 = null;
            Object r113 = null;
            Object r114 = null;
            String r210 = null;
            String r211 = null;
            String r212 = null;
            String r37 = null;
            long r213 = 0;
            long r38 = 0;
            long r39 = 0;
            long r310 = 0;
            int r40 = 0;
            int r311 = 0;
            int r312 = 0;
            boolean r41 = true;
        L6:
            if (r41 == false) goto L33;
            int r115 = r0.S(r1);
            switch(r115) {
                case -1: goto L32;
                case 0: goto L29;
                case 1: goto L28;
                case 2: goto L27;
                case 3: goto L26;
                case 4: goto L25;
                case 5: goto L24;
                case 6: goto L23;
                case 7: goto L22;
                case 8: goto L21;
                case 9: goto L19;
                case 10: goto L18;
                case 11: goto L17;
                case 12: goto L16;
                case 13: goto L15;
                case 14: goto L14;
                case 15: goto L12;
                case 16: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r115);
        L32:
            r26 = 16;
            r41 = false;
            goto L6
        L11:
            z1 r116 = z1.a;
            r114 = r0.z(r1, r26, new kotlinx.serialization.internal.t0(r116, r116), r114);
            int r117 = 65536;
        L13:
            r40 = r40 | r117;
            goto L6
        L12:
            r113 = r0.z(r1, 15, new kotlinx.serialization.internal.f(z1.a), r113);
            r117 = 32768;
            goto L13
        L14:
            r37 = r0.k(r1, 14);
            r40 = r40 | 16384;
            goto L6
        L15:
            r38 = r0.g(r1, 13);
            r40 = r40 | Segment.SIZE;
        L20:
            r26 = 16;
            goto L6
        L16:
            r212 = r0.k(r1, 12);
            r40 = r40 | 4096;
            goto L20
        L17:
            r312 = r0.h(r1, 11);
            r40 = r40 | 2048;
            goto L20
        L18:
            r211 = r0.k(r1, r8);
            r40 = r40 | Segment.SHARE_MINIMUM;
            goto L20
        L19:
            r28 = r0.l(r1, 9, ImProto.d.a.a, r28);
            r40 = r40 | 512;
            goto L20
        L21:
            r33 = r0.z(r1, 8, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r33);
            r40 = r40 | 256;
        L30:
            r26 = 16;
            r8 = 10;
            goto L6
        L22:
            r35 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, r35);
            r40 = r40 | TJ.FLAG_FORCESSE3;
            goto L30
        L23:
            r311 = r0.h(r1, 6);
            r40 = r40 | 64;
            goto L30
        L24:
            r210 = r0.k(r1, 5);
            r40 = r40 | 32;
            goto L30
        L25:
            r40 = r40 | 16;
            r36 = r0.k(r1, 4);
            goto L30
        L26:
            r310 = r0.g(r1, 3);
            r40 = r40 | 8;
            goto L30
        L27:
            r27 = r0.g(r1, 2);
            r40 = r40 | 4;
            goto L30
        L28:
            r213 = r0.g(r1, 1);
            r40 = r40 | 2;
            goto L30
        L29:
            r39 = r0.g(r1, 0);
            r40 = r40 | 1;
            goto L30
        L33:
            r9 = r28;
            r10 = r35;
            r5 = r113;
            r17 = r114;
            r110 = r27;
            r111 = r213;
            r24 = r210;
            r31 = r212;
            r25 = r311;
            r32 = r38;
            r19 = r39;
            r21 = r310;
            r112 = r40;
            r23 = r36;
            r29 = r211;
            r7 = r33;
            int r42 = r312;
            r34 = r37;
            r30 = r42;
            goto L34
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull s r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            s.h(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.p0 r3 = kotlinx.serialization.internal.p0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, r2, r3, kotlinx.serialization.internal.k.c, new kotlinx.serialization.internal.f(r1), kotlinx.serialization.builtins.a.t(ImProto.d.a.a), r2, r3, r2, r1, r2, new kotlinx.serialization.internal.f(r2), new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (s) r2);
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
        private s a;
        private long b;
        private long c;
        private long d;
        private long e;

        @NotNull
        private String f;

        @NotNull
        private String g;
        private int h;

        @NotNull
        private byte[] i;

        @NotNull
        private List<Long> j;

        @Nullable
        private ImProto.d k;

        @NotNull
        private String l;
        private int m;

        @NotNull
        private String n;
        private long o;

        @NotNull
        private String p;

        @NotNull
        private List<String> q;

        @NotNull
        private Map<String, String> r;

        public b() {
            this.f = "";
            this.g = "";
            this.i = new byte[0];
            this.j = kotlin.collections.r.m();
            this.l = "";
            this.n = "";
            this.p = "";
            this.q = kotlin.collections.r.m();
            this.r = kotlin.collections.j0.h();
        }

        @NotNull
        public final s a() {
            s r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new s(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (s) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(s.class)), r4);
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
        public final kotlinx.serialization.c<s> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ s(int r8, @ProtoNumber(number = 1) long r9, @ProtoNumber(number = 2) long r11, @ProtoNumber(number = 3) long r13, @ProtoNumber(number = 4) long r15, @ProtoNumber(number = 5) String r17, @ProtoNumber(number = 6) String r18, @ProtoNumber(number = 7) int r19, @ProtoNumber(number = 8) byte[] r20, @ProtoNumber(number = 9) List r21, @ProtoNumber(number = 10) ImProto.d r22, @ProtoNumber(number = 11) String r23, @ProtoNumber(number = 12) int r24, @ProtoNumber(number = 13) String r25, @ProtoNumber(number = 14) long r26, @ProtoNumber(number = 15) String r28, @ProtoNumber(number = 16) List r29, @ProtoNumber(number = 17) Map r30, u1 r31) {
        if (512 == (r8 & 512)) goto L6;
        kotlinx.serialization.internal.k1.a(r8, 512, a.a.getDescriptor());
    L6:
        if ((r8 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r8 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r8 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r8 & 8) != 0) goto L20;
        this.d = 0;
    L22:
        if ((r8 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r8 & 32) != 0) goto L28;
        this.f = "";
    L30:
        if ((r8 & 64) != 0) goto L32;
        this.g = 0;
    L34:
        if ((r8 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = new byte[0];
    L38:
        if ((r8 & 256) != 0) goto L40;
        List r2 = kotlin.collections.r.m();
    L41:
        this.i = r2;
        this.j = r22;
        if ((r8 & Segment.SHARE_MINIMUM) != 0) goto L44;
        this.k = "";
    L46:
        if ((r8 & 2048) != 0) goto L48;
        this.l = 0;
    L50:
        if ((r8 & 4096) != 0) goto L52;
        this.m = "";
    L54:
        if ((r8 & Segment.SIZE) != 0) goto L56;
        this.n = 0;
    L58:
        if ((r8 & 16384) != 0) goto L60;
        this.o = "";
    L62:
        if ((32768 & r8) != 0) goto L64;
        List r3 = kotlin.collections.r.m();
    L65:
        this.p = r3;
        if ((r8 & 65536) != 0) goto L68;
        Map r1 = kotlin.collections.j0.h();
    L69:
        this.q = r1;
        return;
    L68:
        r1 = r30;
        goto L69
    L64:
        r3 = r29;
        goto L65
    L60:
        this.o = r28;
        goto L62
    L56:
        this.n = r26;
        goto L58
    L52:
        this.m = r25;
        goto L54
    L48:
        this.l = r24;
        goto L50
    L44:
        this.k = r23;
        goto L46
    L40:
        r2 = r21;
        goto L41
    L36:
        this.h = r20;
        goto L38
    L32:
        this.g = r19;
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
        this.c = r13;
        goto L18
    L12:
        this.b = r11;
        goto L14
    L8:
        this.a = r9;
        goto L10
    }

    public s(long r13, long r15, long r17, long r19, @NotNull String r21, @NotNull String r22, int r23, @NotNull byte[] r24, @NotNull List<Long> r25, @Nullable ImProto.d r26, @NotNull String r27, int r28, @NotNull String r29, long r30, @NotNull String r32, @NotNull List<String> r33, @NotNull Map<String, String> r34) {
        Intrinsics.checkNotNullParameter(r21, "topic");
        Intrinsics.checkNotNullParameter(r22, "partitionId");
        Intrinsics.checkNotNullParameter(r24, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r25, "osPushUids");
        Intrinsics.checkNotNullParameter(r27, "uuid");
        Intrinsics.checkNotNullParameter(r29, "storeHistory");
        Intrinsics.checkNotNullParameter(r32, "extension");
        Intrinsics.checkNotNullParameter(r33, "targetUserTags");
        Intrinsics.checkNotNullParameter(r34, "extensions");
        this.a = r13;
        this.b = r15;
        this.c = r17;
        this.d = r19;
        this.e = r21;
        this.f = r22;
        this.g = r23;
        this.h = r24;
        this.i = r25;
        this.j = r26;
        this.k = r27;
        this.l = r28;
        this.m = r29;
        this.n = r30;
        this.o = r32;
        this.p = r33;
        this.q = r34;
    }

    @JvmStatic
    public static final void h(@NotNull s r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.C(r11, 5, r9.f);
    L57:
        if (r10.E(r11, 6) == false) goto L60;
    L58:
        boolean r12 = true;
    L63:
        if (r12 == false) goto L66;
        r10.y(r11, 6, r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r13 = true;
    L72:
        if (r13 == false) goto L75;
        r10.h0(r11, 7, kotlinx.serialization.internal.k.c, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r14 = true;
    L81:
        if (r14 == false) goto L83;
        r10.h0(r11, 8, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.i);
    L83:
        r10.N(r11, 9, ImProto.d.a.a, r9.j);
        if (r10.E(r11, 10) == false) goto L87;
    L85:
        boolean r15 = true;
    L90:
        if (r15 == false) goto L93;
        r10.C(r11, 10, r9.k);
    L93:
        if (r10.E(r11, 11) == false) goto L96;
    L94:
        boolean r16 = true;
    L99:
        if (r16 == false) goto L102;
        r10.y(r11, 11, r9.l);
    L102:
        if (r10.E(r11, 12) == false) goto L105;
    L103:
        boolean r17 = true;
    L108:
        if (r17 == false) goto L111;
        r10.C(r11, 12, r9.m);
    L111:
        if (r10.E(r11, 13) == false) goto L114;
    L112:
        boolean r3 = true;
    L117:
        if (r3 == false) goto L120;
        r10.I(r11, 13, r9.n);
    L120:
        if (r10.E(r11, 14) == false) goto L123;
    L121:
        boolean r4 = true;
    L126:
        if (r4 == false) goto L129;
        r10.C(r11, 14, r9.o);
    L129:
        if (r10.E(r11, 15) == false) goto L132;
    L130:
        boolean r18 = true;
    L135:
        if (r18 == false) goto L138;
        r10.h0(r11, 15, new kotlinx.serialization.internal.f(z1.a), r9.p);
    L138:
        if (r10.E(r11, 16) == false) goto L141;
    L139:
        r0 = true;
    L143:
        if (r0 == false) goto L146;
        z1 r19 = z1.a;
        r10.h0(r11, 16, new kotlinx.serialization.internal.t0(r19, r19), r9.q);
        return;
    L146:
        return;
    L141:
        if (Intrinsics.c(r9.q, kotlin.collections.j0.h()) == true) goto L143;
    L132:
        if (Intrinsics.c(r9.p, kotlin.collections.r.m()) == false) goto L130;
        r18 = false;
        goto L135
    L123:
        if (Intrinsics.c(r9.o, "") == false) goto L121;
        r4 = false;
        goto L126
    L114:
        if (r9.n != 0) goto L112;
        r3 = false;
        goto L117
    L105:
        if (Intrinsics.c(r9.m, "") == false) goto L103;
        r17 = false;
        goto L108
    L96:
        if (r9.l != 0) goto L94;
        r16 = false;
        goto L99
    L87:
        if (Intrinsics.c(r9.k, "") == false) goto L85;
        r15 = false;
        goto L90
    L78:
        if (Intrinsics.c(r9.i, kotlin.collections.r.m()) == false) goto L76;
        r14 = false;
        goto L81
    L69:
        if (Intrinsics.c(r9.h, new byte[0]) == false) goto L67;
        r13 = false;
        goto L72
    L60:
        if (r9.g != 0) goto L58;
        r12 = false;
        goto L63
    L51:
        if (Intrinsics.c(r9.f, "") == false) goto L49;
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
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.o;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.q;
    }

    public final long d() {
        return this.c;
    }

    public final int e() {
        return this.g;
    }

    @Nullable
    public final ImProto.d f() {
        return this.j;
    }

    @NotNull
    public final String g() {
        return this.k;
    }
}
