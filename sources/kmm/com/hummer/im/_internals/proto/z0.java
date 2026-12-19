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
public final class z0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final List<d> d;

    @NotNull
    private final String e;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<z0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.UserProto.BatchGetMaxAcquiredGroupSeqIDRequest", r0, 5);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("requests", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("groupRegion", true);
            r1.r(new ProtoNumber.Impl(5));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public z0 a(@NotNull kotlinx.serialization.encoding.e r18) {
            Intrinsics.checkNotNullParameter(r18, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r18.b(r1);
            Object r3 = null;
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            long r7 = r0.g(r1, 1);
            long r11 = r0.g(r1, 2);
            Object r2 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), null);
            int r4 = 31;
            long r5 = r9;
            long r10 = r11;
            String r12 = r0.k(r1, 4);
        L26:
            r0.c(r1);
            return new z0(r4, r5, r7, r10, (List) r2, r12, null);
        L5:
            String r6 = null;
            long r13 = 0;
            long r14 = 0;
            boolean r16 = true;
            long r15 = 0;
            int r17 = 0;
        L6:
            if (r16 == false) goto L25;
            int r8 = r0.S(r1);
            if (r8 != (-1)) goto L9;
            r16 = false;
            goto L6
        L9:
            if (r8 == 0) goto L21;
            if (r8 == 1) goto L20;
            if (r8 != 2) goto L13;
            r14 = r0.g(r1, 2);
            r17 = r17 | 4;
            goto L6
        L13:
            if (r8 == 3) goto L18;
            if (r8 != 4) goto L17;
            r6 = r0.k(r1, 4);
            r17 = r17 | 16;
            goto L6
        L17:
            throw new UnknownFieldException(r8);
        L18:
            r3 = r0.z(r1, 3, new kotlinx.serialization.internal.f(d.a.a), r3);
            r17 = r17 | 8;
            goto L6
        L20:
            r15 = r0.g(r1, 1);
            r17 = r17 | 2;
            goto L6
        L21:
            r13 = r0.g(r1, 0);
            r17 = r17 | 1;
            goto L6
        L25:
            r4 = r17;
            r7 = r15;
            r5 = r13;
            r10 = r14;
            r12 = r6;
            r2 = r3;
            goto L26
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull z0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            z0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, new kotlinx.serialization.internal.f(d.a.a), z1.a};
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
            b(r1, (z0) r2);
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

        @NotNull
        private String e;

        @Nullable
        private z0 f;

        public b() {
            this.d = kotlin.collections.r.m();
            this.e = "";
        }

        @NotNull
        public final z0 a() {
            z0 r0 = this.f;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new z0(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "groupRegion");
            this.e = r2;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b e(@NotNull List<d> r2) {
            Intrinsics.checkNotNullParameter(r2, "requests");
            this.d = r2;
            return this;
        }

        @NotNull
        public final b f(long r1) {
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
        public final kotlinx.serialization.c<z0> serializer() {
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
        private final int c;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.UserProto.BatchGetMaxAcquiredGroupSeqIDRequest.Request", r0, 3);
                r1.l("groupId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("topic", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("queueId", true);
                r1.r(new ProtoNumber.Impl(3));
                b = r1;
            }

            private a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r19) {
                Intrinsics.checkNotNullParameter(r19, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r19.b(r1);
                if (r0.m() == false) goto L5;
                long r6 = r0.g(r1, 0);
                String r15 = r0.k(r1, 1);
                int r16 = r0.h(r1, 2);
                long r13 = r6;
                int r12 = 7;
            L19:
                r0.c(r1);
                return new d(r12, r13, r15, r16, null);
            L5:
                String r2 = null;
                long r8 = 0;
                int r7 = 0;
                int r9 = 0;
                boolean r10 = true;
            L6:
                if (r10 == false) goto L18;
                int r11 = r0.S(r1);
                if (r11 != (-1)) goto L9;
                r10 = false;
                goto L6
            L9:
                if (r11 != 0) goto L10;
                r8 = r0.g(r1, 0);
                r9 = r9 | 1;
                goto L6
            L10:
                if (r11 != 1) goto L11;
                r2 = r0.k(r1, 1);
                r9 = r9 | 2;
                goto L6
            L11:
                if (r11 != 2) goto L14;
                r7 = r0.h(r1, 2);
                r9 = r9 | 4;
                goto L6
            L14:
                throw new UnknownFieldException(r11);
            L18:
                r15 = r2;
                r16 = r7;
                r12 = r9;
                r13 = r8;
                goto L19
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
                return new kotlinx.serialization.c[]{kotlinx.serialization.internal.z0.a, z1.a, kotlinx.serialization.internal.p0.a};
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
            private int c;

            @Nullable
            private d d;

            public b() {
                this.b = "";
            }

            @NotNull
            public final d a() {
                d r0 = this.d;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return new d(this.a, this.b, this.c);
            }

            @NotNull
            public final b b(long r1) {
                this.a = r1;
                return this;
            }

            @NotNull
            public final b c(int r1) {
                this.c = r1;
                return this;
            }

            @NotNull
            public final b d(@NotNull String r2) {
                Intrinsics.checkNotNullParameter(r2, "topic");
                this.b = r2;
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
            this(0, null, 0, 7, null);
        }

        @Deprecated
        public /* synthetic */ d(int r2, @ProtoNumber(number = 1) long r3, @ProtoNumber(number = 2) String r5, @ProtoNumber(number = 3) int r6, u1 r7) {
            if ((r2 & 0) == 0) goto L6;
            kotlinx.serialization.internal.k1.a(r2, 0, a.a.getDescriptor());
        L6:
            if ((r2 & 1) != 0) goto L8;
            r3 = 0;
        L8:
            this.a = r3;
            if ((r2 & 2) != 0) goto L11;
            this.b = "";
        L13:
            if ((r2 & 4) != 0) goto L15;
            this.c = 0;
            return;
        L15:
            this.c = r6;
            return;
        L11:
            this.b = r5;
            goto L13
        }

        public d(long r2, @NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "topic");
            this.a = r2;
            this.b = r4;
            this.c = r5;
        }

        public /* synthetic */ d(long r1, String r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = "";
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 0;
        L11:
            this(r1, r3, r4);
        }

        @JvmStatic
        public static final void a(@NotNull d r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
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
            r8.C(r9, 1, r7.b);
        L21:
            if (r8.E(r9, 2) == false) goto L24;
        L22:
            r0 = true;
        L26:
            if (r0 == false) goto L29;
            r8.y(r9, 2, r7.c);
            return;
        L29:
            return;
        L24:
            if (r7.c == 0) goto L26;
        L15:
            if (Intrinsics.c(r7.b, "") == false) goto L13;
            r2 = false;
            goto L18
        L6:
            if (r7.a != 0) goto L4;
            r1 = false;
            goto L9
        }
    }

    static {
        Companion = new c(null);
    }

    public z0() {
        this(0, 0, 0, null, null, 31, null);
    }

    @Deprecated
    public /* synthetic */ z0(int r3, @ProtoNumber(number = 1) long r4, @ProtoNumber(number = 2) long r6, @ProtoNumber(number = 3) long r8, @ProtoNumber(number = 4) List r10, @ProtoNumber(number = 5) String r11, u1 r12) {
        if ((r3 & 0) == 0) goto L6;
        kotlinx.serialization.internal.k1.a(r3, 0, a.a.getDescriptor());
    L6:
        if ((r3 & 1) != 0) goto L8;
        this.a = 0;
    L10:
        if ((r3 & 2) != 0) goto L12;
        this.b = 0;
    L14:
        if ((r3 & 4) != 0) goto L16;
        this.c = 0;
    L18:
        if ((r3 & 8) != 0) goto L20;
        this.d = kotlin.collections.r.m();
    L22:
        if ((r3 & 16) != 0) goto L24;
        this.e = "";
        return;
    L24:
        this.e = r11;
        return;
    L20:
        this.d = r10;
        goto L22
    L16:
        this.c = r8;
        goto L18
    L12:
        this.b = r6;
        goto L14
    L8:
        this.a = r4;
        goto L10
    }

    public z0(long r2, long r4, long r6, @NotNull List<d> r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "requests");
        Intrinsics.checkNotNullParameter(r9, "groupRegion");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
    }

    public /* synthetic */ z0(long r9, long r11, long r13, List r15, String r16, int r17, DefaultConstructorMarker r18) {
        long r1 = 0;
        if ((r17 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r17 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r17 & 4) != 0) goto L15;
        r1 = r13;
    L15:
        if ((r17 & 8) == 0) goto L17;
        List r0 = kotlin.collections.r.m();
    L19:
        if ((r17 & 16) == 0) goto L21;
        String r7 = "";
    L22:
        this(r3, r5, r1, r0, r7);
        return;
    L21:
        r7 = r16;
        goto L22
    L17:
        r0 = r15;
        goto L19
    L9:
        r5 = r11;
        goto L11
    L5:
        r3 = r9;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull z0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        r9.C(r10, 4, r8.e);
        return;
    L47:
        return;
    L42:
        if (Intrinsics.c(r8.e, "") == true) goto L44;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(z0.class)), this);
    }
}
