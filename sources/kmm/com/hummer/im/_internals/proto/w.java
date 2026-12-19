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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class w {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;
    private final long f;

    @NotNull
    private final String g;

    @NotNull
    private final Map<String, String> h;
    private final int i;

    @NotNull
    private final List<Integer> j;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<w> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.RevokeP2PChatRequest", r0, 10);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toUid", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("timestamp", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("option", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("tags", true);
            r1.r(new ProtoNumber.Impl(10));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public w a(@NotNull kotlinx.serialization.encoding.e r36) {
            Intrinsics.checkNotNullParameter(r36, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r36.b(r1);
            int r3 = 9;
            int r7 = 3;
            if (r0.m() == false) goto L5;
            long r13 = r0.g(r1, 0);
            long r15 = r0.g(r1, 1);
            long r17 = r0.g(r1, 2);
            long r19 = r0.g(r1, 3);
            String r2 = r0.k(r1, 4);
            long r6 = r0.g(r1, 5);
            String r5 = r0.k(r1, 6);
            z1 r10 = z1.a;
            Object r4 = r0.z(r1, 7, new kotlinx.serialization.internal.t0(r10, r10), null);
            int r8 = r0.h(r1, 8);
            Object r9 = r0.z(r1, 9, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), null);
            String r21 = r2;
            String r24 = r5;
            long r22 = r6;
            int r26 = r8;
            int r12 = 1023;
        L26:
            r0.c(r1);
            return new w(r12, r13, r15, r17, r19, r21, r22, r24, (Map) r4, r26, (List) r9, null);
        L5:
            long r14 = 0;
            Object r16 = null;
            Object r18 = null;
            String r110 = null;
            String r111 = null;
            long r112 = 0;
            long r23 = 0;
            long r25 = 0;
            long r27 = 0;
            int r11 = 0;
            int r113 = 0;
            boolean r28 = true;
        L6:
            if (r28 == false) goto L25;
            int r114 = r0.S(r1);
            switch(r114) {
                case -1: goto L24;
                case 0: goto L22;
                case 1: goto L21;
                case 2: goto L20;
                case 3: goto L18;
                case 4: goto L16;
                case 5: goto L15;
                case 6: goto L14;
                case 7: goto L13;
                case 8: goto L12;
                case 9: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r114);
        L20:
            r25 = r0.g(r1, 2);
            r113 = r113 | 4;
            goto L6
        L21:
            r23 = r0.g(r1, 1);
            r113 = r113 | 2;
        L23:
            r3 = 9;
            goto L6
        L22:
            r112 = r0.g(r1, 0);
            r113 = r113 | 1;
            goto L23
        L24:
            r3 = 9;
            r28 = false;
            goto L6
        L11:
            r16 = r0.z(r1, r3, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r16);
            r113 = r113 | 512;
        L17:
            r7 = 3;
            goto L6
        L12:
            r11 = r0.h(r1, 8);
            r113 = r113 | 256;
            goto L17
        L13:
            z1 r115 = z1.a;
            r18 = r0.z(r1, 7, new kotlinx.serialization.internal.t0(r115, r115), r18);
            r113 = r113 | TJ.FLAG_FORCESSE3;
            goto L17
        L14:
            r111 = r0.k(r1, 6);
            r113 = r113 | 64;
            goto L17
        L15:
            r14 = r0.g(r1, 5);
            r113 = r113 | 32;
            goto L17
        L16:
            r110 = r0.k(r1, 4);
            r113 = r113 | 16;
            goto L17
        L18:
            r27 = r0.g(r1, r7);
            r113 = r113 | 8;
            goto L6
        L25:
            r9 = r16;
            r4 = r18;
            r12 = r113;
            r26 = r11;
            long r31 = r23;
            r21 = r110;
            r24 = r111;
            r22 = r14;
            r13 = r112;
            r15 = r31;
            r17 = r25;
            r19 = r27;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull w r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            w.i(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            kotlinx.serialization.internal.p0 r3 = kotlinx.serialization.internal.p0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, r1, r2, new kotlinx.serialization.internal.t0(r2, r2), r3, new kotlinx.serialization.internal.f(r3)};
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
            b(r1, (w) r2);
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

        @NotNull
        private String e;
        private long f;

        @NotNull
        private String g;

        @NotNull
        private Map<String, String> h;
        private int i;

        @NotNull
        private List<Integer> j;

        @Nullable
        private w k;

        public b() {
            this.e = "";
            this.g = "";
            this.h = kotlin.collections.j0.h();
            this.j = kotlin.collections.r.m();
        }

        @NotNull
        public final w a() {
            w r1 = this.k;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new w(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.k = (w) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(w.class)), r4);
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "extension");
            this.g = r2;
            return this;
        }

        @NotNull
        public final b e(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "extensions");
            this.h = r2;
            return this;
        }

        @NotNull
        public final b f(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b g(int r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final b h(@NotNull List<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "tags");
            this.j = r2;
            return this;
        }

        @NotNull
        public final b i(long r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b j(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b k(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
            this.e = r2;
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
        public final kotlinx.serialization.c<w> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public w() {
        this(0, 0, 0, 0, null, 0, null, null, 0, null, 1023, null);
    }

    @Deprecated
    public /* synthetic */ w(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) String r21, @ProtoNumber(number = 8) Map r22, @ProtoNumber(number = 9) int r23, @ProtoNumber(number = 10) List r24, u1 r25) {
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
        if ((r9 & 16) != 0) goto L24;
        this.e = "";
    L26:
        if ((r9 & 32) == 0) goto L29;
        r4 = r19;
    L29:
        this.f = r4;
        if ((r9 & 64) != 0) goto L32;
        this.g = "";
    L34:
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        Map r2 = kotlin.collections.j0.h();
    L37:
        this.h = r2;
        if ((r9 & 256) != 0) goto L40;
        this.i = 0;
    L42:
        if ((r9 & 512) != 0) goto L44;
        List r1 = kotlin.collections.r.m();
    L45:
        this.j = r1;
        return;
    L44:
        r1 = r24;
        goto L45
    L40:
        this.i = r23;
        goto L42
    L36:
        r2 = r22;
        goto L37
    L32:
        this.g = r21;
        goto L34
    L24:
        this.e = r18;
        goto L26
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

    public w(long r8, long r10, long r12, long r14, @NotNull String r16, long r17, @NotNull String r19, @NotNull Map<String, String> r20, int r21, @NotNull List<Integer> r22) {
        Intrinsics.checkNotNullParameter(r16, "uuid");
        Intrinsics.checkNotNullParameter(r19, "extension");
        Intrinsics.checkNotNullParameter(r20, "extensions");
        Intrinsics.checkNotNullParameter(r22, "tags");
        this.a = r8;
        this.b = r10;
        this.c = r12;
        this.d = r14;
        this.e = r16;
        this.f = r17;
        this.g = r19;
        this.h = r20;
        this.i = r21;
        this.j = r22;
    }

    public /* synthetic */ w(long r16, long r18, long r20, long r22, String r24, long r25, String r27, Map r28, int r29, List r30, int r31, DefaultConstructorMarker r32) {
        long r2 = 0;
        if ((r31 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r31 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r31 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r31 & 8) == 0) goto L17;
        long r10 = 0;
    L18:
        String r12 = "";
        if ((r31 & 16) == 0) goto L21;
        String r1 = "";
    L23:
        if ((r31 & 32) != 0) goto L27;
        r2 = r25;
    L27:
        if ((r31 & 64) != 0) goto L31;
        r12 = r27;
    L31:
        if ((r31 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        Map r13 = kotlin.collections.j0.h();
    L35:
        if ((r31 & 256) == 0) goto L37;
        int r14 = 0;
    L39:
        if ((r31 & 512) == 0) goto L41;
        List r0 = kotlin.collections.r.m();
    L42:
        this(r4, r6, r8, r10, r1, r2, r12, r13, r14, r0);
        return;
    L41:
        r0 = r30;
        goto L42
    L37:
        r14 = r29;
        goto L39
    L33:
        r13 = r28;
        goto L35
    L21:
        r1 = r24;
        goto L23
    L17:
        r10 = r22;
        goto L18
    L13:
        r8 = r20;
        goto L15
    L9:
        r6 = r18;
        goto L11
    L5:
        r4 = r16;
        goto L7
    }

    @JvmStatic
    public static final void i(@NotNull w r9, @NotNull kotlinx.serialization.encoding.d r10, @NotNull kotlinx.serialization.descriptors.f r11) {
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
        boolean r3 = true;
    L54:
        if (r3 == false) goto L57;
        r10.I(r11, 5, r9.f);
    L57:
        if (r10.E(r11, 6) == false) goto L60;
    L58:
        boolean r4 = true;
    L63:
        if (r4 == false) goto L66;
        r10.C(r11, 6, r9.g);
    L66:
        if (r10.E(r11, 7) == false) goto L69;
    L67:
        boolean r8 = true;
    L72:
        if (r8 == false) goto L75;
        z1 r12 = z1.a;
        r10.h0(r11, 7, new kotlinx.serialization.internal.t0(r12, r12), r9.h);
    L75:
        if (r10.E(r11, 8) == false) goto L78;
    L76:
        boolean r13 = true;
    L81:
        if (r13 == false) goto L84;
        r10.y(r11, 8, r9.i);
    L84:
        if (r10.E(r11, 9) == false) goto L87;
    L85:
        r0 = true;
    L89:
        if (r0 == false) goto L92;
        r10.h0(r11, 9, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r9.j);
        return;
    L92:
        return;
    L87:
        if (Intrinsics.c(r9.j, kotlin.collections.r.m()) == true) goto L89;
    L78:
        if (r9.i != 0) goto L76;
        r13 = false;
        goto L81
    L69:
        if (Intrinsics.c(r9.h, kotlin.collections.j0.h()) == false) goto L67;
        r8 = false;
        goto L72
    L60:
        if (Intrinsics.c(r9.g, "") == false) goto L58;
        r4 = false;
        goto L63
    L51:
        if (r9.f != 0) goto L49;
        r3 = false;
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
    public final String a() {
        return this.g;
    }

    @NotNull
    public final Map<String, String> b() {
        return this.h;
    }

    public final long c() {
        return this.c;
    }

    public final int d() {
        return this.i;
    }

    @NotNull
    public final List<Integer> e() {
        return this.j;
    }

    public final long f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    @NotNull
    public final byte[] h() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(w.class)), this);
    }
}
