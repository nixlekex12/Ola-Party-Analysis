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
public final class j {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final List<Long> d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;
    private final int g;

    @NotNull
    private final byte[] h;

    @Nullable
    private final ImProto.d i;

    @NotNull
    private final String j;
    private final int k;

    @NotNull
    private final List<Long> l;

    @NotNull
    private final String m;
    private final long n;

    @NotNull
    private final String o;

    @Nullable
    private final ImProto.e p;

    @NotNull
    private final Map<String, String> q;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<j> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.BatchP2PChatRequest", r0, 17);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toUids", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("partitionId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("retentionPeriod", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("disableOsPushUids", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(15));
            r1.l("osPushOptions", false);
            r1.r(new ProtoNumber.Impl(16));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(17));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public j a(@NotNull kotlinx.serialization.encoding.e r44) {
            Intrinsics.checkNotNullParameter(r44, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r44.b(r1);
            int r9 = 9;
            if (r0.m() == false) goto L5;
            long r20 = r0.g(r1, 0);
            long r4 = r0.g(r1, 1);
            long r2 = r0.g(r1, 2);
            kotlinx.serialization.internal.z0 r8 = kotlinx.serialization.internal.z0.a;
            Object r7 = r0.z(r1, 3, new kotlinx.serialization.internal.f(r8), null);
            String r13 = r0.k(r1, 4);
            String r12 = r0.k(r1, 5);
            int r11 = r0.h(r1, 6);
            Object r10 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, null);
            Object r14 = r0.l(r1, 8, ImProto.d.a.a, null);
            String r15 = r0.k(r1, 9);
            int r16 = r0.h(r1, 10);
            Object r3 = r0.z(r1, 11, new kotlinx.serialization.internal.f(r8), null);
            String r5 = r0.k(r1, 12);
            long r18 = r0.g(r1, 13);
            String r17 = r0.k(r1, 14);
            Object r6 = r0.l(r1, 15, ImProto.e.a.a, null);
            z1 r19 = z1.a;
            Object r21 = r0.z(r1, 16, new kotlinx.serialization.internal.t0(r19, r19), null);
            String r32 = r17;
            String r26 = r15;
            int r27 = r16;
            Object r22 = r3;
            long r30 = r18;
            long r38 = r20;
            String r29 = r5;
            long r110 = r2;
            int r23 = r11;
            String r24 = r12;
            String r25 = r13;
            int r111 = 131071;
            Object r28 = r14;
            Object r112 = r6;
            long r113 = r4;
        L34:
            r0.c(r1);
            return new j(r111, r38, r113, r110, (List) r7, r25, r24, r23, (byte[]) r10, (ImProto.d) r28, r26, r27, (List) r22, r29, r30, r32, (ImProto.e) r112, (Map) r21, null);
        L5:
            int r31 = 16;
            long r33 = 0;
            Object r34 = null;
            Object r35 = null;
            Object r36 = null;
            Object r114 = null;
            Object r115 = null;
            r112 = null;
            String r210 = null;
            String r211 = null;
            String r212 = null;
            String r37 = null;
            String r39 = null;
            long r213 = 0;
            long r310 = 0;
            r38 = 0;
            int r40 = 0;
            int r311 = 0;
            int r312 = 0;
            boolean r41 = true;
        L6:
            if (r41 == false) goto L33;
            int r116 = r0.S(r1);
            switch(r116) {
                case -1: goto L32;
                case 0: goto L29;
                case 1: goto L28;
                case 2: goto L27;
                case 3: goto L26;
                case 4: goto L25;
                case 5: goto L24;
                case 6: goto L23;
                case 7: goto L22;
                case 8: goto L20;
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
            throw new UnknownFieldException(r116);
        L32:
            r31 = 16;
            r41 = false;
            goto L6
        L11:
            z1 r117 = z1.a;
            r114 = r0.z(r1, r31, new kotlinx.serialization.internal.t0(r117, r117), r114);
            int r118 = 65536;
        L13:
            r40 = r40 | r118;
            goto L6
        L12:
            r112 = r0.l(r1, 15, ImProto.e.a.a, r112);
            r118 = 32768;
            goto L13
        L14:
            r39 = r0.k(r1, 14);
            r40 = r40 | 16384;
            goto L6
        L15:
            r310 = r0.g(r1, 13);
            r40 = r40 | Segment.SIZE;
        L21:
            r31 = 16;
            goto L6
        L16:
            r37 = r0.k(r1, 12);
            r40 = r40 | 4096;
            goto L21
        L17:
            r115 = r0.z(r1, 11, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r115);
            r40 = r40 | 2048;
            goto L21
        L18:
            r312 = r0.h(r1, 10);
            r40 = r40 | Segment.SHARE_MINIMUM;
            goto L21
        L19:
            r212 = r0.k(r1, r9);
            r40 = r40 | 512;
            goto L21
        L20:
            r34 = r0.l(r1, 8, ImProto.d.a.a, r34);
            r40 = r40 | 256;
            goto L21
        L22:
            r35 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, r35);
            r40 = r40 | TJ.FLAG_FORCESSE3;
        L30:
            r31 = 16;
            r9 = 9;
            goto L6
        L23:
            r311 = r0.h(r1, 6);
            r40 = r40 | 64;
            goto L30
        L24:
            r211 = r0.k(r1, 5);
            r40 = r40 | 32;
            goto L30
        L25:
            r210 = r0.k(r1, 4);
            r40 = r40 | 16;
            goto L30
        L26:
            r36 = r0.z(r1, 3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r36);
            r40 = r40 | 8;
            goto L30
        L27:
            r33 = r0.g(r1, 2);
            r40 = r40 | 4;
            goto L30
        L28:
            r213 = r0.g(r1, 1);
            r40 = r40 | 2;
            goto L30
        L29:
            r38 = r0.g(r1, 0);
            r40 = r40 | 1;
            goto L30
        L33:
            r10 = r35;
            r110 = r33;
            r22 = r115;
            r113 = r213;
            r25 = r210;
            r24 = r211;
            r26 = r212;
            r29 = r37;
            r32 = r39;
            r23 = r311;
            r27 = r312;
            r30 = r310;
            r28 = r34;
            r7 = r36;
            r111 = r40;
            r21 = r114;
            goto L34
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull j r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            j.h(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.p0 r3 = kotlinx.serialization.internal.p0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, new kotlinx.serialization.internal.f(r1), r2, r2, r3, kotlinx.serialization.internal.k.c, kotlinx.serialization.builtins.a.t(ImProto.d.a.a), r2, r3, new kotlinx.serialization.internal.f(r1), r2, r1, r2, kotlinx.serialization.builtins.a.t(ImProto.e.a.a), new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (j) r2);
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
        private j a;
        private long b;
        private long c;
        private long d;

        @NotNull
        private List<Long> e;

        @NotNull
        private String f;

        @NotNull
        private String g;
        private int h;

        @NotNull
        private byte[] i;

        @Nullable
        private ImProto.d j;

        @NotNull
        private String k;
        private int l;

        @NotNull
        private List<Long> m;

        @NotNull
        private String n;
        private long o;

        @NotNull
        private String p;

        @Nullable
        private ImProto.e q;

        @NotNull
        private Map<String, String> r;

        public b() {
            this.e = kotlin.collections.r.m();
            this.f = "";
            this.g = "";
            this.i = new byte[0];
            this.k = "";
            this.m = kotlin.collections.r.m();
            this.n = "";
            this.p = "";
            this.r = kotlin.collections.j0.h();
        }

        @NotNull
        public final j a() {
            j r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new j(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (j) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(j.class)), r4);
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
        public final kotlinx.serialization.c<j> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ j(int r8, @ProtoNumber(number = 1) long r9, @ProtoNumber(number = 2) long r11, @ProtoNumber(number = 3) long r13, @ProtoNumber(number = 4) List r15, @ProtoNumber(number = 5) String r16, @ProtoNumber(number = 6) String r17, @ProtoNumber(number = 7) int r18, @ProtoNumber(number = 8) byte[] r19, @ProtoNumber(number = 9) ImProto.d r20, @ProtoNumber(number = 10) String r21, @ProtoNumber(number = 11) int r22, @ProtoNumber(number = 12) List r23, @ProtoNumber(number = 13) String r24, @ProtoNumber(number = 14) long r25, @ProtoNumber(number = 15) String r27, @ProtoNumber(number = 16) ImProto.e r28, @ProtoNumber(number = 17) Map r29, u1 r30) {
        if (33024 == (r8 & 33024)) goto L6;
        kotlinx.serialization.internal.k1.a(r8, 33024, a.a.getDescriptor());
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
        List r2 = kotlin.collections.r.m();
    L21:
        this.d = r2;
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
    L37:
        this.i = r20;
        if ((r8 & 512) != 0) goto L40;
        this.j = "";
    L42:
        if ((r8 & Segment.SHARE_MINIMUM) != 0) goto L44;
        this.k = 0;
    L46:
        if ((r8 & 2048) != 0) goto L48;
        List r3 = kotlin.collections.r.m();
    L49:
        this.l = r3;
        if ((r8 & 4096) != 0) goto L52;
        this.m = "";
    L54:
        if ((r8 & Segment.SIZE) != 0) goto L56;
        this.n = 0;
    L58:
        if ((r8 & 16384) != 0) goto L60;
        this.o = "";
    L61:
        this.p = r28;
        if ((r8 & 65536) != 0) goto L64;
        Map r1 = kotlin.collections.j0.h();
    L65:
        this.q = r1;
        return;
    L64:
        r1 = r29;
        goto L65
    L60:
        this.o = r27;
        goto L61
    L56:
        this.n = r25;
        goto L58
    L52:
        this.m = r24;
        goto L54
    L48:
        r3 = r23;
        goto L49
    L44:
        this.k = r22;
        goto L46
    L40:
        this.j = r21;
        goto L42
    L36:
        this.h = r19;
        goto L37
    L32:
        this.g = r18;
        goto L34
    L28:
        this.f = r17;
        goto L30
    L24:
        this.e = r16;
        goto L26
    L20:
        r2 = r15;
        goto L21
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

    public j(long r13, long r15, long r17, @NotNull List<Long> r19, @NotNull String r20, @NotNull String r21, int r22, @NotNull byte[] r23, @Nullable ImProto.d r24, @NotNull String r25, int r26, @NotNull List<Long> r27, @NotNull String r28, long r29, @NotNull String r31, @Nullable ImProto.e r32, @NotNull Map<String, String> r33) {
        Intrinsics.checkNotNullParameter(r19, "toUids");
        Intrinsics.checkNotNullParameter(r20, "partitionId");
        Intrinsics.checkNotNullParameter(r21, "topic");
        Intrinsics.checkNotNullParameter(r23, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r25, "uuid");
        Intrinsics.checkNotNullParameter(r27, "disableOsPushUids");
        Intrinsics.checkNotNullParameter(r28, "storeHistory");
        Intrinsics.checkNotNullParameter(r31, "extension");
        Intrinsics.checkNotNullParameter(r33, "extensions");
        this.a = r13;
        this.b = r15;
        this.c = r17;
        this.d = r19;
        this.e = r20;
        this.f = r21;
        this.g = r22;
        this.h = r23;
        this.i = r24;
        this.j = r25;
        this.k = r26;
        this.l = r27;
        this.m = r28;
        this.n = r29;
        this.o = r31;
        this.p = r32;
        this.q = r33;
    }

    @JvmStatic
    public static final void h(@NotNull j r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.h0(r11, 3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.d);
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
        if (r13 == false) goto L74;
        r10.h0(r11, 7, kotlinx.serialization.internal.k.c, r9.h);
    L74:
        r10.N(r11, 8, ImProto.d.a.a, r9.i);
        if (r10.E(r11, 9) == false) goto L78;
    L76:
        boolean r14 = true;
    L81:
        if (r14 == false) goto L84;
        r10.C(r11, 9, r9.j);
    L84:
        if (r10.E(r11, 10) == false) goto L87;
    L85:
        boolean r15 = true;
    L90:
        if (r15 == false) goto L93;
        r10.y(r11, 10, r9.k);
    L93:
        if (r10.E(r11, 11) == false) goto L96;
    L94:
        boolean r16 = true;
    L99:
        if (r16 == false) goto L102;
        r10.h0(r11, 11, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r9.l);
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
        if (r4 == false) goto L128;
        r10.C(r11, 14, r9.o);
    L128:
        r10.N(r11, 15, ImProto.e.a.a, r9.p);
        if (r10.E(r11, 16) == false) goto L132;
    L130:
        r0 = true;
    L134:
        if (r0 == false) goto L137;
        z1 r18 = z1.a;
        r10.h0(r11, 16, new kotlinx.serialization.internal.t0(r18, r18), r9.q);
        return;
    L137:
        return;
    L132:
        if (Intrinsics.c(r9.q, kotlin.collections.j0.h()) == true) goto L134;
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
        if (Intrinsics.c(r9.l, kotlin.collections.r.m()) == false) goto L94;
        r16 = false;
        goto L99
    L87:
        if (r9.k != 0) goto L85;
        r15 = false;
        goto L90
    L78:
        if (Intrinsics.c(r9.j, "") == false) goto L76;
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
        if (Intrinsics.c(r9.d, kotlin.collections.r.m()) == false) goto L31;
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
        return this.i;
    }

    @NotNull
    public final String g() {
        return this.j;
    }
}
