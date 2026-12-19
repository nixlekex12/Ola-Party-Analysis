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
public final class p {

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
    private final long h;
    private final int i;

    @NotNull
    private final byte[] j;

    @NotNull
    private final String k;
    private final long l;

    @NotNull
    private final String m;

    @NotNull
    private final String n;

    @NotNull
    private final Map<String, String> o;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<p> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.ModifyMPChatRequest", r0, 15);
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
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("timestamp", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(14));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(15));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public p a(@NotNull kotlinx.serialization.encoding.e r42) {
            Intrinsics.checkNotNullParameter(r42, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r42.b(r1);
            int r7 = 10;
            if (r0.m() == false) goto L5;
            long r18 = r0.g(r1, 0);
            long r2 = r0.g(r1, 1);
            String r4 = r0.k(r1, 2);
            long r20 = r0.g(r1, 3);
            String r12 = r0.k(r1, 4);
            long r14 = r0.g(r1, 5);
            Object r6 = r0.z(r1, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), null);
            long r9 = r0.g(r1, 7);
            int r11 = r0.h(r1, 8);
            Object r8 = r0.z(r1, 9, kotlinx.serialization.internal.k.c, null);
            String r10 = r0.k(r1, 10);
            long r22 = r0.g(r1, 11);
            String r13 = r0.k(r1, 12);
            String r5 = r0.k(r1, 13);
            z1 r3 = z1.a;
            Object r15 = r0.z(r1, 14, new kotlinx.serialization.internal.t0(r3, r3), null);
            String r34 = r5;
            String r30 = r10;
            long r26 = r9;
            int r28 = r11;
            String r33 = r13;
            long r31 = r22;
            String r23 = r12;
            long r24 = r14;
            int r16 = 32767;
            String r19 = r4;
            long r17 = r2;
            long r110 = r18;
        L31:
            r0.c(r1);
            return new p(r16, r110, r17, r19, r20, r23, r24, (List) r6, r26, r28, (byte[]) r8, r30, r31, r33, r34, (Map) r15, null);
        L5:
            int r21 = 14;
            long r111 = 0;
            Object r25 = null;
            Object r27 = null;
            String r29 = null;
            Object r112 = null;
            String r210 = null;
            String r211 = null;
            String r212 = null;
            String r213 = null;
            long r214 = 0;
            long r32 = 0;
            long r35 = 0;
            long r36 = 0;
            long r37 = 0;
            int r38 = 0;
            int r215 = 0;
            boolean r39 = true;
        L6:
            if (r39 == false) goto L30;
            int r113 = r0.S(r1);
            switch(r113) {
                case -1: goto L29;
                case 0: goto L26;
                case 1: goto L25;
                case 2: goto L24;
                case 3: goto L23;
                case 4: goto L22;
                case 5: goto L21;
                case 6: goto L20;
                case 7: goto L18;
                case 8: goto L17;
                case 9: goto L16;
                case 10: goto L15;
                case 11: goto L14;
                case 12: goto L13;
                case 13: goto L12;
                case 14: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r113);
        L29:
            r21 = 14;
            r39 = false;
            goto L6
        L11:
            z1 r114 = z1.a;
            r112 = r0.z(r1, r21, new kotlinx.serialization.internal.t0(r114, r114), r112);
            r38 = r38 | 16384;
            goto L6
        L12:
            r213 = r0.k(r1, 13);
            r38 = r38 | Segment.SIZE;
            goto L6
        L13:
            r212 = r0.k(r1, 12);
            r38 = r38 | 4096;
            goto L6
        L14:
            r37 = r0.g(r1, 11);
            r38 = r38 | 2048;
        L19:
            r21 = 14;
            goto L6
        L15:
            r211 = r0.k(r1, r7);
            r38 = r38 | Segment.SHARE_MINIMUM;
            goto L19
        L16:
            r25 = r0.z(r1, 9, kotlinx.serialization.internal.k.c, r25);
            r38 = r38 | 512;
            goto L19
        L17:
            r215 = r0.h(r1, 8);
            r38 = r38 | 256;
            goto L19
        L18:
            r214 = r0.g(r1, 7);
            r38 = r38 | TJ.FLAG_FORCESSE3;
            goto L19
        L20:
            r27 = r0.z(r1, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r27);
            r38 = r38 | 64;
        L27:
            r21 = 14;
            r7 = 10;
            goto L6
        L21:
            r32 = r0.g(r1, 5);
            r38 = r38 | 32;
            goto L27
        L22:
            r210 = r0.k(r1, 4);
            r38 = r38 | 16;
            goto L27
        L23:
            r36 = r0.g(r1, 3);
            r38 = r38 | 8;
            goto L27
        L24:
            r38 = r38 | 4;
            r29 = r0.k(r1, 2);
            goto L27
        L25:
            r111 = r0.g(r1, 1);
            r38 = r38 | 2;
            goto L27
        L26:
            r35 = r0.g(r1, 0);
            r38 = r38 | 1;
            goto L27
        L30:
            r8 = r25;
            r16 = r38;
            r15 = r112;
            r17 = r111;
            r23 = r210;
            r26 = r214;
            r28 = r215;
            r110 = r35;
            r20 = r36;
            r19 = r29;
            r33 = r212;
            r34 = r213;
            r6 = r27;
            long r310 = r32;
            r30 = r211;
            r24 = r310;
            r31 = r37;
            goto L31
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull p r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            p.j(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, new kotlinx.serialization.internal.f(r1), r1, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, r2, r1, r2, r2, new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (p) r2);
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
        private p a;
        private long b;
        private long c;

        @NotNull
        private String d;
        private long e;

        @NotNull
        private String f;
        private long g;

        @NotNull
        private List<Long> h;
        private long i;
        private int j;

        @NotNull
        private byte[] k;

        @NotNull
        private String l;
        private long m;

        @NotNull
        private String n;

        @NotNull
        private String o;

        @NotNull
        private Map<String, String> p;

        public b() {
            this.d = "";
            this.f = "";
            this.h = kotlin.collections.r.m();
            this.k = new byte[0];
            this.l = "";
            this.n = "";
            this.o = "";
            this.p = kotlin.collections.j0.h();
        }

        @NotNull
        public final p a() {
            p r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new p(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (p) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(p.class)), r4);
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
        public final kotlinx.serialization.c<p> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public p() {
        this(0, 0, null, 0, null, 0, null, 0, 0, null, null, 0, null, null, null, 32767, null);
    }

    @Deprecated
    public /* synthetic */ p(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) String r15, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) List r21, @ProtoNumber(number = 8) long r22, @ProtoNumber(number = 9) int r24, @ProtoNumber(number = 10) byte[] r25, @ProtoNumber(number = 11) String r26, @ProtoNumber(number = 12) long r27, @ProtoNumber(number = 13) String r29, @ProtoNumber(number = 14) String r30, @ProtoNumber(number = 15) Map r31, u1 r32) {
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
        List r2 = kotlin.collections.r.m();
    L33:
        this.g = r2;
        if ((r10 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
    L38:
        if ((r10 & 256) != 0) goto L40;
        this.i = 0;
    L42:
        if ((r10 & 512) != 0) goto L44;
        this.j = new byte[0];
    L46:
        if ((r10 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = "";
    L50:
        if ((r10 & 2048) != 0) goto L52;
        this.l = 0;
    L54:
        if ((r10 & 4096) != 0) goto L56;
        this.m = "";
    L58:
        if ((r10 & Segment.SIZE) != 0) goto L60;
        this.n = "";
    L62:
        if ((r10 & 16384) != 0) goto L64;
        Map r1 = kotlin.collections.j0.h();
    L65:
        this.o = r1;
        return;
    L64:
        r1 = r31;
        goto L65
    L60:
        this.n = r30;
        goto L62
    L56:
        this.m = r29;
        goto L58
    L52:
        this.l = r27;
        goto L54
    L48:
        this.k = r26;
        goto L50
    L44:
        this.j = r25;
        goto L46
    L40:
        this.i = r24;
        goto L42
    L36:
        this.h = r22;
        goto L38
    L32:
        r2 = r21;
        goto L33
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

    public p(long r12, long r14, @NotNull String r16, long r17, @NotNull String r19, long r20, @NotNull List<Long> r22, long r23, int r25, @NotNull byte[] r26, @NotNull String r27, long r28, @NotNull String r30, @NotNull String r31, @NotNull Map<String, String> r32) {
        Intrinsics.checkNotNullParameter(r16, "fromIdType");
        Intrinsics.checkNotNullParameter(r19, "toIdType");
        Intrinsics.checkNotNullParameter(r22, "toUids");
        Intrinsics.checkNotNullParameter(r26, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r27, "uuid");
        Intrinsics.checkNotNullParameter(r30, "topic");
        Intrinsics.checkNotNullParameter(r31, "extension");
        Intrinsics.checkNotNullParameter(r32, "extensions");
        this.a = r12;
        this.b = r14;
        this.c = r16;
        this.d = r17;
        this.e = r19;
        this.f = r20;
        this.g = r22;
        this.h = r23;
        this.i = r25;
        this.j = r26;
        this.k = r27;
        this.l = r28;
        this.m = r30;
        this.n = r31;
        this.o = r32;
    }

    public /* synthetic */ p(long r21, long r23, String r25, long r26, String r28, long r29, List r31, long r32, int r34, byte[] r35, String r36, long r37, String r39, String r40, Map r41, int r42, DefaultConstructorMarker r43) {
        if ((r42 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r42 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r42 & 4) == 0) goto L13;
        String r1 = "";
    L15:
        if ((r42 & 8) == 0) goto L17;
        long r9 = 0;
    L19:
        if ((r42 & 16) == 0) goto L21;
        String r11 = "";
    L23:
        if ((r42 & 32) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r42 & 64) == 0) goto L29;
        List r14 = kotlin.collections.r.m();
    L31:
        if ((r42 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        long r15 = 0;
    L35:
        if ((r42 & 256) == 0) goto L37;
        int r2 = 0;
    L39:
        if ((r42 & 512) == 0) goto L41;
        byte[] r3 = new byte[0];
    L43:
        if ((r42 & Segment.SHARE_MINIMUM) == 0) goto L45;
        String r8 = "";
    L46:
        String r44 = r8;
        if ((r42 & 2048) == 0) goto L49;
        long r17 = 0;
    L51:
        if ((r42 & 4096) == 0) goto L53;
        String r10 = "";
    L54:
        String r19 = r10;
        if ((r42 & Segment.SIZE) == 0) goto L57;
        String r13 = "";
    L59:
        if ((r42 & 16384) == 0) goto L61;
        Map r0 = kotlin.collections.j0.h();
    L62:
        this(r4, r6, r1, r9, r11, r12, r14, r15, r2, r3, r44, r17, r19, r13, r0);
        return;
    L61:
        r0 = r41;
        goto L62
    L57:
        r13 = r40;
        goto L59
    L53:
        r10 = r39;
        goto L54
    L49:
        r17 = r37;
        goto L51
    L45:
        r8 = r36;
        goto L46
    L41:
        r3 = r35;
        goto L43
    L37:
        r2 = r34;
        goto L39
    L33:
        r15 = r32;
        goto L35
    L29:
        r14 = r31;
        goto L31
    L25:
        r12 = r29;
        goto L27
    L21:
        r11 = r28;
        goto L23
    L17:
        r9 = r26;
        goto L19
    L13:
        r1 = r25;
        goto L15
    L9:
        r6 = r23;
        goto L11
    L5:
        r4 = r21;
        goto L7
    }

    @JvmStatic
    public static final void j(@NotNull p r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.I(r11, 7, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r14 = true;
    L81:
        if (r14 == false) goto L84;
        r10.y(r11, 8, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        boolean r15 = true;
    L90:
        if (r15 == false) goto L93;
        r10.h0(r11, 9, kotlinx.serialization.internal.k.c, r9.j);
    L93:
        if (r10.E(r11, 10) == false) goto L96;
    L94:
        boolean r16 = true;
    L99:
        if (r16 == false) goto L102;
        r10.C(r11, 10, r9.k);
    L102:
        if (r10.E(r11, 11) == false) goto L105;
    L103:
        boolean r3 = true;
    L108:
        if (r3 == false) goto L111;
        r10.I(r11, 11, r9.l);
    L111:
        if (r10.E(r11, 12) == false) goto L114;
    L112:
        boolean r4 = true;
    L117:
        if (r4 == false) goto L120;
        r10.C(r11, 12, r9.m);
    L120:
        if (r10.E(r11, 13) == false) goto L123;
    L121:
        boolean r17 = true;
    L126:
        if (r17 == false) goto L129;
        r10.C(r11, 13, r9.n);
    L129:
        if (r10.E(r11, 14) == false) goto L132;
    L130:
        r0 = true;
    L134:
        if (r0 == false) goto L137;
        z1 r18 = z1.a;
        r10.h0(r11, 14, new kotlinx.serialization.internal.t0(r18, r18), r9.o);
        return;
    L137:
        return;
    L132:
        if (Intrinsics.c(r9.o, kotlin.collections.j0.h()) == true) goto L134;
    L123:
        if (Intrinsics.c(r9.n, "") == false) goto L121;
        r17 = false;
        goto L126
    L114:
        if (Intrinsics.c(r9.m, "") == false) goto L112;
        r4 = false;
        goto L117
    L105:
        if (r9.l != 0) goto L103;
        r3 = false;
        goto L108
    L96:
        if (Intrinsics.c(r9.k, "") == false) goto L94;
        r16 = false;
        goto L99
    L87:
        if (Intrinsics.c(r9.j, new byte[0]) == false) goto L85;
        r15 = false;
        goto L90
    L78:
        if (r9.i != 0) goto L76;
        r14 = false;
        goto L81
    L69:
        if (r9.h != 0) goto L67;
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
        return this.j;
    }

    @NotNull
    public final String b() {
        return this.n;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.o;
    }

    public final long d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public final int f() {
        return this.i;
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
        return this.k;
    }
}
