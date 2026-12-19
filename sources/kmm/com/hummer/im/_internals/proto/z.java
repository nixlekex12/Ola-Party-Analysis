package kmm.com.hummer.im._internals.proto;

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
public final class z {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;
    private final long e;
    private final long f;
    private final long g;
    private final int h;

    @NotNull
    private final List<ImProto.b> i;

    @NotNull
    private final List<Integer> j;
    private final boolean k;

    @NotNull
    private final String l;
    private final boolean m;

    @NotNull
    private final String n;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<z> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.HistoryProto.ReverseListChatHistoryRequest", r0, 14);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toIdType", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("toId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("beginTimeStamp", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("endTimeStamp", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("limit", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("fromIds", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("msgTypes", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("fromColdData", true);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("exclusiveUuid", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("excludeEndTimeStamp", true);
            r1.r(new ProtoNumber.Impl(13));
            r1.l("toIdRegion", true);
            r1.r(new ProtoNumber.Impl(14));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public z a(@NotNull kotlinx.serialization.encoding.e r42) {
            Intrinsics.checkNotNullParameter(r42, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r42.b(r1);
            int r5 = 11;
            String r3 = null;
            if (r0.m() == false) goto L5;
            long r17 = r0.g(r1, 0);
            long r19 = r0.g(r1, 1);
            long r14 = r0.g(r1, 2);
            String r2 = r0.k(r1, 3);
            long r21 = r0.g(r1, 4);
            long r10 = r0.g(r1, 5);
            long r23 = r0.g(r1, 6);
            int r4 = r0.h(r1, 7);
            Object r8 = r0.z(r1, 8, new kotlinx.serialization.internal.f(ImProto.b.a.a), null);
            Object r6 = r0.z(r1, 9, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), null);
            boolean r7 = r0.d0(r1, 10);
            String r9 = r0.k(r1, 11);
            int r27 = r4;
            String r31 = r9;
            boolean r30 = r7;
            boolean r32 = r0.d0(r1, 12);
            String r33 = r0.k(r1, 13);
            long r25 = r23;
            int r13 = 16383;
            long r24 = r10;
            String r20 = r2;
            long r16 = r19;
            long r18 = r14;
            long r15 = r17;
        L29:
            r0.c(r1);
            return new z(r13, r15, r16, r18, r20, r21, r24, r25, r27, (List) r8, (List) r6, r30, r31, r32, r33, null);
        L5:
            int r11 = 13;
            Object r12 = null;
            Object r110 = null;
            String r111 = null;
            r24 = 0;
            long r26 = 0;
            long r28 = 0;
            long r34 = 0;
            long r35 = 0;
            long r36 = 0;
            int r112 = 0;
            int r22 = 0;
            boolean r29 = false;
            boolean r210 = false;
            boolean r37 = true;
            String r113 = null;
        L6:
            if (r37 == false) goto L28;
            int r114 = r0.S(r1);
            switch(r114) {
                case -1: goto L27;
                case 0: goto L24;
                case 1: goto L23;
                case 2: goto L22;
                case 3: goto L21;
                case 4: goto L20;
                case 5: goto L19;
                case 6: goto L18;
                case 7: goto L17;
                case 8: goto L16;
                case 9: goto L15;
                case 10: goto L14;
                case 11: goto L13;
                case 12: goto L12;
                case 13: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r114);
        L27:
            r11 = 13;
            r37 = false;
            goto L6
        L11:
            r111 = r0.k(r1, r11);
            r112 = r112 | Segment.SIZE;
            goto L6
        L12:
            r210 = r0.d0(r1, 12);
            r112 = r112 | 4096;
            goto L6
        L13:
            r113 = r0.k(r1, r5);
            r112 = r112 | 2048;
            goto L6
        L14:
            r29 = r0.d0(r1, 10);
            r112 = r112 | Segment.SHARE_MINIMUM;
            goto L6
        L15:
            r110 = r0.z(r1, 9, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r110);
            r112 = r112 | 512;
        L25:
            r11 = 13;
            r5 = 11;
            goto L6
        L16:
            r12 = r0.z(r1, 8, new kotlinx.serialization.internal.f(ImProto.b.a.a), r12);
            r112 = r112 | 256;
            goto L25
        L17:
            r22 = r0.h(r1, 7);
            r112 = r112 | TJ.FLAG_FORCESSE3;
            goto L25
        L18:
            r36 = r0.g(r1, 6);
            r112 = r112 | 64;
            goto L25
        L19:
            r24 = r0.g(r1, 5);
            r112 = r112 | 32;
            goto L25
        L20:
            r35 = r0.g(r1, 4);
            r112 = r112 | 16;
            goto L25
        L21:
            r3 = r0.k(r1, 3);
            r112 = r112 | 8;
            goto L25
        L22:
            r26 = r0.g(r1, 2);
            r112 = r112 | 4;
            goto L25
        L23:
            r34 = r0.g(r1, 1);
            r112 = r112 | 2;
            goto L25
        L24:
            r28 = r0.g(r1, 0);
            r112 = r112 | 1;
            goto L25
        L28:
            r8 = r12;
            r13 = r112;
            r16 = r34;
            r31 = r113;
            r30 = r29;
            int r38 = r22;
            r20 = r3;
            r6 = r110;
            r15 = r28;
            long r39 = r35;
            r33 = r111;
            r32 = r210;
            r18 = r26;
            r21 = r39;
            r25 = r36;
            r27 = r38;
            goto L29
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull z r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            z.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.p0 r3 = kotlinx.serialization.internal.p0.a;
            kotlinx.serialization.internal.i r4 = kotlinx.serialization.internal.i.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r2, r1, r1, r1, r3, new kotlinx.serialization.internal.f(ImProto.b.a.a), new kotlinx.serialization.internal.f(r3), r4, r2, r4, r2};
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
            b(r1, (z) r2);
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
        private long f;
        private long g;
        private int h;

        @NotNull
        private List<ImProto.b> i;

        @NotNull
        private List<Integer> j;
        private boolean k;

        @NotNull
        private String l;
        private boolean m;

        @NotNull
        private String n;

        @Nullable
        private z o;

        public b() {
            this.d = "";
            this.i = kotlin.collections.r.m();
            this.j = kotlin.collections.r.m();
            this.l = "";
            this.n = "";
        }

        @NotNull
        public final z a() {
            z r1 = this.o;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new z(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final b e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "exclusiveUuid");
            this.l = r2;
            return this;
        }

        @NotNull
        public final b f(boolean r1) {
            this.k = r1;
            return this;
        }

        @NotNull
        public final b g(int r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final b h(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b i(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b j(long r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "toIdType");
            this.d = r2;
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
        public final kotlinx.serialization.c<z> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public z() {
        this(0, 0, 0, null, 0, 0, 0, 0, null, null, false, null, false, null, 16383, null);
    }

    @Deprecated
    public /* synthetic */ z(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) long r15, @ProtoNumber(number = 4) String r17, @ProtoNumber(number = 5) long r18, @ProtoNumber(number = 6) long r20, @ProtoNumber(number = 7) long r22, @ProtoNumber(number = 8) int r24, @ProtoNumber(number = 9) List r25, @ProtoNumber(number = 10) List r26, @ProtoNumber(number = 11) boolean r27, @ProtoNumber(number = 12) String r28, @ProtoNumber(number = 13) boolean r29, @ProtoNumber(number = 14) String r30, u1 r31) {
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
        this.c = 0;
    L18:
        if ((r10 & 8) != 0) goto L20;
        this.d = "";
    L22:
        if ((r10 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r10 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r10 & 64) == 0) goto L33;
        r4 = r22;
    L33:
        this.g = r4;
        if ((r10 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
    L38:
        if ((r10 & 256) != 0) goto L40;
        List r2 = kotlin.collections.r.m();
    L41:
        this.i = r2;
        if ((r10 & 512) != 0) goto L44;
        List r3 = kotlin.collections.r.m();
    L45:
        this.j = r3;
        if ((r10 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = false;
    L50:
        if ((r10 & 2048) != 0) goto L52;
        this.l = "";
    L54:
        if ((r10 & 4096) != 0) goto L56;
        this.m = false;
    L58:
        if ((r10 & Segment.SIZE) != 0) goto L60;
        this.n = "";
        return;
    L60:
        this.n = r30;
        return;
    L56:
        this.m = r29;
        goto L58
    L52:
        this.l = r28;
        goto L54
    L48:
        this.k = r27;
        goto L50
    L44:
        r3 = r26;
        goto L45
    L40:
        r2 = r25;
        goto L41
    L36:
        this.h = r24;
        goto L38
    L28:
        this.f = r20;
        goto L30
    L24:
        this.e = r18;
        goto L26
    L20:
        this.d = r17;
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

    public z(long r9, long r11, long r13, @NotNull String r15, long r16, long r18, long r20, int r22, @NotNull List<ImProto.b> r23, @NotNull List<Integer> r24, boolean r25, @NotNull String r26, boolean r27, @NotNull String r28) {
        Intrinsics.checkNotNullParameter(r15, "toIdType");
        Intrinsics.checkNotNullParameter(r23, "fromIds");
        Intrinsics.checkNotNullParameter(r24, "msgTypes");
        Intrinsics.checkNotNullParameter(r26, "exclusiveUuid");
        Intrinsics.checkNotNullParameter(r28, "toIdRegion");
        this.a = r9;
        this.b = r11;
        this.c = r13;
        this.d = r15;
        this.e = r16;
        this.f = r18;
        this.g = r20;
        this.h = r22;
        this.i = r23;
        this.j = r24;
        this.k = r25;
        this.l = r26;
        this.m = r27;
        this.n = r28;
    }

    public /* synthetic */ z(long r21, long r23, long r25, String r27, long r28, long r30, long r32, int r34, List r35, List r36, boolean r37, String r38, boolean r39, String r40, int r41, DefaultConstructorMarker r42) {
        long r2 = 0;
        if ((r41 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r41 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r41 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r41 & 8) == 0) goto L17;
        String r1 = "";
    L19:
        if ((r41 & 16) == 0) goto L21;
        long r11 = 0;
    L23:
        if ((r41 & 32) == 0) goto L25;
        long r13 = 0;
    L27:
        if ((r41 & 64) != 0) goto L30;
        r2 = r32;
    L30:
        boolean r16 = false;
        if ((r41 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r15 = 0;
    L35:
        if ((r41 & 256) == 0) goto L37;
        List r10 = kotlin.collections.r.m();
    L38:
        List r43 = r10;
        if ((r41 & 512) == 0) goto L41;
        List r12 = kotlin.collections.r.m();
    L42:
        List r17 = r12;
        if ((r41 & Segment.SHARE_MINIMUM) == 0) goto L45;
        boolean r14 = false;
    L46:
        boolean r18 = r14;
        if ((r41 & 2048) == 0) goto L49;
        String r19 = "";
    L50:
        String r110 = r19;
        if ((r41 & 4096) != 0) goto L55;
        r16 = r39;
    L55:
        if ((r41 & Segment.SIZE) == 0) goto L57;
        String r0 = "";
    L58:
        this(r4, r6, r8, r1, r11, r13, r2, r15, r43, r17, r18, r110, r16, r0);
        return;
    L57:
        r0 = r40;
        goto L58
    L49:
        r19 = r38;
        goto L50
    L45:
        r14 = r37;
        goto L46
    L41:
        r12 = r36;
        goto L42
    L37:
        r10 = r35;
        goto L38
    L33:
        r15 = r34;
        goto L35
    L25:
        r13 = r30;
        goto L27
    L21:
        r11 = r28;
        goto L23
    L17:
        r1 = r27;
        goto L19
    L13:
        r8 = r25;
        goto L15
    L9:
        r6 = r23;
        goto L11
    L5:
        r4 = r21;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull z r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        boolean r7 = true;
    L45:
        if (r7 == false) goto L48;
        r10.I(r11, 4, r9.e);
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
        boolean r3 = true;
    L63:
        if (r3 == false) goto L66;
        r10.I(r11, 6, r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r4 = true;
    L72:
        if (r4 == false) goto L75;
        r10.y(r11, 7, r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r10.h0(r11, 8, new kotlinx.serialization.internal.f(ImProto.b.a.a), r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r10.h0(r11, 9, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r9.j);
    L93:
        if (r10.E(r11, 10) == false) goto L96;
    L94:
        boolean r14 = true;
    L99:
        if (r14 == false) goto L102;
        r10.B(r11, 10, r9.k);
    L102:
        if (r10.E(r11, 11) == false) goto L105;
    L103:
        boolean r15 = true;
    L108:
        if (r15 == false) goto L111;
        r10.C(r11, 11, r9.l);
    L111:
        if (r10.E(r11, 12) == false) goto L114;
    L112:
        boolean r16 = true;
    L117:
        if (r16 == false) goto L120;
        r10.B(r11, 12, r9.m);
    L120:
        if (r10.E(r11, 13) == false) goto L123;
    L121:
        r0 = true;
    L125:
        if (r0 == false) goto L128;
        r10.C(r11, 13, r9.n);
        return;
    L128:
        return;
    L123:
        if (Intrinsics.c(r9.n, "") == true) goto L125;
    L114:
        if (r9.m == true) goto L112;
        r16 = false;
        goto L117
    L105:
        if (Intrinsics.c(r9.l, "") == false) goto L103;
        r15 = false;
        goto L108
    L96:
        if (r9.k == true) goto L94;
        r14 = false;
        goto L99
    L87:
        if (Intrinsics.c(r9.j, kotlin.collections.r.m()) == false) goto L85;
        r13 = false;
        goto L90
    L78:
        if (Intrinsics.c(r9.i, kotlin.collections.r.m()) == false) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r9.h != 0) goto L67;
        r4 = false;
        goto L72
    L60:
        if (r9.g != 0) goto L58;
        r3 = false;
        goto L63
    L51:
        if (r9.f != 0) goto L49;
        r8 = false;
        goto L54
    L42:
        if (r9.e != 0) goto L40;
        r7 = false;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(z.class)), this);
    }
}
