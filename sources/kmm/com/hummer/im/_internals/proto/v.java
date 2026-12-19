package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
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
public final class v {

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
    private final long j;
    private final long k;

    @NotNull
    private final String l;
    private final int m;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<v> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.RevokeMPChatRequest", r0, 13);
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
            r1.l("extra", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("timestamp", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("option", true);
            r1.r(new ProtoNumber.Impl(13));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public v a(@NotNull kotlinx.serialization.encoding.e r43) {
            Intrinsics.checkNotNullParameter(r43, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r43.b(r1);
            String r3 = null;
            if (r0.m() == false) goto L5;
            long r15 = r0.g(r1, 0);
            long r17 = r0.g(r1, 1);
            String r2 = r0.k(r1, 2);
            long r13 = r0.g(r1, 3);
            String r10 = r0.k(r1, 4);
            long r19 = r0.g(r1, 5);
            Object r4 = r0.z(r1, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), null);
            String r7 = r0.k(r1, 7);
            String r8 = r0.k(r1, 8);
            long r11 = r0.g(r1, 9);
            long r5 = r0.g(r1, 10);
            String r33 = r0.k(r1, 11);
            long r31 = r5;
            String r27 = r7;
            String r28 = r8;
            int r34 = r0.h(r1, 12);
            String r23 = r10;
            long r29 = r11;
            long r21 = r13;
            long r24 = r19;
            String r20 = r2;
            long r18 = r17;
            long r16 = r15;
            int r110 = 8191;
        L28:
            r0.c(r1);
            return new v(r110, r16, r18, r20, r21, r23, r24, (List) r4, r27, r28, r29, r31, r33, r34, null);
        L5:
            int r6 = 12;
            Object r111 = null;
            String r112 = null;
            String r113 = null;
            long r22 = 0;
            long r25 = 0;
            long r26 = 0;
            long r210 = 0;
            long r211 = 0;
            long r32 = 0;
            int r14 = 0;
            int r212 = 0;
            boolean r35 = true;
            String r114 = null;
            String r115 = null;
        L6:
            if (r35 == false) goto L27;
            int r116 = r0.S(r1);
            switch(r116) {
                case -1: goto L26;
                case 0: goto L23;
                case 1: goto L22;
                case 2: goto L21;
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
            throw new UnknownFieldException(r116);
        L26:
            r6 = 12;
            r35 = false;
            goto L6
        L11:
            r212 = r0.h(r1, r6);
            r14 = r14 | 4096;
            goto L6
        L12:
            r113 = r0.k(r1, 11);
            r14 = r14 | 2048;
            goto L6
        L13:
            r22 = r0.g(r1, 10);
            r14 = r14 | Segment.SHARE_MINIMUM;
            goto L6
        L14:
            r25 = r0.g(r1, 9);
            r14 = r14 | 512;
            goto L6
        L15:
            r112 = r0.k(r1, 8);
            r14 = r14 | 256;
            goto L6
        L16:
            r115 = r0.k(r1, 7);
            r14 = r14 | TJ.FLAG_FORCESSE3;
            goto L6
        L17:
            r111 = r0.z(r1, 6, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.z0.a), r111);
            r14 = r14 | 64;
        L24:
            r6 = 12;
            goto L6
        L18:
            r32 = r0.g(r1, 5);
            r14 = r14 | 32;
            goto L24
        L19:
            r114 = r0.k(r1, 4);
            r14 = r14 | 16;
            goto L24
        L20:
            r26 = r0.g(r1, 3);
            r14 = r14 | 8;
            goto L24
        L21:
            r3 = r0.k(r1, 2);
            r14 = r14 | 4;
            goto L24
        L22:
            r211 = r0.g(r1, 1);
            r14 = r14 | 2;
            goto L24
        L23:
            r210 = r0.g(r1, 0);
            r14 = r14 | 1;
            goto L24
        L27:
            r33 = r113;
            r34 = r212;
            long r36 = r22;
            r20 = r3;
            r4 = r111;
            r21 = r26;
            r110 = r14;
            long r38 = r25;
            r23 = r114;
            r24 = r32;
            r31 = r36;
            long r40 = r210;
            r27 = r115;
            r28 = r112;
            r16 = r40;
            r18 = r211;
            r29 = r38;
            goto L28
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull v r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            v.i(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, new kotlinx.serialization.internal.f(r1), r2, r2, r1, r1, r2, kotlinx.serialization.internal.p0.a};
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
            b(r1, (v) r2);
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
        private v a;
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

        @NotNull
        private String i;

        @NotNull
        private String j;
        private long k;
        private long l;

        @NotNull
        private String m;
        private int n;

        public b() {
            this.d = "";
            this.f = "";
            this.h = kotlin.collections.r.m();
            this.i = "";
            this.j = "";
            this.m = "";
        }

        @NotNull
        public final v a() {
            v r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new v(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (v) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(v.class)), r4);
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
        public final kotlinx.serialization.c<v> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public v() {
        this(0, 0, null, 0, null, 0, null, null, null, 0, 0, null, 0, 8191, null);
    }

    @Deprecated
    public /* synthetic */ v(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) String r15, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) List r21, @ProtoNumber(number = 8) String r22, @ProtoNumber(number = 9) String r23, @ProtoNumber(number = 10) long r24, @ProtoNumber(number = 11) long r26, @ProtoNumber(number = 12) String r28, @ProtoNumber(number = 13) int r29, u1 r30) {
        if ((r10 & 0) == 0) goto L5;
        kotlinx.serialization.internal.k1.a(r10, 0, a.a.getDescriptor());
    L5:
        long r4 = 0;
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
        this.h = "";
    L38:
        if ((r10 & 256) != 0) goto L40;
        this.i = "";
    L42:
        if ((r10 & 512) != 0) goto L44;
        this.j = 0;
    L46:
        if ((r10 & Segment.SHARE_MINIMUM) == 0) goto L49;
        r4 = r26;
    L49:
        this.k = r4;
        if ((r10 & 2048) != 0) goto L52;
        this.l = "";
    L54:
        if ((r10 & 4096) != 0) goto L56;
        this.m = 0;
        return;
    L56:
        this.m = r29;
        return;
    L52:
        this.l = r28;
        goto L54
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

    public v(long r10, long r12, @NotNull String r14, long r15, @NotNull String r17, long r18, @NotNull List<Long> r20, @NotNull String r21, @NotNull String r22, long r23, long r25, @NotNull String r27, int r28) {
        Intrinsics.checkNotNullParameter(r14, "fromIdType");
        Intrinsics.checkNotNullParameter(r17, "toIdType");
        Intrinsics.checkNotNullParameter(r20, "toUids");
        Intrinsics.checkNotNullParameter(r21, "extra");
        Intrinsics.checkNotNullParameter(r22, "uuid");
        Intrinsics.checkNotNullParameter(r27, "topic");
        this.a = r10;
        this.b = r12;
        this.c = r14;
        this.d = r15;
        this.e = r17;
        this.f = r18;
        this.g = r20;
        this.h = r21;
        this.i = r22;
        this.j = r23;
        this.k = r25;
        this.l = r27;
        this.m = r28;
    }

    public /* synthetic */ v(long r21, long r23, String r25, long r26, String r28, long r29, List r31, String r32, String r33, long r34, long r36, String r38, int r39, int r40, DefaultConstructorMarker r41) {
        if ((r40 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r40 & 2) == 0) goto L9;
        long r6 = 0;
    L10:
        String r8 = "";
        if ((r40 & 4) == 0) goto L13;
        String r1 = "";
    L15:
        if ((r40 & 8) == 0) goto L17;
        long r9 = 0;
    L19:
        if ((r40 & 16) == 0) goto L21;
        String r11 = "";
    L23:
        if ((r40 & 32) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r40 & 64) == 0) goto L29;
        List r14 = kotlin.collections.r.m();
    L31:
        if ((r40 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r15 = "";
    L35:
        if ((r40 & 256) == 0) goto L37;
        String r2 = "";
    L39:
        if ((r40 & 512) == 0) goto L41;
        long r18 = 0;
    L43:
        if ((r40 & Segment.SHARE_MINIMUM) == 0) goto L45;
        long r16 = 0;
    L47:
        if ((r40 & 2048) != 0) goto L51;
        r8 = r38;
    L51:
        if ((r40 & 4096) == 0) goto L53;
        int r0 = 0;
    L54:
        this(r4, r6, r1, r9, r11, r12, r14, r15, r2, r18, r16, r8, r0);
        return;
    L53:
        r0 = r39;
        goto L54
    L45:
        r16 = r36;
        goto L47
    L41:
        r18 = r34;
        goto L43
    L37:
        r2 = r33;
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
        goto L10
    L5:
        r4 = r21;
        goto L7
    }

    @JvmStatic
    public static final void i(@NotNull v r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        r10.I(r11, 9, r9.j);
    L93:
        if (r10.E(r11, 10) == false) goto L96;
    L94:
        boolean r3 = true;
    L99:
        if (r3 == false) goto L102;
        r10.I(r11, 10, r9.k);
    L102:
        if (r10.E(r11, 11) == false) goto L105;
    L103:
        boolean r4 = true;
    L108:
        if (r4 == false) goto L111;
        r10.C(r11, 11, r9.l);
    L111:
        if (r10.E(r11, 12) == false) goto L114;
    L112:
        r0 = true;
    L116:
        if (r0 == false) goto L119;
        r10.y(r11, 12, r9.m);
        return;
    L119:
        return;
    L114:
        if (r9.m == 0) goto L116;
    L105:
        if (Intrinsics.c(r9.l, "") == false) goto L103;
        r4 = false;
        goto L108
    L96:
        if (r9.k != 0) goto L94;
        r3 = false;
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
    public final String a() {
        return this.h;
    }

    public final long b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.m;
    }

    public final long e() {
        return this.j;
    }

    public final long f() {
        return this.f;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.i;
    }
}
