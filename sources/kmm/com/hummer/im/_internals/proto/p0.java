package kmm.com.hummer.im._internals.proto;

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
public final class p0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;
    private final int f;

    @NotNull
    private final String g;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<p0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.GetGrpSysMaxSeqIdRequest", r0, 7);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("groupRegion", true);
            r1.r(new ProtoNumber.Impl(7));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public p0 a(@NotNull kotlinx.serialization.encoding.e r33) {
            Intrinsics.checkNotNullParameter(r33, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r33.b(r1);
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            long r11 = r0.g(r1, 1);
            long r7 = r0.g(r1, 2);
            long r13 = r0.g(r1, 3);
            String r2 = r0.k(r1, 4);
            int r4 = r0.h(r1, 5);
            String r20 = r2;
            String r22 = r0.k(r1, 6);
            int r21 = r4;
            long r16 = r7;
            long r18 = r13;
            long r14 = r11;
            int r12 = 127;
            long r15 = r9;
        L21:
            r0.c(r1);
            return new p0(r12, r15, r14, r16, r18, r20, r21, r22, null);
        L5:
            String r3 = null;
            long r17 = 0;
            long r19 = 0;
            long r110 = 0;
            long r111 = 0;
            int r112 = 0;
            int r113 = 0;
            boolean r23 = true;
            String r10 = null;
        L6:
            if (r23 == false) goto L20;
            int r24 = r0.S(r1);
            switch(r24) {
                case -1: goto L19;
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r24);
        L18:
            r19 = r0.g(r1, 0);
            r113 = r113 | 1;
            goto L6
        L19:
            r23 = false;
            goto L6
        L11:
            r10 = r0.k(r1, 6);
            r113 = r113 | 64;
            goto L6
        L12:
            r112 = r0.h(r1, 5);
            r113 = r113 | 32;
            goto L6
        L13:
            r3 = r0.k(r1, 4);
            r113 = r113 | 16;
            goto L6
        L14:
            r111 = r0.g(r1, 3);
            r113 = r113 | 8;
            goto L6
        L15:
            r17 = r0.g(r1, 2);
            r113 = r113 | 4;
            goto L6
        L16:
            r110 = r0.g(r1, 1);
            r113 = r113 | 2;
            goto L6
        L20:
            r22 = r10;
            r21 = r112;
            r12 = r113;
            r20 = r3;
            r18 = r111;
            r14 = r110;
            r16 = r17;
            r15 = r19;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull p0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            p0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, r2, kotlinx.serialization.internal.p0.a, r2};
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
            b(r1, (p0) r2);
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
        private int f;

        @NotNull
        private String g;

        @Nullable
        private p0 h;

        public b() {
            this.e = "";
            this.g = "";
        }

        @NotNull
        public final p0 a() {
            p0 r0 = this.h;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new p0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "groupRegion");
            this.g = r2;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b f(int r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b h(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topic");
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
        public final kotlinx.serialization.c<p0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public p0() {
        this(0, 0, 0, 0, null, 0, null, 127, null);
    }

    @Deprecated
    public /* synthetic */ p0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) int r19, @ProtoNumber(number = 7) String r20, u1 r21) {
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
        this.f = 0;
    L30:
        if ((r9 & 64) != 0) goto L32;
        this.g = "";
        return;
    L32:
        this.g = r20;
        return;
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

    public p0(long r2, long r4, long r6, long r8, @NotNull String r10, int r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r10, "topic");
        Intrinsics.checkNotNullParameter(r12, "groupRegion");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r11;
        this.g = r12;
    }

    public /* synthetic */ p0(long r13, long r15, long r17, long r19, String r21, int r22, String r23, int r24, DefaultConstructorMarker r25) {
        long r1 = 0;
        if ((r24 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r24 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r24 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r24 & 8) != 0) goto L18;
        r1 = r19;
    L18:
        String r9 = "";
        if ((r24 & 16) == 0) goto L21;
        String r0 = "";
    L23:
        if ((r24 & 32) == 0) goto L25;
        int r10 = 0;
    L27:
        if ((r24 & 64) != 0) goto L30;
        r9 = r23;
    L30:
        this(r3, r5, r7, r1, r0, r10, r9);
        return;
    L25:
        r10 = r22;
        goto L27
    L21:
        r0 = r21;
        goto L23
    L13:
        r7 = r17;
        goto L15
    L9:
        r5 = r15;
        goto L11
    L5:
        r3 = r13;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull p0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.y(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        r0 = true;
    L62:
        if (r0 == false) goto L65;
        r9.C(r10, 6, r8.g);
        return;
    L65:
        return;
    L60:
        if (Intrinsics.c(r8.g, "") == true) goto L62;
    L51:
        if (r8.f != 0) goto L49;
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
    public final byte[] a() {
        kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(p0.class)), this);
    }
}
