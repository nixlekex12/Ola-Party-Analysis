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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class b {

    @NotNull
    public static final C2774b Companion = null;
    private final int a;

    @NotNull
    private final byte[] b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final boolean f;
    private final int g;
    private final boolean h;
    private final int i;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<b> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatListProto.ChatListMsg", r0, 9);
            r1.l("action", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("timeStamp", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l(RemoteMessageConst.MSGID, true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("markRevoked", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("revokeType", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("markRead", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("attribute", true);
            r1.r(new ProtoNumber.Impl(9));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public b a(@NotNull kotlinx.serialization.encoding.e r29) {
            Intrinsics.checkNotNullParameter(r29, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r29.b(r1);
            int r3 = 7;
            int r4 = 6;
            int r12 = 0;
            if (r0.m() == false) goto L5;
            int r2 = r0.h(r1, 0);
            Object r10 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, null);
            long r11 = r0.g(r1, 2);
            String r6 = r0.k(r1, 3);
            String r8 = r0.k(r1, 4);
            boolean r5 = r0.d0(r1, 5);
            int r7 = r0.h(r1, 6);
            int r14 = r2;
            boolean r22 = r0.d0(r1, 7);
            int r21 = r7;
            boolean r20 = r5;
            String r18 = r6;
            int r23 = r0.h(r1, 8);
            String r19 = r8;
            long r16 = r11;
            int r13 = 511;
        L24:
            r0.c(r1);
            return new b(r13, r14, (byte[]) r10, r16, r18, r19, r20, r21, r22, r23, null);
        L5:
            Object r17 = null;
            String r110 = null;
            String r111 = null;
            long r112 = 0;
            int r9 = 0;
            boolean r15 = false;
            int r113 = 0;
            boolean r114 = false;
            int r115 = 0;
            boolean r24 = true;
        L6:
            if (r24 == false) goto L23;
            int r116 = r0.S(r1);
            switch(r116) {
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
            throw new UnknownFieldException(r116);
        L22:
            r3 = 7;
            r24 = false;
            goto L6
        L11:
            r115 = r0.h(r1, 8);
            r12 = r12 | 256;
            goto L6
        L12:
            r15 = r0.d0(r1, r3);
            r12 = r12 | TJ.FLAG_FORCESSE3;
            goto L6
        L13:
            r113 = r0.h(r1, r4);
            r12 = r12 | 64;
            goto L6
        L14:
            r114 = r0.d0(r1, 5);
            r12 = r12 | 32;
            goto L6
        L15:
            r111 = r0.k(r1, 4);
            r12 = r12 | 16;
            goto L6
        L16:
            r110 = r0.k(r1, 3);
            r12 = r12 | 8;
            goto L6
        L17:
            r112 = r0.g(r1, 2);
            r12 = r12 | 4;
            goto L6
        L18:
            r12 = r12 | 2;
            r17 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, r17);
        L20:
            r3 = 7;
            r4 = 6;
            goto L6
        L19:
            r9 = r0.h(r1, 0);
            r12 = r12 | 1;
            goto L20
        L23:
            r22 = r15;
            r21 = r113;
            r23 = r115;
            r10 = r17;
            r13 = r12;
            boolean r25 = r114;
            r14 = r9;
            long r26 = r112;
            r20 = r25;
            r19 = r111;
            r18 = r110;
            r16 = r26;
            goto L24
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            b.h(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.i r3 = kotlinx.serialization.internal.i.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.k.c, kotlinx.serialization.internal.z0.a, r2, r2, r3, r1, r3, r1};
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
            b(r1, (b) r2);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] typeParametersSerializers() {
            return kotlinx.serialization.internal.g0.a.a(this);
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C2774b {
        private C2774b() {
        }

        public /* synthetic */ C2774b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final kotlinx.serialization.c<b> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new C2774b(null);
    }

    public b() {
        this(0, null, 0, null, null, false, 0, false, 0, 511, null);
    }

    @Deprecated
    public /* synthetic */ b(int r2, @ProtoNumber(number = 1) int r3, @ProtoNumber(number = 2) byte[] r4, @ProtoNumber(number = 3) long r5, @ProtoNumber(number = 4) String r7, @ProtoNumber(number = 5) String r8, @ProtoNumber(number = 6) boolean r9, @ProtoNumber(number = 7) int r10, @ProtoNumber(number = 8) boolean r11, @ProtoNumber(number = 9) int r12, u1 r13) {
        if ((r2 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
    L6:
        if ((r2 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r2 & 2) != 0) goto L12;
        this.b = new byte[0];
    L14:
        if ((r2 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r2 & 8) != 0) goto L20;
        this.d = "";
    L22:
        if ((r2 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r2 & 32) != 0) goto L28;
        this.f = false;
    L30:
        if ((r2 & 64) != 0) goto L32;
        this.g = 0;
    L34:
        if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = false;
    L38:
        if ((r2 & 256) != 0) goto L40;
        this.i = 0;
        return;
    L40:
        this.i = r12;
        return;
    L36:
        this.h = r11;
        goto L38
    L32:
        this.g = r10;
        goto L34
    L28:
        this.f = r9;
        goto L30
    L24:
        this.e = r8;
        goto L26
    L20:
        this.d = r7;
        goto L22
    L16:
        this.c = r5;
        goto L18
    L12:
        this.b = r4;
        goto L14
    L8:
        this.a = r3;
        goto L10
    }

    public b(int r2, @NotNull byte[] r3, long r4, @NotNull String r6, @NotNull String r7, boolean r8, int r9, boolean r10, int r11) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r6, "uuid");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MSGID);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
    }

    public /* synthetic */ b(int r12, byte[] r13, long r14, String r16, String r17, boolean r18, int r19, boolean r20, int r21, int r22, DefaultConstructorMarker r23) {
        int r2 = 0;
        if ((r22 & 1) == 0) goto L5;
        int r1 = 0;
    L7:
        if ((r22 & 2) == 0) goto L9;
        byte[] r3 = new byte[0];
    L11:
        if ((r22 & 4) == 0) goto L13;
        long r4 = 0;
    L14:
        String r7 = "";
        if ((r22 & 8) == 0) goto L17;
        String r6 = "";
    L19:
        if ((r22 & 16) != 0) goto L23;
        r7 = r17;
    L23:
        if ((r22 & 32) == 0) goto L25;
        boolean r8 = false;
    L27:
        if ((r22 & 64) == 0) goto L29;
        int r9 = 0;
    L31:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        boolean r10 = false;
    L35:
        if ((r22 & 256) != 0) goto L38;
        r2 = r21;
    L38:
        this(r1, r3, r4, r6, r7, r8, r9, r10, r2);
        return;
    L33:
        r10 = r20;
        goto L35
    L29:
        r9 = r19;
        goto L31
    L25:
        r8 = r18;
        goto L27
    L17:
        r6 = r16;
        goto L19
    L13:
        r4 = r14;
        goto L14
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    @JvmStatic
    public static final void h(@NotNull b r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
        Intrinsics.checkNotNullParameter(r8, "self");
        Intrinsics.checkNotNullParameter(r9, "output");
        Intrinsics.checkNotNullParameter(r10, "serialDesc");
        boolean r0 = false;
        if (r9.E(r10, 0) == false) goto L6;
    L4:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        r9.y(r10, 0, r8.a);
    L12:
        if (r9.E(r10, 1) == false) goto L15;
    L13:
        boolean r2 = true;
    L18:
        if (r2 == false) goto L21;
        r9.h0(r10, 1, kotlinx.serialization.internal.k.c, r8.b);
    L21:
        if (r9.E(r10, 2) == false) goto L24;
    L22:
        boolean r3 = true;
    L27:
        if (r3 == false) goto L30;
        r9.I(r10, 2, r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        boolean r4 = true;
    L36:
        if (r4 == false) goto L39;
        r9.C(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r9.C(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.B(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.y(r10, 6, r8.g);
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
        if (r8.h == true) goto L67;
        r11 = false;
        goto L72
    L60:
        if (r8.g != 0) goto L58;
        r7 = false;
        goto L63
    L51:
        if (r8.f == true) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, "") == false) goto L40;
        r5 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, "") == false) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r8.c != 0) goto L22;
        r3 = false;
        goto L27
    L15:
        if (Intrinsics.c(r8.b, new byte[0]) == false) goto L13;
        r2 = false;
        goto L18
    L6:
        if (r8.a != 0) goto L4;
        r1 = false;
        goto L9
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.i;
    }

    @NotNull
    public final byte[] c() {
        return this.b;
    }

    public final boolean d() {
        return this.h;
    }

    public final boolean e() {
        return this.f;
    }

    public final int f() {
        return this.g;
    }

    public final long g() {
        return this.c;
    }
}
