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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class v0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final int e;

    @NotNull
    private final List<String> f;
    private final boolean g;

    @NotNull
    private final String h;
    private final int i;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<v0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.PullMsgRequest", r0, 9);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("exclusiveStartSeqId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("limit", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("userTags", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("statisDeliveryDelay", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(9));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public v0 a(@NotNull kotlinx.serialization.encoding.e r29) {
            Intrinsics.checkNotNullParameter(r29, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r29.b(r1);
            int r3 = 7;
            if (r0.m() == false) goto L5;
            long r12 = r0.g(r1, 0);
            long r14 = r0.g(r1, 1);
            long r10 = r0.g(r1, 2);
            long r16 = r0.g(r1, 3);
            int r2 = r0.h(r1, 4);
            Object r5 = r0.z(r1, 5, new kotlinx.serialization.internal.f(z1.a), null);
            boolean r4 = r0.d0(r1, 6);
            int r22 = r2;
            String r25 = r0.k(r1, 7);
            boolean r24 = r4;
            int r26 = r0.h(r1, 8);
            long r18 = r10;
            long r20 = r16;
            long r17 = r14;
            long r15 = r12;
            int r13 = 511;
        L24:
            r0.c(r1);
            return new v0(r13, r15, r17, r18, r20, r22, (List) r5, r24, r25, r26, null);
        L5:
            Object r19 = null;
            long r110 = 0;
            long r111 = 0;
            long r21 = 0;
            long r23 = 0;
            int r6 = 0;
            int r112 = 0;
            int r113 = 0;
            boolean r27 = true;
            String r114 = null;
            boolean r7 = false;
        L6:
            if (r27 == false) goto L23;
            int r11 = r0.S(r1);
            switch(r11) {
                case -1: goto L22;
                case 0: goto L19;
                case 1: goto L18;
                case 2: goto L17;
                case 3: goto L16;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                case 8: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r11);
        L22:
            r27 = false;
            goto L6
        L11:
            r112 = r0.h(r1, 8);
            r113 = r113 | 256;
            goto L6
        L12:
            r114 = r0.k(r1, r3);
            r113 = r113 | TJ.FLAG_FORCESSE3;
            goto L6
        L13:
            r7 = r0.d0(r1, 6);
            r113 = r113 | 64;
            goto L6
        L14:
            r19 = r0.z(r1, 5, new kotlinx.serialization.internal.f(z1.a), r19);
            r113 = r113 | 32;
        L20:
            r3 = 7;
            goto L6
        L15:
            r6 = r0.h(r1, 4);
            r113 = r113 | 16;
            goto L20
        L16:
            r23 = r0.g(r1, 3);
            r113 = r113 | 8;
            goto L20
        L17:
            r110 = r0.g(r1, 2);
            r113 = r113 | 4;
            goto L20
        L18:
            r21 = r0.g(r1, 1);
            r113 = r113 | 2;
            goto L20
        L19:
            r111 = r0.g(r1, 0);
            r113 = r113 | 1;
            goto L20
        L23:
            r24 = r7;
            r5 = r19;
            r26 = r112;
            r25 = r114;
            r13 = r113;
            r15 = r111;
            r18 = r110;
            r17 = r21;
            r20 = r23;
            r22 = r6;
            goto L24
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull v0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            v0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            kotlinx.serialization.internal.p0 r2 = kotlinx.serialization.internal.p0.a;
            z1 r3 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, new kotlinx.serialization.internal.f(r3), kotlinx.serialization.internal.i.a, r3, r2};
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
            b(r1, (v0) r2);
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
        private int e;

        @NotNull
        private List<String> f;
        private boolean g;

        @NotNull
        private String h;
        private int i;

        @Nullable
        private v0 j;

        public b() {
            this.f = kotlin.collections.r.m();
            this.h = "";
        }

        @NotNull
        public final v0 a() {
            v0 r0 = this.j;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new v0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b d(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b f(int r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b h(boolean r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final b i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topic");
            this.h = r2;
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
        public final kotlinx.serialization.c<v0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public v0() {
        this(0, 0, 0, 0, 0, null, false, null, 0, 511, null);
    }

    @Deprecated
    public /* synthetic */ v0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) int r18, @ProtoNumber(number = 6) List r19, @ProtoNumber(number = 7) boolean r20, @ProtoNumber(number = 8) String r21, @ProtoNumber(number = 9) int r22, u1 r23) {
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
        if ((r9 & 8) == 0) goto L21;
        r4 = r16;
    L21:
        this.d = r4;
        if ((r9 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r9 & 32) != 0) goto L28;
        List r2 = kotlin.collections.r.m();
    L29:
        this.f = r2;
        if ((r9 & 64) != 0) goto L32;
        this.g = false;
    L34:
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        String r3 = "";
    L37:
        this.h = r3;
        if ((r9 & 256) != 0) goto L40;
        this.i = 0;
        return;
    L40:
        this.i = r22;
        return;
    L36:
        r3 = r21;
        goto L37
    L32:
        this.g = r20;
        goto L34
    L28:
        r2 = r19;
        goto L29
    L24:
        this.e = r18;
        goto L26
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

    public v0(long r2, long r4, long r6, long r8, int r10, @NotNull List<String> r11, boolean r12, @NotNull String r13, int r14) {
        Intrinsics.checkNotNullParameter(r11, "userTags");
        Intrinsics.checkNotNullParameter(r13, "topic");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r11;
        this.g = r12;
        this.h = r13;
        this.i = r14;
    }

    public /* synthetic */ v0(long r15, long r17, long r19, long r21, int r23, List r24, boolean r25, String r26, int r27, int r28, DefaultConstructorMarker r29) {
        long r2 = 0;
        if ((r28 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r28 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r28 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r28 & 8) != 0) goto L18;
        r2 = r21;
    L18:
        int r10 = 0;
        if ((r28 & 16) == 0) goto L21;
        int r1 = 0;
    L23:
        if ((r28 & 32) == 0) goto L25;
        List r11 = kotlin.collections.r.m();
    L27:
        if ((r28 & 64) == 0) goto L29;
        boolean r12 = false;
    L31:
        if ((r28 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r13 = "";
    L35:
        if ((r28 & 256) != 0) goto L38;
        r10 = r27;
    L38:
        this(r4, r6, r8, r2, r1, r11, r12, r13, r10);
        return;
    L33:
        r13 = r26;
        goto L35
    L29:
        r12 = r25;
        goto L31
    L25:
        r11 = r24;
        goto L27
    L21:
        r1 = r23;
        goto L23
    L13:
        r8 = r19;
        goto L15
    L9:
        r6 = r17;
        goto L11
    L5:
        r4 = r15;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull v0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        boolean r3 = true;
    L36:
        if (r3 == false) goto L39;
        r9.I(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r4 = true;
    L45:
        if (r4 == false) goto L48;
        r9.y(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.h0(r10, 5, new kotlinx.serialization.internal.f(z1.a), r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.B(r10, 6, r8.g);
    L66:
        if (r9.E(r10, 7) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r9.C(r10, 7, r8.h);
    L75:
        if (r9.E(r10, 8) == false) goto L78;
    L76:
        r0 = true;
    L80:
        if (r0 == false) goto L83;
        r9.y(r10, 8, r8.i);
        return;
    L83:
        return;
    L78:
        if (r8.i == 0) goto L80;
    L69:
        if (Intrinsics.c(r8.h, "") == false) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r8.g == true) goto L58;
        r7 = false;
        goto L63
    L51:
        if (Intrinsics.c(r8.f, kotlin.collections.r.m()) == false) goto L49;
        r6 = false;
        goto L54
    L42:
        if (r8.e != 0) goto L40;
        r4 = false;
        goto L45
    L33:
        if (r8.d != 0) goto L31;
        r3 = false;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(v0.class)), this);
    }
}
