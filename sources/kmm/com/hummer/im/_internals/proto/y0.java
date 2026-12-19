package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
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
public final class y0 {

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

    @NotNull
    private final String g;

    @NotNull
    private final String h;
    private final int i;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<y0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PushProto.IMPushMsgRequest", r0, 9);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("uid", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("seqId", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("region", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("envType", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("envName", true);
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
        public y0 a(@NotNull kotlinx.serialization.encoding.e r32) {
            Intrinsics.checkNotNullParameter(r32, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r32.b(r1);
            int r3 = 7;
            int r11 = 0;
            if (r0.m() == false) goto L5;
            long r12 = r0.g(r1, 0);
            long r13 = r0.g(r1, 1);
            long r9 = r0.g(r1, 2);
            long r15 = r0.g(r1, 3);
            String r2 = r0.k(r1, 4);
            String r5 = r0.k(r1, 5);
            String r4 = r0.k(r1, 6);
            String r21 = r2;
            String r24 = r0.k(r1, 7);
            String r23 = r4;
            String r22 = r5;
            int r25 = r0.h(r1, 8);
            long r17 = r9;
            long r19 = r15;
            long r16 = r13;
            long r14 = r12;
            int r18 = 511;
        L23:
            r0.c(r1);
            return new y0(r18, r14, r16, r17, r19, r21, r22, r23, r24, r25, null);
        L5:
            String r6 = null;
            String r110 = null;
            long r111 = 0;
            long r112 = 0;
            long r20 = 0;
            long r26 = 0;
            int r113 = 0;
            boolean r27 = true;
            String r114 = null;
            String r115 = null;
        L6:
            if (r27 == false) goto L22;
            int r10 = r0.S(r1);
            switch(r10) {
                case -1: goto L21;
                case 0: goto L20;
                case 1: goto L19;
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
            throw new UnknownFieldException(r10);
        L19:
            r20 = r0.g(r1, 1);
            r11 = r11 | 2;
            goto L6
        L20:
            r112 = r0.g(r1, 0);
            r11 = r11 | 1;
            r3 = 7;
            goto L6
        L21:
            r3 = 7;
            r27 = false;
            goto L6
        L11:
            r113 = r0.h(r1, 8);
            r11 = r11 | 256;
            goto L6
        L12:
            r114 = r0.k(r1, r3);
            r11 = r11 | TJ.FLAG_FORCESSE3;
            goto L6
        L13:
            r115 = r0.k(r1, 6);
            r11 = r11 | 64;
            goto L6
        L14:
            r110 = r0.k(r1, 5);
            r11 = r11 | 32;
            goto L6
        L15:
            r6 = r0.k(r1, 4);
            r11 = r11 | 16;
            goto L6
        L16:
            r26 = r0.g(r1, 3);
            r11 = r11 | 8;
            goto L6
        L17:
            r111 = r0.g(r1, 2);
            r11 = r11 | 4;
            goto L6
        L22:
            r24 = r114;
            r25 = r113;
            r18 = r11;
            r21 = r6;
            long r29 = r26;
            r23 = r115;
            r22 = r110;
            r14 = r112;
            r19 = r29;
            r17 = r111;
            r16 = r20;
            goto L23
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull y0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            y0.g(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, r2, r2, r2, kotlinx.serialization.internal.p0.a};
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
            b(r1, (y0) r2);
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
        private y0 a;
        private long b;
        private long c;
        private long d;
        private long e;

        @NotNull
        private String f;

        @NotNull
        private String g;

        @NotNull
        private String h;

        @NotNull
        private String i;
        private int j;

        public b() {
            this.f = "";
            this.g = "";
            this.h = "";
            this.i = "";
        }

        @NotNull
        public final y0 a() {
            y0 r0 = this.a;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new y0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (y0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(y0.class)), r4);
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
        public final kotlinx.serialization.c<y0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public y0() {
        this(0, 0, 0, 0, null, null, null, null, 0, 511, null);
    }

    @Deprecated
    public /* synthetic */ y0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) String r19, @ProtoNumber(number = 7) String r20, @ProtoNumber(number = 8) String r21, @ProtoNumber(number = 9) int r22, u1 r23) {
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
        this.e = "";
    L26:
        if ((r9 & 32) != 0) goto L28;
        this.f = "";
    L30:
        if ((r9 & 64) != 0) goto L32;
        this.g = "";
    L34:
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = "";
    L38:
        if ((r9 & 256) != 0) goto L40;
        this.i = 0;
        return;
    L40:
        this.i = r22;
        return;
    L36:
        this.h = r21;
        goto L38
    L32:
        this.g = r20;
        goto L34
    L28:
        this.f = r19;
        goto L30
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

    public y0(long r2, long r4, long r6, long r8, @NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, int r14) {
        Intrinsics.checkNotNullParameter(r10, "region");
        Intrinsics.checkNotNullParameter(r11, "envType");
        Intrinsics.checkNotNullParameter(r12, "envName");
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

    public /* synthetic */ y0(long r15, long r17, long r19, long r21, String r23, String r24, String r25, String r26, int r27, int r28, DefaultConstructorMarker r29) {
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
        String r10 = "";
        if ((r28 & 16) == 0) goto L21;
        String r1 = "";
    L23:
        if ((r28 & 32) == 0) goto L25;
        String r11 = "";
    L27:
        if ((r28 & 64) == 0) goto L29;
        String r12 = "";
    L31:
        if ((r28 & TJ.FLAG_FORCESSE3) != 0) goto L35;
        r10 = r26;
    L35:
        if ((r28 & 256) == 0) goto L37;
        int r0 = 0;
    L38:
        this(r4, r6, r8, r2, r1, r11, r12, r10, r0);
        return;
    L37:
        r0 = r27;
        goto L38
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
    public static final void g(@NotNull y0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.C(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.C(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.C(r10, 6, r8.g);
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
        if (Intrinsics.c(r8.g, "") == false) goto L58;
        r7 = false;
        goto L63
    L51:
        if (Intrinsics.c(r8.f, "") == false) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, "") == false) goto L40;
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
    public final String a() {
        return this.g;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    public final int c() {
        return this.i;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    public final long e() {
        return this.c;
    }

    @NotNull
    public final String f() {
        return this.h;
    }
}
