package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
public final class ReplyProto {

    @NotNull
    public static final ReplyProto a = null;

    @Metadata
    public static final enum ReplyType extends Enum<ReplyType> {
        private static final /* synthetic */ ReplyType[] $VALUES = null;
        public static final ReplyType kReplyTypeChildren = null;
        public static final ReplyType kReplyTypeDefault = null;
        public static final ReplyType kReplyTypeRoot = null;
        public static final ReplyType kUnKnown = null;

        private static final /* synthetic */ ReplyType[] $values() {
            return new ReplyType[]{kUnKnown, kReplyTypeDefault, kReplyTypeChildren, kReplyTypeRoot};
        }

        static {
            kUnKnown = new ReplyType("kUnKnown", 0);
            kReplyTypeDefault = new ReplyType("kReplyTypeDefault", 1);
            kReplyTypeChildren = new ReplyType("kReplyTypeChildren", 2);
            kReplyTypeRoot = new ReplyType("kReplyTypeRoot", 3);
            $VALUES = $values();
        }

        private ReplyType(String r1, int r2) {
            super(r1, r2);
        }

        public static ReplyType valueOf(String r1) {
            return (ReplyType) Enum.valueOf(ReplyType.class, r1);
        }

        public static ReplyType[] values() {
            return (ReplyType[]) $VALUES.clone();
        }
    }

    @Metadata
    @Serializable
    public static final class a {

        @NotNull
        public static final c Companion = null;
        private final long a;
        private final long b;
        private final long c;

        @NotNull
        private final String d;
        private final long e;

        @Nullable
        private final e f;

        @Nullable
        private final e g;
        private final int h;
        private final int i;
        private final int j;

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.ReplyProto$a$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C2771a implements kotlinx.serialization.internal.g0<a> {

            @NotNull
            public static final C2771a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                C2771a r0 = new C2771a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ReplyProto.ListChatReplyRequest", r0, 10);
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
                r1.l("beginReplyTo", false);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("rootReplyTo", false);
                r1.r(new ProtoNumber.Impl(7));
                r1.l("type", true);
                r1.r(new ProtoNumber.Impl(8));
                r1.l("limit", true);
                r1.r(new ProtoNumber.Impl(9));
                r1.l(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, true);
                r1.r(new ProtoNumber.Impl(10));
                b = r1;
            }

            private C2771a() {
            }

            @NotNull
            public a a(@NotNull kotlinx.serialization.encoding.e r31) {
                Intrinsics.checkNotNullParameter(r31, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r31.b(r1);
                int r3 = 9;
                if (r0.m() == false) goto L5;
                long r13 = r0.g(r1, 0);
                long r15 = r0.g(r1, 1);
                long r17 = r0.g(r1, 2);
                String r2 = r0.k(r1, 3);
                long r9 = r0.g(r1, 4);
                e.a r7 = e.a.a;
                Object r6 = r0.l(r1, 5, r7, null);
                Object r5 = r0.l(r1, 6, r7, null);
                int r4 = r0.h(r1, 7);
                int r8 = r0.h(r1, 8);
                String r19 = r2;
                int r26 = r0.h(r1, 9);
                int r24 = r4;
                int r25 = r8;
                long r20 = r9;
                int r12 = 1023;
            L25:
                r0.c(r1);
                return new a(r12, r13, r15, r17, r19, r20, (e) r6, (e) r5, r24, r25, r26, null);
            L5:
                Object r14 = null;
                Object r16 = null;
                String r18 = null;
                long r110 = 0;
                long r21 = 0;
                long r22 = 0;
                long r27 = 0;
                int r10 = 0;
                int r11 = 0;
                int r111 = 0;
                int r112 = 0;
                boolean r28 = true;
            L6:
                if (r28 == false) goto L24;
                int r113 = r0.S(r1);
                switch(r113) {
                    case -1: goto L23;
                    case 0: goto L21;
                    case 1: goto L20;
                    case 2: goto L19;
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
                throw new UnknownFieldException(r113);
            L19:
                r27 = r0.g(r1, 2);
                r112 = r112 | 4;
                goto L6
            L20:
                r22 = r0.g(r1, 1);
                r112 = r112 | 2;
            L22:
                r3 = 9;
                goto L6
            L21:
                r21 = r0.g(r1, 0);
                r112 = r112 | 1;
                goto L22
            L23:
                r3 = 9;
                r28 = false;
                goto L6
            L11:
                r10 = r0.h(r1, r3);
                r112 = r112 | 512;
                goto L6
            L12:
                r111 = r0.h(r1, 8);
                r112 = r112 | 256;
                goto L6
            L13:
                r11 = r0.h(r1, 7);
                r112 = r112 | TJ.FLAG_FORCESSE3;
                goto L6
            L14:
                r14 = r0.l(r1, 6, e.a.a, r14);
                r112 = r112 | 64;
                goto L6
            L15:
                r16 = r0.l(r1, 5, e.a.a, r16);
                r112 = r112 | 32;
                goto L6
            L16:
                r110 = r0.g(r1, 4);
                r112 = r112 | 16;
                goto L6
            L17:
                r18 = r0.k(r1, 3);
                r112 = r112 | 8;
                goto L6
            L24:
                r26 = r10;
                r5 = r14;
                r6 = r16;
                r12 = r112;
                r19 = r18;
                long r29 = r27;
                r24 = r11;
                r25 = r111;
                r13 = r21;
                r20 = r110;
                r15 = r22;
                r17 = r29;
                goto L25
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                a.b(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
                e.a r2 = e.a.a;
                kotlinx.serialization.internal.p0 r3 = kotlinx.serialization.internal.p0.a;
                return new kotlinx.serialization.c[]{r1, r1, r1, z1.a, r1, kotlinx.serialization.builtins.a.t(r2), kotlinx.serialization.builtins.a.t(r2), r3, r3, r3};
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
                b(r1, (a) r2);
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

            @Nullable
            private e f;

            @Nullable
            private e g;
            private int h;
            private int i;
            private int j;

            @Nullable
            private a k;

            public b() {
                this.d = "";
            }

            @NotNull
            public final a a() {
                a r1 = this.k;
                if (r1 == null) goto L5;
                return r1;
            L5:
                return new a(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            }

            @NotNull
            public final b b(long r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final b c(@Nullable e r1) {
                this.f = r1;
                return this;
            }

            @NotNull
            public final b d(int r1) {
                this.j = r1;
                return this;
            }

            @NotNull
            public final b e(int r1) {
                this.i = r1;
                return this;
            }

            @NotNull
            public final b f(long r1) {
                this.a = r1;
                return this;
            }

            @NotNull
            public final b g(@Nullable e r1) {
                this.g = r1;
                return this;
            }

            @NotNull
            public final b h(long r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final b i(long r1) {
                this.e = r1;
                return this;
            }

            @NotNull
            public final b j(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.d = r2;
                return this;
            }

            @NotNull
            public final b k(int r1) {
                this.h = r1;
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
            public final kotlinx.serialization.c<a> serializer() {
                return C2771a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        @Deprecated
        public /* synthetic */ a(int r8, @ProtoNumber(number = 1) long r9, @ProtoNumber(number = 2) long r11, @ProtoNumber(number = 3) long r13, @ProtoNumber(number = 4) String r15, @ProtoNumber(number = 5) long r16, @ProtoNumber(number = 6) e r18, @ProtoNumber(number = 7) e r19, @ProtoNumber(number = 8) int r20, @ProtoNumber(number = 9) int r21, @ProtoNumber(number = 10) int r22, u1 r23) {
            if (96 == (r8 & 96)) goto L6;
            kotlinx.serialization.internal.k1.a(r8, 96, C2771a.a.getDescriptor());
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
            String r2 = "";
        L21:
            this.d = r2;
            if ((r8 & 16) != 0) goto L24;
            this.e = 0;
        L25:
            this.f = r18;
            this.g = r19;
            if ((r8 & TJ.FLAG_FORCESSE3) != 0) goto L28;
            this.h = 0;
        L30:
            if ((r8 & 256) != 0) goto L32;
            this.i = 0;
        L34:
            if ((r8 & 512) != 0) goto L36;
            this.j = 0;
            return;
        L36:
            this.j = r22;
            return;
        L32:
            this.i = r21;
            goto L34
        L28:
            this.h = r20;
            goto L30
        L24:
            this.e = r16;
            goto L25
        L20:
            r2 = r15;
            goto L21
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

        public a(long r2, long r4, long r6, @NotNull String r8, long r9, @Nullable e r11, @Nullable e r12, int r13, int r14, int r15) {
            Intrinsics.checkNotNullParameter(r8, "toIdType");
            this.a = r2;
            this.b = r4;
            this.c = r6;
            this.d = r8;
            this.e = r9;
            this.f = r11;
            this.g = r12;
            this.h = r13;
            this.i = r14;
            this.j = r15;
        }

        @JvmStatic
        public static final void b(@NotNull a r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
            boolean r3 = true;
        L45:
            if (r3 == false) goto L47;
            r9.I(r10, 4, r8.e);
        L47:
            e.a r4 = e.a.a;
            r9.N(r10, 5, r4, r8.f);
            r9.N(r10, 6, r4, r8.g);
            if (r9.E(r10, 7) == false) goto L51;
        L49:
            boolean r7 = true;
        L54:
            if (r7 == false) goto L57;
            r9.y(r10, 7, r8.h);
        L57:
            if (r9.E(r10, 8) == false) goto L60;
        L58:
            boolean r11 = true;
        L63:
            if (r11 == false) goto L66;
            r9.y(r10, 8, r8.i);
        L66:
            if (r9.E(r10, 9) == false) goto L69;
        L67:
            r0 = true;
        L71:
            if (r0 == false) goto L74;
            r9.y(r10, 9, r8.j);
            return;
        L74:
            return;
        L69:
            if (r8.j == 0) goto L71;
        L60:
            if (r8.i != 0) goto L58;
            r11 = false;
            goto L63
        L51:
            if (r8.h != 0) goto L49;
            r7 = false;
            goto L54
        L42:
            if (r8.e != 0) goto L40;
            r3 = false;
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
        public final byte[] a() {
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(a.class)), this);
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final c Companion = null;
        private final long a;
        private final int b;

        @NotNull
        private final String c;

        @NotNull
        private final List<d> d;
        private final boolean e;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<b> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ReplyProto.ListChatReplyResponse", r0, 5);
                r1.l("logId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("code", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l(RemoteMessageConst.MessageBody.MSG, true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("msgs", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("hasMore", true);
                r1.r(new ProtoNumber.Impl(5));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public b a(@NotNull kotlinx.serialization.encoding.e r25) {
                Intrinsics.checkNotNullParameter(r25, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r25.b(r1);
                String r3 = null;
                if (r0.m() == false) goto L5;
                long r8 = r0.g(r1, 0);
                int r2 = r0.h(r1, 1);
                String r6 = r0.k(r1, 2);
                Object r4 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), null);
                int r19 = r2;
                boolean r22 = r0.d0(r1, 4);
                String r20 = r6;
                long r17 = r8;
                int r16 = 31;
            L24:
                r0.c(r1);
                return new b(r16, r17, r19, r20, (List) r4, r22, null);
            L5:
                long r12 = 0;
                int r5 = 0;
                boolean r10 = false;
                int r11 = 0;
                boolean r14 = true;
                Object r9 = null;
            L6:
                if (r14 == false) goto L23;
                int r15 = r0.S(r1);
                if (r15 != (-1)) goto L9;
                r14 = false;
                goto L6
            L9:
                if (r15 != 0) goto L10;
                r12 = r0.g(r1, 0);
                r11 = r11 | 1;
                goto L6
            L10:
                if (r15 == 1) goto L19;
                if (r15 == 2) goto L18;
                if (r15 == 3) goto L17;
                if (r15 != 4) goto L16;
                r10 = r0.d0(r1, 4);
                r11 = r11 | 16;
                goto L6
            L16:
                throw new UnknownFieldException(r15);
            L17:
                r9 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), r9);
                r11 = r11 | 8;
                goto L6
            L18:
                r3 = r0.k(r1, 2);
                r11 = r11 | 4;
                goto L6
            L19:
                r5 = r0.h(r1, 1);
                r11 = r11 | 2;
                goto L6
            L23:
                r19 = r5;
                r20 = r3;
                r4 = r9;
                r22 = r10;
                r16 = r11;
                r17 = r12;
                goto L24
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                b.e(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{kotlinx.serialization.internal.z0.a, kotlinx.serialization.internal.p0.a, z1.a, new kotlinx.serialization.internal.f(d.a.a), kotlinx.serialization.internal.i.a};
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

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.proto.ReplyProto$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C2772b {
            private long a;
            private int b;

            @NotNull
            private String c;

            @NotNull
            private List<d> d;
            private boolean e;

            @Nullable
            private b f;

            public C2772b() {
                this.c = "";
                this.d = kotlin.collections.r.m();
            }

            @NotNull
            public final b a() {
                b r0 = this.f;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new b(this.a, this.b, this.c, this.d, this.e);
            }

            @NotNull
            public final C2772b b(@NotNull byte[] r4) {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
                kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
                this.f = (b) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(b.class)), r4);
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
            public final C2772b a() {
                return new C2772b();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public b() {
            this(0, 0, null, null, false, 31, null);
        }

        @Deprecated
        public /* synthetic */ b(int r2, @ProtoNumber(number = 1) long r3, @ProtoNumber(number = 2) int r5, @ProtoNumber(number = 3) String r6, @ProtoNumber(number = 4) List r7, @ProtoNumber(number = 5) boolean r8, u1 r9) {
            if ((r2 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            r3 = 0;
        L8:
            this.a = r3;
            if ((r2 & 2) != 0) goto L11;
            this.b = 0;
        L13:
            if ((r2 & 4) != 0) goto L15;
            this.c = "";
        L17:
            if ((r2 & 8) != 0) goto L19;
            this.d = kotlin.collections.r.m();
        L21:
            if ((r2 & 16) != 0) goto L23;
            this.e = false;
            return;
        L23:
            this.e = r8;
            return;
        L19:
            this.d = r7;
            goto L21
        L15:
            this.c = r6;
            goto L17
        L11:
            this.b = r5;
            goto L13
        }

        public b(long r2, int r4, @NotNull String r5, @NotNull List<d> r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r6, "msgs");
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r7;
        }

        public /* synthetic */ b(long r8, int r10, String r11, List r12, boolean r13, int r14, DefaultConstructorMarker r15) {
            if ((r14 & 1) == 0) goto L5;
            r8 = 0;
        L5:
            long r1 = r8;
            if ((r14 & 2) == 0) goto L8;
            int r3 = 0;
        L10:
            if ((r14 & 4) == 0) goto L12;
            r11 = "";
        L12:
            String r4 = r11;
            if ((r14 & 8) == 0) goto L15;
            r12 = kotlin.collections.r.m();
        L15:
            List r5 = r12;
            if ((r14 & 16) == 0) goto L18;
            boolean r6 = false;
        L19:
            this(r1, r3, r4, r5, r6);
            return;
        L18:
            r6 = r13;
            goto L19
        L8:
            r3 = r10;
            goto L10
        }

        @JvmStatic
        public static final void e(@NotNull b r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
            Intrinsics.checkNotNullParameter(r7, "self");
            Intrinsics.checkNotNullParameter(r8, "output");
            Intrinsics.checkNotNullParameter(r9, "serialDesc");
            boolean r0 = false;
            if (r8.E(r9, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r8.I(r9, 0, r7.a);
        L12:
            if (r8.E(r9, 1) == false) goto L15;
        L13:
            boolean r2 = true;
        L18:
            if (r2 == false) goto L21;
            r8.y(r9, 1, r7.b);
        L21:
            if (r8.E(r9, 2) == false) goto L24;
        L22:
            boolean r3 = true;
        L27:
            if (r3 == false) goto L30;
            r8.C(r9, 2, r7.c);
        L30:
            if (r8.E(r9, 3) == false) goto L33;
        L31:
            boolean r4 = true;
        L36:
            if (r4 == false) goto L39;
            r8.h0(r9, 3, new kotlinx.serialization.internal.f(d.a.a), r7.d);
        L39:
            if (r8.E(r9, 4) == false) goto L42;
        L40:
            r0 = true;
        L44:
            if (r0 == false) goto L47;
            r8.B(r9, 4, r7.e);
            return;
        L47:
            return;
        L42:
            if (r7.e == false) goto L44;
        L33:
            if (Intrinsics.c(r7.d, kotlin.collections.r.m()) == false) goto L31;
            r4 = false;
            goto L36
        L24:
            if (Intrinsics.c(r7.c, "") == false) goto L22;
            r3 = false;
            goto L27
        L15:
            if (r7.b != 0) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r7.a != 0) goto L4;
            r1 = false;
            goto L9
        }

        public final int a() {
            return this.b;
        }

        public final boolean b() {
            return this.e;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @NotNull
        public final List<d> d() {
            return this.d;
        }
    }

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;

        @Nullable
        private final e a;

        @Nullable
        private final e b;

        @NotNull
        private final byte[] c;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<c> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ReplyProto.ReplyInfo", r0, 3);
                r1.l("replyTo", false);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("rootReplyTo", false);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("referenceSummary", true);
                r1.r(new ProtoNumber.Impl(3));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public c a(@NotNull kotlinx.serialization.encoding.e r12) {
                Intrinsics.checkNotNullParameter(r12, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r13 = r12.b(r0);
                Object r2 = null;
                if (r13.m() == false) goto L5;
                e.a r1 = e.a.a;
                Object r4 = r13.l(r0, 0, r1, null);
                Object r3 = r13.l(r0, 1, r1, null);
                Object r5 = r13.z(r0, 2, kotlinx.serialization.internal.k.c, null);
                Object r6 = r4;
                int r7 = 7;
            L19:
                r13.c(r0);
                return new c(r7, (e) r6, (e) r3, (byte[]) r5, null);
            L5:
                r3 = null;
                Object r8 = null;
                int r9 = 0;
                boolean r10 = true;
            L6:
                if (r10 == false) goto L18;
                int r11 = r13.S(r0);
                if (r11 != (-1)) goto L9;
                r10 = false;
                goto L6
            L9:
                if (r11 != 0) goto L10;
                r2 = r13.l(r0, 0, e.a.a, r2);
                r9 = r9 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r3 = r13.l(r0, 1, e.a.a, r3);
                r9 = r9 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L14;
                r8 = r13.z(r0, 2, kotlinx.serialization.internal.k.c, r8);
                r9 = r9 | 4;
                goto L6
            L14:
                throw new UnknownFieldException(r11);
            L18:
                r6 = r2;
                r5 = r8;
                r7 = r9;
                goto L19
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                c.d(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                e.a r1 = e.a.a;
                return new kotlinx.serialization.c[]{kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.builtins.a.t(r1), kotlinx.serialization.internal.k.c};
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
                b(r1, (c) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<c> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ c(int r2, @ProtoNumber(number = 1) e r3, @ProtoNumber(number = 2) e r4, @ProtoNumber(number = 3) byte[] r5, u1 r6) {
            if (3 == (r2 & 3)) goto L5;
            kotlinx.serialization.internal.k1.a(r2, 3, a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r4;
            if ((r2 & 4) != 0) goto L8;
            this.c = new byte[0];
            return;
        L8:
            this.c = r5;
        }

        @JvmStatic
        public static final void d(@NotNull c r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull kotlinx.serialization.descriptors.f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            e.a r0 = e.a.a;
            boolean r2 = false;
            r6.N(r7, 0, r0, r5.a);
            r6.N(r7, 1, r0, r5.b);
            if (r6.E(r7, 2) == false) goto L6;
        L4:
            r2 = true;
        L8:
            if (r2 == false) goto L11;
            r6.h0(r7, 2, kotlinx.serialization.internal.k.c, r5.c);
            return;
        L11:
            return;
        L6:
            if (Intrinsics.c(r5.c, new byte[0]) == true) goto L8;
            goto L8
        }

        @NotNull
        public final byte[] a() {
            return this.c;
        }

        @Nullable
        public final e b() {
            return this.a;
        }

        @Nullable
        public final e c() {
            return this.b;
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;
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
        private final int h;
        private final int i;
        private final int j;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ReplyProto.ReplyMsg", r0, 10);
                r1.l("action", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l(RemoteMessageConst.Notification.CONTENT, true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("timeStamp", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("uuid", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("owner", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("markRevoked", true);
                r1.r(new ProtoNumber.Impl(6));
                r1.l("msgType", true);
                r1.r(new ProtoNumber.Impl(7));
                r1.l("replyCount", true);
                r1.r(new ProtoNumber.Impl(8));
                r1.l("replyType", true);
                r1.r(new ProtoNumber.Impl(9));
                r1.l("revokeType", true);
                r1.r(new ProtoNumber.Impl(10));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r28) {
                Intrinsics.checkNotNullParameter(r28, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r28.b(r1);
                int r3 = 9;
                int r4 = 7;
                int r13 = 0;
                if (r0.m() == false) goto L5;
                int r2 = r0.h(r1, 0);
                Object r11 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, null);
                long r12 = r0.g(r1, 2);
                String r7 = r0.k(r1, 3);
                String r9 = r0.k(r1, 4);
                boolean r6 = r0.d0(r1, 5);
                int r5 = r0.h(r1, 6);
                int r8 = r0.h(r1, 7);
                int r10 = r0.h(r1, 8);
                int r15 = r2;
                int r25 = r0.h(r1, 9);
                int r23 = r8;
                int r22 = r5;
                boolean r21 = r6;
                String r19 = r7;
                int r24 = r10;
                String r20 = r9;
                long r17 = r12;
                int r14 = 1023;
            L25:
                r0.c(r1);
                return new d(r14, r15, (byte[]) r11, r17, r19, r20, r21, r22, r23, r24, r25, null);
            L5:
                Object r18 = null;
                r19 = null;
                r20 = null;
                long r26 = 0;
                int r16 = 0;
                int r110 = 0;
                int r111 = 0;
                int r112 = 0;
                boolean r113 = false;
                int r114 = 0;
                boolean r27 = true;
            L6:
                if (r27 == false) goto L24;
                int r115 = r0.S(r1);
                switch(r115) {
                    case -1: goto L23;
                    case 0: goto L20;
                    case 1: goto L19;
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
                throw new UnknownFieldException(r115);
            L23:
                r3 = 9;
                r27 = false;
                goto L6
            L11:
                r110 = r0.h(r1, r3);
                r13 = r13 | 512;
                goto L6
            L12:
                r114 = r0.h(r1, 8);
                r13 = r13 | 256;
                goto L6
            L13:
                r111 = r0.h(r1, r4);
                r13 = r13 | TJ.FLAG_FORCESSE3;
                goto L6
            L14:
                r112 = r0.h(r1, 6);
                r13 = r13 | 64;
                goto L6
            L15:
                r113 = r0.d0(r1, 5);
                r13 = r13 | 32;
                goto L6
            L16:
                r20 = r0.k(r1, 4);
                r13 = r13 | 16;
                goto L6
            L17:
                r19 = r0.k(r1, 3);
                r13 = r13 | 8;
                goto L6
            L18:
                r26 = r0.g(r1, 2);
                r13 = r13 | 4;
                goto L6
            L19:
                r13 = r13 | 2;
                r18 = r0.z(r1, 1, kotlinx.serialization.internal.k.c, r18);
            L21:
                r3 = 9;
                r4 = 7;
                goto L6
            L20:
                r16 = r0.h(r1, 0);
                r13 = r13 | 1;
                goto L21
            L24:
                r25 = r110;
                r23 = r111;
                r24 = r114;
                r17 = r26;
                r11 = r18;
                r14 = r13;
                r22 = r112;
                r21 = r113;
                r15 = r16;
                goto L25
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.h(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
                z1 r2 = z1.a;
                return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.k.c, kotlinx.serialization.internal.z0.a, r2, r2, kotlinx.serialization.internal.i.a, r1, r1, r1, r1};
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
                b(r1, (d) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<d> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        public d() {
            this(0, null, 0, null, null, false, 0, 0, 0, 0, 1023, null);
        }

        @Deprecated
        public /* synthetic */ d(int r2, @ProtoNumber(number = 1) int r3, @ProtoNumber(number = 2) byte[] r4, @ProtoNumber(number = 3) long r5, @ProtoNumber(number = 4) String r7, @ProtoNumber(number = 5) String r8, @ProtoNumber(number = 6) boolean r9, @ProtoNumber(number = 7) int r10, @ProtoNumber(number = 8) int r11, @ProtoNumber(number = 9) int r12, @ProtoNumber(number = 10) int r13, u1 r14) {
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
            this.h = 0;
        L38:
            if ((r2 & 256) != 0) goto L40;
            this.i = 0;
        L42:
            if ((r2 & 512) != 0) goto L44;
            this.j = 0;
            return;
        L44:
            this.j = r13;
            return;
        L40:
            this.i = r12;
            goto L42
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

        public d(int r2, @NotNull byte[] r3, long r4, @NotNull String r6, @NotNull String r7, boolean r8, int r9, int r10, int r11, int r12) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r6, "uuid");
            Intrinsics.checkNotNullParameter(r7, "owner");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
            this.h = r10;
            this.i = r11;
            this.j = r12;
        }

        public /* synthetic */ d(int r13, byte[] r14, long r15, String r17, String r18, boolean r19, int r20, int r21, int r22, int r23, int r24, DefaultConstructorMarker r25) {
            int r2 = 0;
            if ((r24 & 1) == 0) goto L5;
            int r1 = 0;
        L7:
            if ((r24 & 2) == 0) goto L9;
            byte[] r3 = new byte[0];
        L11:
            if ((r24 & 4) == 0) goto L13;
            long r4 = 0;
        L14:
            String r7 = "";
            if ((r24 & 8) == 0) goto L17;
            String r6 = "";
        L19:
            if ((r24 & 16) != 0) goto L23;
            r7 = r18;
        L23:
            if ((r24 & 32) == 0) goto L25;
            boolean r8 = false;
        L27:
            if ((r24 & 64) == 0) goto L29;
            int r9 = 0;
        L31:
            if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
            int r10 = 0;
        L35:
            if ((r24 & 256) == 0) goto L37;
            int r11 = 0;
        L39:
            if ((r24 & 512) != 0) goto L42;
            r2 = r23;
        L42:
            this(r1, r3, r4, r6, r7, r8, r9, r10, r11, r2);
            return;
        L37:
            r11 = r22;
            goto L39
        L33:
            r10 = r21;
            goto L35
        L29:
            r9 = r20;
            goto L31
        L25:
            r8 = r19;
            goto L27
        L17:
            r6 = r17;
            goto L19
        L13:
            r4 = r15;
            goto L14
        L9:
            r3 = r14;
            goto L11
        L5:
            r1 = r13;
            goto L7
        }

        @JvmStatic
        public static final void h(@NotNull d r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
            r9.y(r10, 7, r8.h);
        L75:
            if (r9.E(r10, 8) == false) goto L78;
        L76:
            boolean r12 = true;
        L81:
            if (r12 == false) goto L84;
            r9.y(r10, 8, r8.i);
        L84:
            if (r9.E(r10, 9) == false) goto L87;
        L85:
            r0 = true;
        L89:
            if (r0 == false) goto L92;
            r9.y(r10, 9, r8.j);
            return;
        L92:
            return;
        L87:
            if (r8.j == 0) goto L89;
        L78:
            if (r8.i != 0) goto L76;
            r12 = false;
            goto L81
        L69:
            if (r8.h != 0) goto L67;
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

        @NotNull
        public final byte[] b() {
            return this.b;
        }

        public final boolean c() {
            return this.f;
        }

        public final int d() {
            return this.h;
        }

        public final int e() {
            return this.i;
        }

        public final int f() {
            return this.j;
        }

        public final long g() {
            return this.c;
        }
    }

    @Metadata
    @Serializable
    public static final class e {

        @NotNull
        public static final c Companion = null;

        @NotNull
        private final String a;
        private final long b;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<e> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ReplyProto.ReplyReference", r0, 2);
                r1.l("uuid", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("timeStamp", true);
                r1.r(new ProtoNumber.Impl(2));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public e a(@NotNull kotlinx.serialization.encoding.e r15) {
                Intrinsics.checkNotNullParameter(r15, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r16 = r15.b(r0);
                if (r16.m() == false) goto L5;
                String r1 = r16.k(r0, 0);
                String r10 = r1;
                long r11 = r16.g(r0, 1);
                int r9 = 3;
            L17:
                r16.c(r0);
                return new e(r9, r10, r11, null);
            L5:
                String r2 = null;
                long r4 = 0;
                int r6 = 0;
                boolean r7 = true;
            L6:
                if (r7 == false) goto L16;
                int r8 = r16.S(r0);
                if (r8 != (-1)) goto L9;
                r7 = false;
                goto L6
            L9:
                if (r8 != 0) goto L10;
                r2 = r16.k(r0, 0);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r4 = r16.g(r0, 1);
                r6 = r6 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r8);
            L16:
                r10 = r2;
                r11 = r4;
                r9 = r6;
                goto L17
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                e.c(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{z1.a, kotlinx.serialization.internal.z0.a};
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
                b(r1, (e) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return kotlinx.serialization.internal.g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {

            @NotNull
            private String a;
            private long b;

            @Nullable
            private e c;

            public b() {
                this.a = "";
            }

            @NotNull
            public final e a() {
                e r0 = this.c;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new e(this.a, this.b);
            }

            @NotNull
            public final b b(long r1) {
                this.b = r1;
                return this;
            }

            @NotNull
            public final b c(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "value");
                this.a = r2;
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
            public final kotlinx.serialization.c<e> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public e() {
            this(null, 0, 3, null);
        }

        @Deprecated
        public /* synthetic */ e(int r2, @ProtoNumber(number = 1) String r3, @ProtoNumber(number = 2) long r4, u1 r6) {
            if ((r2 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            r3 = "";
        L8:
            this.a = r3;
            if ((r2 & 2) != 0) goto L11;
            this.b = 0;
            return;
        L11:
            this.b = r4;
        }

        public e(@NotNull String r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ e(String r1, long r2, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = "";
        L6:
            if ((r4 & 2) == 0) goto L8;
            r2 = 0;
        L8:
            this(r1, r2);
        }

        @JvmStatic
        public static final void c(@NotNull e r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
            Intrinsics.checkNotNullParameter(r7, "self");
            Intrinsics.checkNotNullParameter(r8, "output");
            Intrinsics.checkNotNullParameter(r9, "serialDesc");
            boolean r0 = false;
            if (r8.E(r9, 0) == false) goto L6;
        L4:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            r8.C(r9, 0, r7.a);
        L12:
            if (r8.E(r9, 1) == false) goto L15;
        L13:
            r0 = true;
        L17:
            if (r0 == false) goto L20;
            r8.I(r9, 1, r7.b);
            return;
        L20:
            return;
        L15:
            if (r7.b == 0) goto L17;
        L6:
            if (Intrinsics.c(r7.a, "") == false) goto L4;
            r1 = false;
            goto L9
        }

        public final long a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    @Metadata
    public /* synthetic */ class f {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ReplyType.values().length];
            r0[ReplyType.kReplyTypeDefault.ordinal()] = 1;
            r0[ReplyType.kReplyTypeChildren.ordinal()] = 2;
            r0[ReplyType.kReplyTypeRoot.ordinal()] = 3;
            r0[ReplyType.kUnKnown.ordinal()] = 4;
            a = r0;
        }
    }

    static {
        a = new ReplyProto();
    }

    private ReplyProto() {
    }

    @NotNull
    public final ReplyType a(int r2) {
        if (r2 == 0) goto L11;
        if (r2 == 1) goto L14;
        if (r2 == 2) goto L13;
        return ReplyType.kUnKnown;
    L13:
        return ReplyType.kReplyTypeRoot;
    L14:
        return ReplyType.kReplyTypeChildren;
    L11:
        return ReplyType.kReplyTypeDefault;
    }

    public final int b(@NotNull ReplyType r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r4 = f.a[r3.ordinal()];
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L6;
        return 1;
    L6:
        if (r4 != 3) goto L8;
        return 2;
    L8:
        if (r4 != 4) goto L11;
        return -1;
    L11:
        throw new NoWhenBranchMatchedException();
    L13:
        return 0;
    }
}
