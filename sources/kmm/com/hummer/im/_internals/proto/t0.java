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
public final class t0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;

    @NotNull
    private final List<String> g;
    private final boolean h;

    @NotNull
    private final String i;
    private final int j;

    @NotNull
    private final String k;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<t0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.PullGroupSysMsgRequest", r0, 11);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("exclusiveStartSeqId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("limit", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("userTags", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("statisDeliveryDelay", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("groupRegion", true);
            r1.r(new ProtoNumber.Impl(11));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public t0 a(@NotNull kotlinx.serialization.encoding.e r36) {
            Intrinsics.checkNotNullParameter(r36, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r36.b(r1);
            int r3 = 10;
            int r14 = 0;
            if (r0.m() == false) goto L5;
            long r15 = r0.g(r1, 0);
            long r16 = r0.g(r1, 1);
            long r18 = r0.g(r1, 2);
            long r20 = r0.g(r1, 3);
            long r10 = r0.g(r1, 4);
            int r2 = r0.h(r1, 5);
            Object r6 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), null);
            boolean r5 = r0.d0(r1, 7);
            String r7 = r0.k(r1, 8);
            int r4 = r0.h(r1, 9);
            int r24 = r2;
            String r29 = r0.k(r1, 10);
            int r28 = r4;
            boolean r26 = r5;
            String r27 = r7;
            long r22 = r10;
            int r13 = 2047;
        L26:
            r0.c(r1);
            return new t0(r13, r15, r16, r18, r20, r22, r24, (List) r6, r26, r27, r28, r29, null);
        L5:
            Object r17 = null;
            String r19 = null;
            String r21 = null;
            long r23 = 0;
            long r25 = 0;
            long r210 = 0;
            long r211 = 0;
            int r8 = 0;
            int r12 = 0;
            boolean r212 = true;
            long r110 = 0;
            boolean r111 = false;
        L6:
            if (r212 == false) goto L25;
            int r11 = r0.S(r1);
            switch(r11) {
                case -1: goto L24;
                case 0: goto L21;
                case 1: goto L20;
                case 2: goto L19;
                case 3: goto L18;
                case 4: goto L17;
                case 5: goto L16;
                case 6: goto L15;
                case 7: goto L14;
                case 8: goto L13;
                case 9: goto L12;
                case 10: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r11);
        L24:
            r3 = 10;
            r212 = false;
            goto L6
        L11:
            r21 = r0.k(r1, r3);
            r14 = r14 | Segment.SHARE_MINIMUM;
            goto L6
        L12:
            r12 = r0.h(r1, 9);
            r14 = r14 | 512;
            goto L6
        L13:
            r19 = r0.k(r1, 8);
            r14 = r14 | 256;
            goto L6
        L14:
            r111 = r0.d0(r1, 7);
            r14 = r14 | TJ.FLAG_FORCESSE3;
            goto L6
        L15:
            r17 = r0.z(r1, 6, new kotlinx.serialization.internal.f(z1.a), r17);
            r14 = r14 | 64;
        L22:
            r3 = 10;
            goto L6
        L16:
            r8 = r0.h(r1, 5);
            r14 = r14 | 32;
            goto L22
        L17:
            r110 = r0.g(r1, 4);
            r14 = r14 | 16;
            goto L22
        L18:
            r211 = r0.g(r1, 3);
            r14 = r14 | 8;
            goto L22
        L19:
            r210 = r0.g(r1, 2);
            r14 = r14 | 4;
            goto L22
        L20:
            r25 = r0.g(r1, 1);
            r14 = r14 | 2;
            goto L22
        L21:
            r23 = r0.g(r1, 0);
            r14 = r14 | 1;
            goto L22
        L25:
            r6 = r17;
            r13 = r14;
            r29 = r21;
            r24 = r8;
            long r33 = r211;
            r28 = r12;
            r27 = r19;
            r18 = r210;
            r26 = r111;
            r15 = r23;
            r20 = r33;
            r22 = r110;
            r16 = r25;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull t0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            t0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            kotlinx.serialization.internal.p0 r2 = kotlinx.serialization.internal.p0.a;
            z1 r3 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r2, new kotlinx.serialization.internal.f(r3), kotlinx.serialization.internal.i.a, r3, r2, r3};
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
            b(r1, (t0) r2);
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
        private long d;
        private long e;
        private int f;

        @NotNull
        private List<String> g;
        private boolean h;

        @NotNull
        private String i;
        private int j;

        @NotNull
        private String k;

        @Nullable
        private t0 l;

        public b() {
            this.g = kotlin.collections.r.m();
            this.i = "";
            this.k = "";
        }

        @NotNull
        public final t0 a() {
            t0 r1 = this.l;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new t0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "groupRegion");
            this.k = r2;
            return this;
        }

        @NotNull
        public final b f(int r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b h(int r1) {
            this.j = r1;
            return this;
        }

        @NotNull
        public final b i(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b j(boolean r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final b k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topic");
            this.i = r2;
            return this;
        }

        @NotNull
        public final b l(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "userTags");
            this.g = r2;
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
        public final kotlinx.serialization.c<t0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public t0() {
        this(0, 0, 0, 0, 0, 0, null, false, null, 0, null, 2047, null);
    }

    @Deprecated
    public /* synthetic */ t0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) long r18, @ProtoNumber(number = 6) int r20, @ProtoNumber(number = 7) List r21, @ProtoNumber(number = 8) boolean r22, @ProtoNumber(number = 9) String r23, @ProtoNumber(number = 10) int r24, @ProtoNumber(number = 11) String r25, u1 r26) {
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
        this.d = 0;
    L22:
        if ((r9 & 16) == 0) goto L25;
        r4 = r18;
    L25:
        this.e = r4;
        if ((r9 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r9 & 64) != 0) goto L32;
        List r2 = kotlin.collections.r.m();
    L33:
        this.g = r2;
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = false;
    L38:
        if ((r9 & 256) != 0) goto L40;
        this.i = "";
    L42:
        if ((r9 & 512) != 0) goto L44;
        this.j = 0;
    L46:
        if ((r9 & Segment.SHARE_MINIMUM) != 0) goto L48;
        this.k = "";
        return;
    L48:
        this.k = r25;
        return;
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
        this.f = r20;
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

    public t0(long r7, long r9, long r11, long r13, long r15, int r17, @NotNull List<String> r18, boolean r19, @NotNull String r20, int r21, @NotNull String r22) {
        Intrinsics.checkNotNullParameter(r18, "userTags");
        Intrinsics.checkNotNullParameter(r20, "topic");
        Intrinsics.checkNotNullParameter(r22, "groupRegion");
        this.a = r7;
        this.b = r9;
        this.c = r11;
        this.d = r13;
        this.e = r15;
        this.f = r17;
        this.g = r18;
        this.h = r19;
        this.i = r20;
        this.j = r21;
        this.k = r22;
    }

    public /* synthetic */ t0(long r18, long r20, long r22, long r24, long r26, int r28, List r29, boolean r30, String r31, int r32, String r33, int r34, DefaultConstructorMarker r35) {
        long r2 = 0;
        if ((r34 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r34 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r34 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r34 & 8) == 0) goto L17;
        long r10 = 0;
    L19:
        if ((r34 & 16) != 0) goto L23;
        r2 = r26;
    L23:
        if ((r34 & 32) == 0) goto L25;
        int r1 = 0;
    L27:
        if ((r34 & 64) == 0) goto L29;
        List r13 = kotlin.collections.r.m();
    L31:
        if ((r34 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r14 = false;
    L34:
        String r16 = "";
        if ((r34 & 256) == 0) goto L37;
        String r15 = "";
    L39:
        if ((r34 & 512) == 0) goto L41;
        int r12 = 0;
    L43:
        if ((r34 & Segment.SHARE_MINIMUM) != 0) goto L46;
        r16 = r33;
    L46:
        this(r4, r6, r8, r10, r2, r1, r13, r14, r15, r12, r16);
        return;
    L41:
        r12 = r32;
        goto L43
    L37:
        r15 = r31;
        goto L39
    L33:
        r14 = r30;
        goto L34
    L29:
        r13 = r29;
        goto L31
    L25:
        r1 = r28;
        goto L27
    L17:
        r10 = r24;
        goto L19
    L13:
        r8 = r22;
        goto L15
    L9:
        r6 = r20;
        goto L11
    L5:
        r4 = r18;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull t0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.I(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.I(r10, 1, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r5 = true;
    L27:
        if (r5 == false) goto L30;
        r9.I(r10, 2, r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        boolean r6 = true;
    L36:
        if (r6 == false) goto L39;
        r9.I(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r3 = true;
    L45:
        if (r3 == false) goto L48;
        r9.I(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r4 = true;
    L54:
        if (r4 == false) goto L57;
        r9.y(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.h0(r10, 6, new kotlinx.serialization.internal.f(z1.a), r8.g);
    L66:
        if (r9.E(r10, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r9.B(r10, 7, r8.h);
    L75:
        if (r9.E(r10, 8) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L84;
        r9.C(r10, 8, r8.i);
    L84:
        if (r9.E(r10, 9) == false) goto L87;
    L85:
        boolean r13 = true;
    L90:
        if (r13 == false) goto L93;
        r9.y(r10, 9, r8.j);
    L93:
        if (r9.E(r10, 10) == false) goto L96;
    L94:
        r0 = true;
    L98:
        if (r0 == false) goto L101;
        r9.C(r10, 10, r8.k);
        return;
    L101:
        return;
    L96:
        if (Intrinsics.c(r8.k, "") == true) goto L98;
    L87:
        if (r8.j != 0) goto L85;
        r13 = false;
        goto L90
    L78:
        if (Intrinsics.c(r8.i, "") == false) goto L76;
        r12 = false;
        goto L81
    L69:
        if (r8.h == true) goto L67;
        r11 = false;
        goto L72
    L60:
        if (Intrinsics.c(r8.g, kotlin.collections.r.m()) == false) goto L58;
        r7 = false;
        goto L63
    L51:
        if (r8.f != 0) goto L49;
        r4 = false;
        goto L54
    L42:
        if (r8.e != 0) goto L40;
        r3 = false;
        goto L45
    L33:
        if (r8.d != 0) goto L31;
        r6 = false;
        goto L36
    L24:
        if (r8.c != 0) goto L22;
        r5 = false;
        goto L27
    L15:
        if (r8.b != 0) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    @NotNull
    public final byte[] a() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(t0.class)), this);
    }
}
