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

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class j0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final List<d> d;
    private final int e;

    @NotNull
    private final String f;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<j0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.BatchPullGroupSysMsgRequest", r0, 6);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("requests", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("groupRegion", true);
            r1.r(new ProtoNumber.Impl(6));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public j0 a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            int r3 = 5;
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            long r11 = r0.g(r1, 1);
            long r7 = r0.g(r1, 2);
            Object r2 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), null);
            int r4 = r0.h(r1, 4);
            String r13 = r0.k(r1, 5);
            long r5 = r9;
            long r10 = r7;
            long r8 = r11;
            int r12 = r4;
            int r6 = 63;
        L21:
            r0.c(r1);
            return new j0(r6, r5, r8, r10, (List) r2, r12, r13, null);
        L5:
            long r14 = 0;
            long r15 = 0;
            long r16 = 0;
            int r17 = 0;
            boolean r18 = true;
            Object r19 = null;
            String r110 = null;
            int r20 = 0;
        L6:
            if (r18 == false) goto L20;
            int r21 = r0.S(r1);
            switch(r21) {
                case -1: goto L19;
                case 0: goto L16;
                case 1: goto L15;
                case 2: goto L14;
                case 3: goto L13;
                case 4: goto L12;
                case 5: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r21);
        L19:
            r3 = 5;
            r18 = false;
            goto L6
        L11:
            r110 = r0.k(r1, r3);
            r20 = r20 | 32;
            goto L6
        L12:
            r17 = r0.h(r1, 4);
            r20 = r20 | 16;
            goto L6
        L13:
            r19 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), r19);
            r20 = r20 | 8;
        L17:
            r3 = 5;
            goto L6
        L14:
            r14 = r0.g(r1, 2);
            r20 = r20 | 4;
            goto L17
        L15:
            r16 = r0.g(r1, 1);
            r20 = r20 | 2;
            goto L17
        L16:
            r15 = r0.g(r1, 0);
            r20 = r20 | 1;
            goto L17
        L20:
            r6 = r20;
            r5 = r15;
            r8 = r16;
            long r111 = r14;
            r12 = r17;
            r2 = r19;
            r13 = r110;
            r10 = r111;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull j0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            j0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, new kotlinx.serialization.internal.f(d.a.a), kotlinx.serialization.internal.p0.a, z1.a};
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
            b(r1, (j0) r2);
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
        private List<d> d;
        private int e;

        @NotNull
        private String f;

        @Nullable
        private j0 g;

        public b() {
            this.d = kotlin.collections.r.m();
            this.f = "";
        }

        @NotNull
        public final j0 a() {
            j0 r0 = this.g;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new j0(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "groupRegion");
            this.f = r2;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b e(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b f(@NotNull List<d> r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            this.d = r2;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.c = r1;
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
        public final kotlinx.serialization.c<j0> serializer() {
            return a.a;
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final c Companion = null;
        private final long a;

        @NotNull
        private final String b;
        private final long c;
        private final int d;

        @NotNull
        private final List<String> e;
        private final boolean f;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.BatchPullGroupSysMsgRequest.Request", r0, 6);
                r1.l("groupId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("topic", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("exclusiveStartSeqId", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("limit", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("userTags", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("statisDeliveryDelay", true);
                r1.r(new ProtoNumber.Impl(6));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r24) {
                Intrinsics.checkNotNullParameter(r24, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r24.b(r1);
                int r3 = 5;
                if (r0.m() == false) goto L5;
                long r9 = r0.g(r1, 0);
                String r2 = r0.k(r1, 1);
                long r7 = r0.g(r1, 2);
                int r4 = r0.h(r1, 3);
                Object r5 = r0.z(r1, 4, new kotlinx.serialization.internal.f(z1.a), null);
                String r14 = r2;
                boolean r19 = r0.d0(r1, 5);
                int r17 = r4;
                long r15 = r7;
                long r12 = r9;
                int r11 = 63;
            L21:
                r0.c(r1);
                return new d(r11, r12, r14, r15, r17, (List) r5, r19, null);
            L5:
                long r13 = 0;
                long r16 = 0;
                boolean r6 = false;
                int r18 = 0;
                boolean r110 = true;
                String r10 = null;
                Object r111 = null;
                int r8 = 0;
            L6:
                if (r110 == false) goto L20;
                int r20 = r0.S(r1);
                switch(r20) {
                    case -1: goto L19;
                    case 0: goto L16;
                    case 1: goto L15;
                    case 2: goto L14;
                    case 3: goto L13;
                    case 4: goto L12;
                    case 5: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r20);
            L19:
                r3 = 5;
                r110 = false;
                goto L6
            L11:
                r6 = r0.d0(r1, r3);
                r18 = r18 | 32;
                goto L6
            L12:
                r111 = r0.z(r1, 4, new kotlinx.serialization.internal.f(z1.a), r111);
                r18 = r18 | 16;
            L17:
                r3 = 5;
                goto L6
            L13:
                r8 = r0.h(r1, 3);
                r18 = r18 | 8;
                goto L17
            L14:
                r13 = r0.g(r1, 2);
                r18 = r18 | 4;
                goto L17
            L15:
                r10 = r0.k(r1, 1);
                r18 = r18 | 2;
                goto L17
            L16:
                r16 = r0.g(r1, 0);
                r18 = r18 | 1;
                goto L17
            L20:
                r19 = r6;
                r17 = r8;
                r5 = r111;
                r11 = r18;
                r14 = r10;
                r12 = r16;
                r15 = r13;
                goto L21
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.a(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
                z1 r2 = z1.a;
                return new kotlinx.serialization.c[]{r1, r2, r1, kotlinx.serialization.internal.p0.a, new kotlinx.serialization.internal.f(r2), kotlinx.serialization.internal.i.a};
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
            private long a;

            @NotNull
            private String b;
            private long c;
            private int d;

            @NotNull
            private List<String> e;
            private boolean f;

            @Nullable
            private d g;

            public b() {
                this.b = "";
                this.e = kotlin.collections.r.m();
            }

            @NotNull
            public final d a() {
                d r0 = this.g;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new d(this.a, this.b, this.c, this.d, this.e, this.f);
            }

            @NotNull
            public final b b(long r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final b c(long r1) {
                this.a = r1;
                return this;
            }

            @NotNull
            public final b d(int r1) {
                this.d = r1;
                return this;
            }

            @NotNull
            public final b e(boolean r1) {
                this.f = r1;
                return this;
            }

            @NotNull
            public final b f(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "topic");
                this.b = r2;
                return this;
            }

            @NotNull
            public final b g(@NotNull List<String> r2) {
                Intrinsics.checkNotNullParameter(r2, "userTags");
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
            public final kotlinx.serialization.c<d> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new c(null);
        }

        public d() {
            this(0, null, 0, 0, null, false, 63, null);
        }

        @Deprecated
        public /* synthetic */ d(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) String r7, @ProtoNumber(number = 3) long r8, @ProtoNumber(number = 4) int r10, @ProtoNumber(number = 5) List r11, @ProtoNumber(number = 6) boolean r12, u1 r13) {
            if ((r4 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r4, 0, a.a.getDescriptor());
        L6:
            if ((r4 & 1) != 0) goto L8;
            this.a = 0;
        L10:
            if ((r4 & 2) != 0) goto L12;
            this.b = "";
        L14:
            if ((r4 & 4) != 0) goto L16;
            this.c = 0;
        L18:
            if ((r4 & 8) != 0) goto L20;
            this.d = 0;
        L22:
            if ((r4 & 16) != 0) goto L24;
            this.e = kotlin.collections.r.m();
        L26:
            if ((r4 & 32) != 0) goto L28;
            this.f = false;
            return;
        L28:
            this.f = r12;
            return;
        L24:
            this.e = r11;
            goto L26
        L20:
            this.d = r10;
            goto L22
        L16:
            this.c = r8;
            goto L18
        L12:
            this.b = r7;
            goto L14
        L8:
            this.a = r5;
            goto L10
        }

        public d(long r2, @NotNull String r4, long r5, int r7, @NotNull List<String> r8, boolean r9) {
            Intrinsics.checkNotNullParameter(r4, "topic");
            Intrinsics.checkNotNullParameter(r8, "userTags");
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r7;
            this.e = r8;
            this.f = r9;
        }

        public /* synthetic */ d(long r10, String r12, long r13, int r15, List r16, boolean r17, int r18, DefaultConstructorMarker r19) {
            long r1 = 0;
            if ((r18 & 1) == 0) goto L5;
            long r3 = 0;
        L7:
            if ((r18 & 2) == 0) goto L9;
            String r0 = "";
        L11:
            if ((r18 & 4) != 0) goto L14;
            r1 = r13;
        L14:
            boolean r6 = false;
            if ((r18 & 8) == 0) goto L17;
            int r5 = 0;
        L19:
            if ((r18 & 16) == 0) goto L21;
            List r7 = kotlin.collections.r.m();
        L23:
            if ((r18 & 32) != 0) goto L26;
            r6 = r17;
        L26:
            this(r3, r0, r1, r5, r7, r6);
            return;
        L21:
            r7 = r16;
            goto L23
        L17:
            r5 = r15;
            goto L19
        L9:
            r0 = r12;
            goto L11
        L5:
            r3 = r10;
            goto L7
        }

        @JvmStatic
        public static final void a(@NotNull d r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
            r9.C(r10, 1, r8.b);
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
            r9.y(r10, 3, r8.d);
        L39:
            if (r9.E(r10, 4) == false) goto L42;
        L40:
            boolean r5 = true;
        L45:
            if (r5 == false) goto L48;
            r9.h0(r10, 4, new kotlinx.serialization.internal.f(z1.a), r8.e);
        L48:
            if (r9.E(r10, 5) == false) goto L51;
        L49:
            r0 = true;
        L53:
            if (r0 == false) goto L56;
            r9.B(r10, 5, r8.f);
            return;
        L56:
            return;
        L51:
            if (r8.f == false) goto L53;
        L42:
            if (Intrinsics.c(r8.e, kotlin.collections.r.m()) == false) goto L40;
            r5 = false;
            goto L45
        L33:
            if (r8.d != 0) goto L31;
            r4 = false;
            goto L36
        L24:
            if (r8.c != 0) goto L22;
            r3 = false;
            goto L27
        L15:
            if (Intrinsics.c(r8.b, "") == false) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r8.a != 0) goto L4;
            r1 = false;
            goto L9
        }
    }

    static {
        Companion = new c(null);
    }

    public j0() {
        this(0, 0, 0, null, 0, null, 63, null);
    }

    @Deprecated
    public /* synthetic */ j0(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) long r7, @ProtoNumber(number = 3) long r9, @ProtoNumber(number = 4) List r11, @ProtoNumber(number = 5) int r12, @ProtoNumber(number = 6) String r13, u1 r14) {
        if ((r4 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r4, 0, a.a.getDescriptor());
    L6:
        if ((r4 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r4 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r4 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r4 & 8) != 0) goto L20;
        this.d = kotlin.collections.r.m();
    L22:
        if ((r4 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r4 & 32) != 0) goto L28;
        this.f = "";
        return;
    L28:
        this.f = r13;
        return;
    L24:
        this.e = r12;
        goto L26
    L20:
        this.d = r11;
        goto L22
    L16:
        this.c = r9;
        goto L18
    L12:
        this.b = r7;
        goto L14
    L8:
        this.a = r5;
        goto L10
    }

    public j0(long r2, long r4, long r6, @NotNull List<d> r8, int r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "requests");
        Intrinsics.checkNotNullParameter(r10, "groupRegion");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
        this.f = r10;
    }

    public /* synthetic */ j0(long r10, long r12, long r14, List r16, int r17, String r18, int r19, DefaultConstructorMarker r20) {
        long r1 = 0;
        if ((r19 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r19 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r19 & 4) != 0) goto L15;
        r1 = r14;
    L15:
        if ((r19 & 8) == 0) goto L17;
        List r0 = kotlin.collections.r.m();
    L19:
        if ((r19 & 16) == 0) goto L21;
        int r7 = 0;
    L23:
        if ((r19 & 32) == 0) goto L25;
        String r8 = "";
    L26:
        this(r3, r5, r1, r0, r7, r8);
        return;
    L25:
        r8 = r18;
        goto L26
    L21:
        r7 = r17;
        goto L23
    L17:
        r0 = r16;
        goto L19
    L9:
        r5 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull j0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.h0(r10, 3, new kotlinx.serialization.internal.f(d.a.a), r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r5 = true;
    L45:
        if (r5 == false) goto L48;
        r9.y(r10, 4, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        r0 = true;
    L53:
        if (r0 == false) goto L56;
        r9.C(r10, 5, r8.f);
        return;
    L56:
        return;
    L51:
        if (Intrinsics.c(r8.f, "") == true) goto L53;
    L42:
        if (r8.e != 0) goto L40;
        r5 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, kotlin.collections.r.m()) == false) goto L31;
        r4 = false;
        goto L36
    L24:
        if (r8.c != 0) goto L22;
        r3 = false;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(j0.class)), this);
    }
}
