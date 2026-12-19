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
public final class t {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;
    private final int e;

    @NotNull
    private final byte[] f;

    @Nullable
    private final ImProto.d g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @NotNull
    private final Map<String, String> j;

    @Nullable
    private final q k;

    @NotNull
    private final String l;

    @NotNull
    private final List<Integer> m;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<t> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.P2PChatRequest", r0, 13);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("toUid", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("msgType", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("osPushMsg", false);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(8));
            r1.l("extension", true);
            r1.r(new ProtoNumber.Impl(9));
            r1.l("extensions", true);
            r1.r(new ProtoNumber.Impl(10));
            r1.l("msgOption", false);
            r1.r(new ProtoNumber.Impl(11));
            r1.l("storeHistory", true);
            r1.r(new ProtoNumber.Impl(12));
            r1.l("tags", true);
            r1.r(new ProtoNumber.Impl(14));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public t a(@NotNull kotlinx.serialization.encoding.e r36) {
            Intrinsics.checkNotNullParameter(r36, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r36.b(r1);
            int r7 = 7;
            if (r0.m() == false) goto L5;
            long r15 = r0.g(r1, 0);
            long r17 = r0.g(r1, 1);
            long r13 = r0.g(r1, 2);
            long r19 = r0.g(r1, 3);
            int r2 = r0.h(r1, 4);
            Object r9 = r0.z(r1, 5, kotlinx.serialization.internal.k.c, null);
            Object r8 = r0.l(r1, 6, ImProto.d.a.a, null);
            String r10 = r0.k(r1, 7);
            String r11 = r0.k(r1, 8);
            z1 r12 = z1.a;
            Object r6 = r0.z(r1, 9, new kotlinx.serialization.internal.t0(r12, r12), null);
            Object r5 = r0.l(r1, 10, q.a.a, null);
            String r4 = r0.k(r1, 11);
            Object r3 = r0.z(r1, 12, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), null);
            String r26 = r4;
            String r22 = r10;
            String r23 = r11;
            long r14 = r15;
            long r30 = r19;
            int r16 = 8191;
            int r110 = r2;
            Object r18 = r9;
            long r111 = r17;
            long r112 = r13;
        L29:
            r0.c(r1);
            return new t(r16, r14, r111, r112, r30, r110, (byte[]) r18, (ImProto.d) r8, r22, r23, (Map) r6, (q) r5, r26, (List) r3, null);
        L5:
            int r20 = 12;
            Object r113 = null;
            Object r114 = null;
            Object r115 = null;
            Object r116 = null;
            r18 = null;
            String r117 = null;
            String r21 = null;
            long r24 = 0;
            long r27 = 0;
            long r28 = 0;
            r30 = 0;
            int r25 = 0;
            boolean r32 = true;
            String r118 = null;
            int r29 = 0;
        L6:
            if (r32 == false) goto L28;
            int r31 = r0.S(r1);
            switch(r31) {
                case -1: goto L27;
                case 0: goto L24;
                case 1: goto L23;
                case 2: goto L22;
                case 3: goto L21;
                case 4: goto L20;
                case 5: goto L19;
                case 6: goto L18;
                case 7: goto L17;
                case 8: goto L15;
                case 9: goto L14;
                case 10: goto L13;
                case 11: goto L12;
                case 12: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r31);
        L27:
            r20 = 12;
            r32 = false;
            goto L6
        L11:
            r114 = r0.z(r1, r20, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r114);
            r25 = r25 | 4096;
        L16:
            r7 = 7;
            goto L6
        L12:
            r21 = r0.k(r1, 11);
            r25 = r25 | 2048;
            goto L16
        L13:
            r113 = r0.l(r1, 10, q.a.a, r113);
            r25 = r25 | Segment.SHARE_MINIMUM;
            goto L16
        L14:
            z1 r33 = z1.a;
            r115 = r0.z(r1, 9, new kotlinx.serialization.internal.t0(r33, r33), r115);
            r25 = r25 | 512;
            goto L16
        L15:
            r117 = r0.k(r1, 8);
            r25 = r25 | 256;
            goto L16
        L17:
            r118 = r0.k(r1, r7);
            r25 = r25 | TJ.FLAG_FORCESSE3;
            goto L6
        L18:
            r116 = r0.l(r1, 6, ImProto.d.a.a, r116);
            r25 = r25 | 64;
        L25:
            r20 = 12;
            goto L6
        L19:
            r18 = r0.z(r1, 5, kotlinx.serialization.internal.k.c, r18);
            r25 = r25 | 32;
            goto L25
        L20:
            r29 = r0.h(r1, 4);
            r25 = r25 | 16;
            goto L25
        L21:
            r30 = r0.g(r1, 3);
            r25 = r25 | 8;
            goto L25
        L22:
            r24 = r0.g(r1, 2);
            r25 = r25 | 4;
            goto L25
        L23:
            r28 = r0.g(r1, 1);
            r25 = r25 | 2;
            goto L25
        L24:
            r27 = r0.g(r1, 0);
            r25 = r25 | 1;
            goto L25
        L28:
            r110 = r29;
            r5 = r113;
            r3 = r114;
            r6 = r115;
            r8 = r116;
            r22 = r118;
            r23 = r117;
            r112 = r24;
            r14 = r27;
            r111 = r28;
            r16 = r25;
            r26 = r21;
            goto L29
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull t r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            t.k(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            kotlinx.serialization.internal.p0 r2 = kotlinx.serialization.internal.p0.a;
            z1 r3 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, kotlinx.serialization.internal.k.c, kotlinx.serialization.builtins.a.t(ImProto.d.a.a), r3, r3, new kotlinx.serialization.internal.t0(r3, r3), kotlinx.serialization.builtins.a.t(q.a.a), r3, new kotlinx.serialization.internal.f(r2)};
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
            b(r1, (t) r2);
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
        private byte[] f;

        @Nullable
        private ImProto.d g;

        @NotNull
        private String h;

        @NotNull
        private String i;

        @NotNull
        private Map<String, String> j;

        @Nullable
        private q k;

        @NotNull
        private String l;

        @NotNull
        private List<Integer> m;

        @Nullable
        private t n;

        public b() {
            this.f = new byte[0];
            this.h = "";
            this.i = "";
            this.j = kotlin.collections.j0.h();
            this.l = "";
            this.m = kotlin.collections.r.m();
        }

        @NotNull
        public final t a() {
            t r1 = this.n;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new t(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.n = (t) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(t.class)), r4);
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b d(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.f = r2;
            return this;
        }

        @NotNull
        public final b e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "extension");
            this.i = r2;
            return this;
        }

        @NotNull
        public final b f(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "extensions");
            this.j = r2;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b h(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b i(@NotNull ImProto.d r2) {
            Intrinsics.checkNotNullParameter(r2, "osPushMsg");
            this.g = r2;
            return this;
        }

        @NotNull
        public final b j(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "storeHistory");
            this.l = r2;
            return this;
        }

        @NotNull
        public final b k(@NotNull List<Integer> r2) {
            Intrinsics.checkNotNullParameter(r2, "tags");
            this.m = r2;
            return this;
        }

        @NotNull
        public final b l(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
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
        public final kotlinx.serialization.c<t> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    @Deprecated
    public /* synthetic */ t(int r8, @ProtoNumber(number = 1) long r9, @ProtoNumber(number = 2) long r11, @ProtoNumber(number = 3) long r13, @ProtoNumber(number = 4) long r15, @ProtoNumber(number = 5) int r17, @ProtoNumber(number = 6) byte[] r18, @ProtoNumber(number = 7) ImProto.d r19, @ProtoNumber(number = 8) String r20, @ProtoNumber(number = 9) String r21, @ProtoNumber(number = 10) Map r22, @ProtoNumber(number = 11) q r23, @ProtoNumber(number = 12) String r24, @ProtoNumber(number = 14) List r25, u1 r26) {
        if (1088 == (r8 & 1088)) goto L6;
        kotlinx.serialization.internal.k1.a(r8, 1088, a.a.getDescriptor());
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
        this.d = 0;
    L22:
        if ((r8 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r8 & 32) != 0) goto L28;
        this.f = new byte[0];
    L29:
        this.g = r19;
        if ((r8 & TJ.FLAG_FORCESSE3) != 0) goto L32;
        this.h = "";
    L34:
        if ((r8 & 256) != 0) goto L36;
        this.i = "";
    L38:
        if ((r8 & 512) != 0) goto L40;
        Map r2 = kotlin.collections.j0.h();
    L41:
        this.j = r2;
        this.k = r23;
        if ((r8 & 2048) != 0) goto L44;
        this.l = "";
    L46:
        if ((r8 & 4096) != 0) goto L48;
        List r1 = kotlin.collections.r.m();
    L49:
        this.m = r1;
        return;
    L48:
        r1 = r25;
        goto L49
    L44:
        this.l = r24;
        goto L46
    L40:
        r2 = r22;
        goto L41
    L36:
        this.i = r21;
        goto L38
    L32:
        this.h = r20;
        goto L34
    L28:
        this.f = r18;
        goto L29
    L24:
        this.e = r17;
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

    public t(long r10, long r12, long r14, long r16, int r18, @NotNull byte[] r19, @Nullable ImProto.d r20, @NotNull String r21, @NotNull String r22, @NotNull Map<String, String> r23, @Nullable q r24, @NotNull String r25, @NotNull List<Integer> r26) {
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r21, "uuid");
        Intrinsics.checkNotNullParameter(r22, "extension");
        Intrinsics.checkNotNullParameter(r23, "extensions");
        Intrinsics.checkNotNullParameter(r25, "storeHistory");
        Intrinsics.checkNotNullParameter(r26, "tags");
        this.a = r10;
        this.b = r12;
        this.c = r14;
        this.d = r16;
        this.e = r18;
        this.f = r19;
        this.g = r20;
        this.h = r21;
        this.i = r22;
        this.j = r23;
        this.k = r24;
        this.l = r25;
        this.m = r26;
    }

    @JvmStatic
    public static final void k(@NotNull t r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        if (r6 == false) goto L56;
        r9.h0(r10, 5, kotlinx.serialization.internal.k.c, r8.f);
    L56:
        r9.N(r10, 6, ImProto.d.a.a, r8.g);
        if (r9.E(r10, 7) == false) goto L60;
    L58:
        boolean r7 = true;
    L63:
        if (r7 == false) goto L66;
        r9.C(r10, 7, r8.h);
    L66:
        if (r9.E(r10, 8) == false) goto L69;
    L67:
        boolean r11 = true;
    L72:
        if (r11 == false) goto L75;
        r9.C(r10, 8, r8.i);
    L75:
        if (r9.E(r10, 9) == false) goto L78;
    L76:
        boolean r12 = true;
    L81:
        if (r12 == false) goto L83;
        z1 r13 = z1.a;
        r9.h0(r10, 9, new kotlinx.serialization.internal.t0(r13, r13), r8.j);
    L83:
        r9.N(r10, 10, q.a.a, r8.k);
        if (r9.E(r10, 11) == false) goto L87;
    L85:
        boolean r14 = true;
    L90:
        if (r14 == false) goto L93;
        r9.C(r10, 11, r8.l);
    L93:
        if (r9.E(r10, 12) == false) goto L96;
    L94:
        r0 = true;
    L98:
        if (r0 == false) goto L101;
        r9.h0(r10, 12, new kotlinx.serialization.internal.f(kotlinx.serialization.internal.p0.a), r8.m);
        return;
    L101:
        return;
    L96:
        if (Intrinsics.c(r8.m, kotlin.collections.r.m()) == true) goto L98;
    L87:
        if (Intrinsics.c(r8.l, "") == false) goto L85;
        r14 = false;
        goto L90
    L78:
        if (Intrinsics.c(r8.j, kotlin.collections.j0.h()) == false) goto L76;
        r12 = false;
        goto L81
    L69:
        if (Intrinsics.c(r8.i, "") == false) goto L67;
        r11 = false;
        goto L72
    L60:
        if (Intrinsics.c(r8.h, "") == false) goto L58;
        r7 = false;
        goto L63
    L51:
        if (Intrinsics.c(r8.f, new byte[0]) == false) goto L49;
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
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.i;
    }

    @NotNull
    public final Map<String, String> c() {
        return this.j;
    }

    public final long d() {
        return this.c;
    }

    public final int e() {
        return this.e;
    }

    @Nullable
    public final ImProto.d f() {
        return this.g;
    }

    @NotNull
    public final List<Integer> g() {
        return this.m;
    }

    public final long h() {
        return this.d;
    }

    @NotNull
    public final String i() {
        return this.h;
    }

    @NotNull
    public final byte[] j() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(t.class)), this);
    }
}
