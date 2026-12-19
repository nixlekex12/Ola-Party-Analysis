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
public final class o {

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
    private final int g;

    @NotNull
    private final byte[] h;

    @NotNull
    private final String i;
    private final long j;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<o> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.InsertChatHistoryRequest", r0, 10);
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
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("customTimeStamp", true);
            r1.r(new ProtoNumber.Impl(10));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public o a(@NotNull kotlinx.serialization.encoding.e r34) {
            Intrinsics.checkNotNullParameter(r34, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r34.b(r1);
            int r3 = 9;
            if (r0.m() == false) goto L5;
            long r13 = r0.g(r1, 0);
            long r15 = r0.g(r1, 1);
            String r2 = r0.k(r1, 2);
            long r17 = r0.g(r1, 3);
            String r7 = r0.k(r1, 4);
            long r9 = r0.g(r1, 5);
            int r5 = r0.h(r1, 6);
            Object r4 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, null);
            String r19 = r2;
            int r25 = r5;
            String r27 = r0.k(r1, 8);
            String r22 = r7;
            long r23 = r9;
            long r28 = r0.g(r1, 9);
            long r20 = r17;
            long r18 = r15;
            long r16 = r13;
            int r14 = 1023;
        L24:
            r0.c(r1);
            return new o(r14, r16, r18, r19, r20, r22, r23, r25, (byte[]) r4, r27, r28, null);
        L5:
            long r110 = 0;
            Object r111 = null;
            String r112 = null;
            String r113 = null;
            String r114 = null;
            long r115 = 0;
            long r21 = 0;
            long r24 = 0;
            long r26 = 0;
            int r6 = 0;
            int r11 = 0;
            boolean r29 = true;
        L6:
            if (r29 == false) goto L23;
            int r12 = r0.S(r1);
            switch(r12) {
                case -1: goto L22;
                case 0: goto L21;
                case 1: goto L20;
                case 2: goto L18;
                case 3: goto L17;
                case 4: goto L16;
                case 5: goto L15;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L12;
                case 9: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r12);
        L20:
            r24 = r0.g(r1, 1);
            r6 = r6 | 2;
            goto L6
        L21:
            r21 = r0.g(r1, 0);
            r6 = r6 | 1;
            r3 = 9;
            goto L6
        L22:
            r3 = 9;
            r29 = false;
            goto L6
        L11:
            r115 = r0.g(r1, r3);
            r6 = r6 | 512;
            goto L6
        L12:
            r114 = r0.k(r1, 8);
            r6 = r6 | 256;
            goto L6
        L13:
            r111 = r0.z(r1, 7, kotlinx.serialization.internal.k.c, r111);
            r6 = r6 | TJ.FLAG_FORCESSE3;
            goto L6
        L14:
            r11 = r0.h(r1, 6);
            r6 = r6 | 64;
            goto L6
        L15:
            r110 = r0.g(r1, 5);
            r6 = r6 | 32;
            goto L6
        L16:
            r113 = r0.k(r1, 4);
            r6 = r6 | 16;
            goto L6
        L17:
            r26 = r0.g(r1, 3);
            r6 = r6 | 8;
            goto L6
        L18:
            r112 = r0.k(r1, 2);
            r6 = r6 | 4;
            goto L6
        L23:
            r4 = r111;
            r27 = r114;
            r28 = r115;
            r19 = r112;
            long r31 = r110;
            r14 = r6;
            r16 = r21;
            r20 = r26;
            r25 = r11;
            r22 = r113;
            r18 = r24;
            r23 = r31;
            goto L24
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull o r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            o.h(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r2, r1, r2, r1, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.k.c, r2, r1};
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
            b(r1, (o) r2);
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
        private o a;
        private long b;
        private long c;

        @NotNull
        private String d;
        private long e;

        @NotNull
        private String f;
        private long g;
        private int h;

        @NotNull
        private byte[] i;

        @NotNull
        private String j;
        private long k;

        public b() {
            this.d = "";
            this.f = "";
            this.i = new byte[0];
            this.j = "";
        }

        @NotNull
        public final o a() {
            o r1 = this.a;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new o(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.a = (o) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(o.class)), r4);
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
        public final kotlinx.serialization.c<o> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public o() {
        this(0, 0, null, 0, null, 0, 0, null, null, 0, 1023, null);
    }

    @Deprecated
    public /* synthetic */ o(int r10, @ProtoNumber(number = 1) long r11, @ProtoNumber(number = 2) long r13, @ProtoNumber(number = 3) String r15, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) int r21, @ProtoNumber(number = 8) byte[] r22, @ProtoNumber(number = 9) String r23, @ProtoNumber(number = 10) long r24, u1 r26) {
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
        this.g = 0;
    L34:
        if ((r10 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = new byte[0];
    L38:
        if ((r10 & 256) != 0) goto L40;
        this.i = "";
    L42:
        if ((r10 & 512) != 0) goto L44;
        this.j = 0;
        return;
    L44:
        this.j = r24;
        return;
    L40:
        this.i = r23;
        goto L42
    L36:
        this.h = r22;
        goto L38
    L32:
        this.g = r21;
        goto L34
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

    public o(long r8, long r10, @NotNull String r12, long r13, @NotNull String r15, long r16, int r18, @NotNull byte[] r19, @NotNull String r20, long r21) {
        Intrinsics.checkNotNullParameter(r12, "fromIdType");
        Intrinsics.checkNotNullParameter(r15, "toIdType");
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r20, "uuid");
        this.a = r8;
        this.b = r10;
        this.c = r12;
        this.d = r13;
        this.e = r15;
        this.f = r16;
        this.g = r18;
        this.h = r19;
        this.i = r20;
        this.j = r21;
    }

    public /* synthetic */ o(long r19, long r21, String r23, long r24, String r26, long r27, int r29, byte[] r30, String r31, long r32, int r34, DefaultConstructorMarker r35) {
        if ((r34 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r34 & 2) == 0) goto L9;
        long r6 = 0;
    L10:
        String r8 = "";
        if ((r34 & 4) == 0) goto L13;
        String r1 = "";
    L15:
        if ((r34 & 8) == 0) goto L17;
        long r9 = 0;
    L19:
        if ((r34 & 16) == 0) goto L21;
        String r11 = "";
    L23:
        if ((r34 & 32) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r34 & 64) == 0) goto L29;
        int r14 = 0;
    L31:
        if ((r34 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        byte[] r2 = new byte[0];
    L35:
        if ((r34 & 256) != 0) goto L39;
        r8 = r31;
    L39:
        if ((r34 & 512) == 0) goto L41;
        long r16 = 0;
    L42:
        this(r4, r6, r1, r9, r11, r12, r14, r2, r8, r16);
        return;
    L41:
        r16 = r32;
        goto L42
    L33:
        r2 = r30;
        goto L35
    L29:
        r14 = r29;
        goto L31
    L25:
        r12 = r27;
        goto L27
    L21:
        r11 = r26;
        goto L23
    L17:
        r9 = r24;
        goto L19
    L13:
        r1 = r23;
        goto L15
    L9:
        r6 = r21;
        goto L10
    L5:
        r4 = r19;
        goto L7
    }

    @JvmStatic
    public static final void h(@NotNull o r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        if (r14 == false) goto L84;
        r10.C(r11, 8, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        r0 = true;
    L89:
        if (r0 == false) goto L92;
        r10.I(r11, 9, r9.j);
        return;
    L92:
        return;
    L87:
        if (r9.j == 0) goto L89;
    L78:
        if (Intrinsics.c(r9.i, "") == false) goto L76;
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
        return this.g;
    }

    public final long e() {
        return this.f;
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.i;
    }
}
