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
public final class x0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final long h;

    @Nullable
    private final ImProto.c i;

    @NotNull
    private final List<String> j;
    private final int k;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<x0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PushProto.IMPushGroupSysMsgRequest", r0, 11);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("seqId", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("region", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("envType", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("envName", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("prevSeqId", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l(RemoteMessageConst.MessageBody.MSG, false);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(11));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public x0 a(@NotNull kotlinx.serialization.encoding.e r35) {
            Intrinsics.checkNotNullParameter(r35, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r35.b(r1);
            if (r0.m() == false) goto L5;
            long r15 = r0.g(r1, 0);
            long r12 = r0.g(r1, 1);
            long r17 = r0.g(r1, 2);
            String r2 = r0.k(r1, 3);
            String r8 = r0.k(r1, 4);
            String r7 = r0.k(r1, 5);
            String r6 = r0.k(r1, 6);
            long r10 = r0.g(r1, 7);
            Object r5 = r0.l(r1, 8, ImProto.c.a.a, null);
            Object r3 = r0.z(r1, 9, new kotlinx.serialization.internal.f(z1.a), null);
            String r20 = r2;
            int r28 = r0.h(r1, 10);
            String r23 = r6;
            String r22 = r7;
            String r21 = r8;
            long r24 = r10;
            long r14 = r15;
            long r18 = r17;
            long r16 = r12;
            int r13 = 2047;
        L26:
            r0.c(r1);
            return new x0(r13, r14, r16, r18, r20, r21, r22, r23, r24, (ImProto.c) r5, (List) r3, r28, null);
        L5:
            int r4 = 10;
            long r19 = 0;
            Object r110 = null;
            Object r111 = null;
            String r112 = null;
            String r25 = null;
            String r26 = null;
            String r27 = null;
            long r113 = 0;
            long r29 = 0;
            long r210 = 0;
            int r9 = 0;
            int r114 = 0;
            boolean r211 = true;
        L6:
            if (r211 == false) goto L25;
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
            r4 = 10;
            r211 = false;
            goto L6
        L11:
            r9 = r0.h(r1, r4);
            r114 = r114 | Segment.SHARE_MINIMUM;
            goto L6
        L12:
            r110 = r0.z(r1, 9, new kotlinx.serialization.internal.f(z1.a), r110);
            r114 = r114 | 512;
        L22:
            r4 = 10;
            goto L6
        L13:
            r111 = r0.l(r1, 8, ImProto.c.a.a, r111);
            r114 = r114 | 256;
            goto L22
        L14:
            r19 = r0.g(r1, 7);
            r114 = r114 | TJ.FLAG_FORCESSE3;
            goto L22
        L15:
            r27 = r0.k(r1, 6);
            r114 = r114 | 64;
            goto L22
        L16:
            r26 = r0.k(r1, 5);
            r114 = r114 | 32;
            goto L22
        L17:
            r25 = r0.k(r1, 4);
            r114 = r114 | 16;
            goto L22
        L18:
            r112 = r0.k(r1, 3);
            r114 = r114 | 8;
            goto L22
        L19:
            r210 = r0.g(r1, 2);
            r114 = r114 | 4;
            goto L22
        L20:
            r113 = r0.g(r1, 1);
            r114 = r114 | 2;
            goto L22
        L21:
            r29 = r0.g(r1, 0);
            r114 = r114 | 1;
            goto L22
        L25:
            r28 = r9;
            r3 = r110;
            r5 = r111;
            r13 = r114;
            r23 = r27;
            r22 = r26;
            r21 = r25;
            r20 = r112;
            r18 = r210;
            r14 = r29;
            r24 = r19;
            r16 = r113;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull x0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            x0.j(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r2, r2, r2, r2, r1, kotlinx.serialization.builtins.a.t(ImProto.c.a.a), new kotlinx.serialization.internal.f(r2), kotlinx.serialization.internal.p0.a};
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
            b(r1, (x0) r2);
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

        @NotNull
        private String e;

        @NotNull
        private String f;

        @NotNull
        private String g;
        private long h;

        @Nullable
        private ImProto.c i;

        @NotNull
        private List<String> j;
        private int k;

        @Nullable
        private x0 l;

        public b() {
            this.d = "";
            this.e = "";
            this.f = "";
            this.g = "";
            this.j = kotlin.collections.r.m();
        }

        @NotNull
        public final x0 a() {
            x0 r1 = this.l;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new x0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.l = (x0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(x0.class)), r4);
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
        public final kotlinx.serialization.c<x0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ x0(int r8, @ProtoNumber(number = 1) long r9, @ProtoNumber(number = 2) long r11, @ProtoNumber(number = 3) long r13, @ProtoNumber(number = 4) String r15, @ProtoNumber(number = 5) String r16, @ProtoNumber(number = 6) String r17, @ProtoNumber(number = 7) String r18, @ProtoNumber(number = 8) long r19, @ProtoNumber(number = 9) ImProto.c r21, @ProtoNumber(number = 10) List r22, @ProtoNumber(number = 11) int r23, u1 r24) {
        if (256 == (r8 & 256)) goto L6;
        kotlinx.serialization.internal.k1.a(r8, 256, a.a.getDescriptor());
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
        this.d = "";
    L22:
        if ((r8 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r8 & 32) != 0) goto L28;
        this.f = "";
    L30:
        if ((r8 & 64) != 0) goto L32;
        this.g = "";
    L34:
        if ((r8 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
    L37:
        this.i = r21;
        if ((r8 & 512) != 0) goto L40;
        List r2 = kotlin.collections.r.m();
    L41:
        this.j = r2;
        if ((r8 & Segment.SHARE_MINIMUM) != 0) goto L44;
        int r1 = 0;
    L45:
        this.k = r1;
        return;
    L44:
        r1 = r23;
        goto L45
    L40:
        r2 = r22;
        goto L41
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

    public x0(long r9, long r11, long r13, @NotNull String r15, @NotNull String r16, @NotNull String r17, @NotNull String r18, long r19, @Nullable ImProto.c r21, @NotNull List<String> r22, int r23) {
        Intrinsics.checkNotNullParameter(r15, "region");
        Intrinsics.checkNotNullParameter(r16, "envType");
        Intrinsics.checkNotNullParameter(r17, "envName");
        Intrinsics.checkNotNullParameter(r18, "topic");
        Intrinsics.checkNotNullParameter(r22, "targetUserTags");
        this.a = r9;
        this.b = r11;
        this.c = r13;
        this.d = r15;
        this.e = r16;
        this.f = r17;
        this.g = r18;
        this.h = r19;
        this.i = r21;
        this.j = r22;
        this.k = r23;
    }

    @JvmStatic
    public static final void j(@NotNull x0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.C(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r7 = true;
    L45:
        if (r7 == false) goto L48;
        r9.C(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r11 = true;
    L54:
        if (r11 == false) goto L57;
        r9.C(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r12 = true;
    L63:
        if (r12 == false) goto L66;
        r9.C(r10, 6, r8.g);
    L66:
        if (r9.E(r10, 7) == false) goto L69;
    L67:
        boolean r3 = true;
    L72:
        if (r3 == false) goto L74;
        r9.I(r10, 7, r8.h);
    L74:
        r9.N(r10, 8, ImProto.c.a.a, r8.i);
        if (r9.E(r10, 9) == false) goto L78;
    L76:
        boolean r4 = true;
    L81:
        if (r4 == false) goto L84;
        r9.h0(r10, 9, new kotlinx.serialization.internal.f(z1.a), r8.j);
    L84:
        if (r9.E(r10, 10) == false) goto L87;
    L85:
        r0 = true;
    L89:
        if (r0 == false) goto L92;
        r9.y(r10, 10, r8.k);
        return;
    L92:
        return;
    L87:
        if (r8.k == 0) goto L89;
    L78:
        if (Intrinsics.c(r8.j, kotlin.collections.r.m()) == false) goto L76;
        r4 = false;
        goto L81
    L69:
        if (r8.h != 0) goto L67;
        r3 = false;
        goto L72
    L60:
        if (Intrinsics.c(r8.g, "") == false) goto L58;
        r12 = false;
        goto L63
    L51:
        if (Intrinsics.c(r8.f, "") == false) goto L49;
        r11 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, "") == false) goto L40;
        r7 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, "") == false) goto L31;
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
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    public final long c() {
        return this.b;
    }

    @Nullable
    public final ImProto.c d() {
        return this.i;
    }

    public final long e() {
        return this.h;
    }

    public final int f() {
        return this.k;
    }

    @NotNull
    public final String g() {
        return this.d;
    }

    public final long h() {
        return this.c;
    }

    @NotNull
    public final String i() {
        return this.g;
    }
}
