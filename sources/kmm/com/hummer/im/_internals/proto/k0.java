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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class k0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final List<d> d;
    private final int e;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<k0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.BatchPullGroupSysMsgResponse", r0, 5);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("results", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(5));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public k0 a(@NotNull kotlinx.serialization.encoding.e r25) {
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
            int r22 = r0.h(r1, 4);
            String r20 = r6;
            long r17 = r8;
            int r16 = 31;
        L24:
            r0.c(r1);
            return new k0(r16, r17, r19, r20, (List) r4, r22, null);
        L5:
            long r12 = 0;
            int r5 = 0;
            int r10 = 0;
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
            r10 = r0.h(r1, 4);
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

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull k0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            k0.e(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.internal.z0.a, r1, z1.a, new kotlinx.serialization.internal.f(d.a.a), r1};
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
            b(r1, (k0) r2);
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
        private int b;

        @NotNull
        private String c;

        @NotNull
        private List<d> d;
        private int e;

        @Nullable
        private k0 f;

        public b() {
            this.c = "";
            this.d = kotlin.collections.r.m();
        }

        @NotNull
        public final k0 a() {
            k0 r0 = this.f;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new k0(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.f = (k0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(k0.class)), r4);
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
        public final kotlinx.serialization.c<k0> serializer() {
            return a.a;
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;
        private final long a;

        @NotNull
        private final String b;

        @NotNull
        private final List<ImProto.c> c;
        private final long d;
        private final boolean e;
        private final int f;

        @Metadata
        @Deprecated
        public static final class a implements kotlinx.serialization.internal.g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.BatchPullGroupSysMsgResponse.Result", r0, 6);
                r1.l("groupId", true);
                r1.r(new ProtoNumber.Impl(1));
                r1.l("topic", true);
                r1.r(new ProtoNumber.Impl(2));
                r1.l("msgs", true);
                r1.r(new ProtoNumber.Impl(3));
                r1.l("maxSeqId", true);
                r1.r(new ProtoNumber.Impl(4));
                r1.l("hasMore", true);
                r1.r(new ProtoNumber.Impl(5));
                r1.l("code", true);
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
                Object r5 = r0.z(r1, 2, new kotlinx.serialization.internal.f(ImProto.c.a.a), null);
                long r7 = r0.g(r1, 3);
                boolean r4 = r0.d0(r1, 4);
                String r14 = r2;
                int r19 = r0.h(r1, 5);
                boolean r18 = r4;
                long r16 = r7;
                long r12 = r9;
                int r11 = 63;
            L21:
                r0.c(r1);
                return new d(r11, r12, r14, (List) r5, r16, r18, r19, null);
            L5:
                long r13 = 0;
                long r15 = 0;
                int r6 = 0;
                int r17 = 0;
                boolean r110 = true;
                String r10 = null;
                Object r111 = null;
                boolean r8 = false;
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
                r6 = r0.h(r1, r3);
                r17 = r17 | 32;
                goto L6
            L12:
                r8 = r0.d0(r1, 4);
                r17 = r17 | 16;
                goto L6
            L13:
                r13 = r0.g(r1, 3);
                r17 = r17 | 8;
                goto L6
            L14:
                r111 = r0.z(r1, 2, new kotlinx.serialization.internal.f(ImProto.c.a.a), r111);
                r17 = r17 | 4;
            L17:
                r3 = 5;
                goto L6
            L15:
                r10 = r0.k(r1, 1);
                r17 = r17 | 2;
                goto L17
            L16:
                r15 = r0.g(r1, 0);
                r17 = r17 | 1;
                goto L17
            L20:
                r19 = r6;
                r18 = r8;
                r5 = r111;
                r11 = r17;
                r14 = r10;
                r12 = r15;
                r16 = r13;
                goto L21
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.g(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
                return new kotlinx.serialization.c[]{r1, z1.a, new kotlinx.serialization.internal.f(ImProto.c.a.a), r1, kotlinx.serialization.internal.i.a, kotlinx.serialization.internal.p0.a};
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
            this(0, null, null, 0, false, 0, 63, null);
        }

        @Deprecated
        public /* synthetic */ d(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) String r7, @ProtoNumber(number = 3) List r8, @ProtoNumber(number = 4) long r9, @ProtoNumber(number = 5) boolean r11, @ProtoNumber(number = 6) int r12, u1 r13) {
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
            this.c = kotlin.collections.r.m();
        L18:
            if ((r4 & 8) != 0) goto L20;
            this.d = 0;
        L22:
            if ((r4 & 16) != 0) goto L24;
            this.e = false;
        L26:
            if ((r4 & 32) != 0) goto L28;
            this.f = 0;
            return;
        L28:
            this.f = r12;
            return;
        L24:
            this.e = r11;
            goto L26
        L20:
            this.d = r9;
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

        public d(long r2, @NotNull String r4, @NotNull List<ImProto.c> r5, long r6, boolean r8, int r9) {
            Intrinsics.checkNotNullParameter(r4, "topic");
            Intrinsics.checkNotNullParameter(r5, "msgs");
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
            this.e = r8;
            this.f = r9;
        }

        public /* synthetic */ d(long r10, String r12, List r13, long r14, boolean r16, int r17, int r18, DefaultConstructorMarker r19) {
            long r1 = 0;
            if ((r18 & 1) == 0) goto L5;
            long r3 = 0;
        L7:
            if ((r18 & 2) == 0) goto L9;
            String r0 = "";
        L11:
            if ((r18 & 4) == 0) goto L13;
            List r5 = kotlin.collections.r.m();
        L15:
            if ((r18 & 8) != 0) goto L18;
            r1 = r14;
        L18:
            int r7 = 0;
            if ((r18 & 16) == 0) goto L21;
            boolean r6 = false;
        L23:
            if ((r18 & 32) != 0) goto L26;
            r7 = r17;
        L26:
            this(r3, r0, r5, r1, r6, r7);
            return;
        L21:
            r6 = r16;
            goto L23
        L13:
            r5 = r13;
            goto L15
        L9:
            r0 = r12;
            goto L11
        L5:
            r3 = r10;
            goto L7
        }

        @JvmStatic
        public static final void g(@NotNull d r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
            boolean r5 = true;
        L27:
            if (r5 == false) goto L30;
            r9.h0(r10, 2, new kotlinx.serialization.internal.f(ImProto.c.a.a), r8.c);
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
            r9.B(r10, 4, r8.e);
        L48:
            if (r9.E(r10, 5) == false) goto L51;
        L49:
            r0 = true;
        L53:
            if (r0 == false) goto L56;
            r9.y(r10, 5, r8.f);
            return;
        L56:
            return;
        L51:
            if (r8.f == 0) goto L53;
        L42:
            if (r8.e == true) goto L40;
            r4 = false;
            goto L45
        L33:
            if (r8.d != 0) goto L31;
            r3 = false;
            goto L36
        L24:
            if (Intrinsics.c(r8.c, kotlin.collections.r.m()) == false) goto L22;
            r5 = false;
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

        public final int a() {
            return this.f;
        }

        public final long b() {
            return this.a;
        }

        public final boolean c() {
            return this.e;
        }

        public final long d() {
            return this.d;
        }

        @NotNull
        public final List<ImProto.c> e() {
            return this.c;
        }

        @NotNull
        public final String f() {
            return this.b;
        }
    }

    static {
        Companion = new c(null);
    }

    public k0() {
        this(0, 0, null, null, 0, 31, null);
    }

    @Deprecated
    public /* synthetic */ k0(int r2, @ProtoNumber(number = 1) long r3, @ProtoNumber(number = 2) int r5, @ProtoNumber(number = 3) String r6, @ProtoNumber(number = 4) List r7, @ProtoNumber(number = 5) int r8, u1 r9) {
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
        this.e = 0;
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

    public k0(long r2, int r4, @NotNull String r5, @NotNull List<d> r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r6, "results");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public /* synthetic */ k0(long r8, int r10, String r11, List r12, int r13, int r14, DefaultConstructorMarker r15) {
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
        int r6 = 0;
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
    public static final void e(@NotNull k0 r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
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
        r8.y(r9, 4, r7.e);
        return;
    L47:
        return;
    L42:
        if (r7.e == 0) goto L44;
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

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    @NotNull
    public final List<d> d() {
        return this.d;
    }
}
