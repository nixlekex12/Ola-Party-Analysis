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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@Serializable
public final class l0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @NotNull
    private final String e;
    private final long f;
    private final long g;
    private final int h;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<l0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.CheckGrpSysMsgIntegrityRequest", r0, 8);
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
            r1.l("startSeq", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("endSeq", true);
            r1.r(new ProtoNumber.Impl(7));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(8));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public l0 a(@NotNull kotlinx.serialization.encoding.e r31) {
            Intrinsics.checkNotNullParameter(r31, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r31.b(r1);
            if (r0.m() == false) goto L5;
            long r10 = r0.g(r1, 0);
            long r12 = r0.g(r1, 1);
            long r8 = r0.g(r1, 2);
            long r14 = r0.g(r1, 3);
            String r2 = r0.k(r1, 4);
            long r5 = r0.g(r1, 5);
            long r16 = r0.g(r1, 6);
            String r21 = r2;
            int r26 = r0.h(r1, 7);
            long r22 = r5;
            long r19 = r14;
            long r24 = r16;
            long r17 = r8;
            long r15 = r12;
            int r13 = 255;
            long r18 = r10;
        L22:
            r0.c(r1);
            return new l0(r13, r18, r15, r17, r19, r21, r22, r24, r26, null);
        L5:
            String r3 = null;
            long r110 = 0;
            long r111 = 0;
            long r112 = 0;
            long r113 = 0;
            long r23 = 0;
            long r25 = 0;
            int r11 = 0;
            r13 = 0;
            boolean r27 = true;
        L6:
            if (r27 == false) goto L21;
            int r114 = r0.S(r1);
            switch(r114) {
                case -1: goto L20;
                case 0: goto L19;
                case 1: goto L17;
                case 2: goto L16;
                case 3: goto L15;
                case 4: goto L14;
                case 5: goto L13;
                case 6: goto L12;
                case 7: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r114);
        L19:
            r112 = r0.g(r1, 0);
            r13 = r13 | 1;
            goto L6
        L20:
            r27 = false;
            goto L6
        L11:
            r11 = r0.h(r1, 7);
            r13 = r13 | TJ.FLAG_FORCESSE3;
            goto L6
        L12:
            r25 = r0.g(r1, 6);
            r13 = r13 | 64;
            goto L6
        L13:
            r110 = r0.g(r1, 5);
            r13 = r13 | 32;
            goto L6
        L14:
            r3 = r0.k(r1, 4);
            r13 = r13 | 16;
            goto L6
        L15:
            r23 = r0.g(r1, 3);
            r13 = r13 | 8;
            goto L6
        L16:
            r111 = r0.g(r1, 2);
            r13 = r13 | 4;
            goto L6
        L17:
            r113 = r0.g(r1, 1);
            r13 = r13 | 2;
            goto L6
        L21:
            r26 = r11;
            r24 = r25;
            long r28 = r23;
            r21 = r3;
            r22 = r110;
            r18 = r112;
            r17 = r111;
            r15 = r113;
            r19 = r28;
            goto L22
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull l0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            l0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, z1.a, r1, r1, kotlinx.serialization.internal.p0.a};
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
            b(r1, (l0) r2);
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
        private long g;
        private int h;

        @Nullable
        private l0 i;

        public b() {
            this.e = "";
        }

        @NotNull
        public final l0 a() {
            l0 r1 = this.i;
            if (r1 == null) goto L5;
            return r1;
        L5:
            return new l0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.g = r1;
            return this;
        }

        @NotNull
        public final b d(long r1) {
            this.d = r1;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b f(int r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final b g(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b h(long r1) {
            this.f = r1;
            return this;
        }

        @NotNull
        public final b i(@NotNull String r2) {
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
        public final kotlinx.serialization.c<l0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public l0() {
        this(0, 0, 0, 0, null, 0, 0, 0, 255, null);
    }

    @Deprecated
    public /* synthetic */ l0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) String r18, @ProtoNumber(number = 6) long r19, @ProtoNumber(number = 7) long r21, @ProtoNumber(number = 8) int r23, u1 r24) {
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
        String r2 = "";
    L25:
        this.e = r2;
        if ((r9 & 32) != 0) goto L28;
        this.f = 0;
    L30:
        if ((r9 & 64) == 0) goto L33;
        r4 = r21;
    L33:
        this.g = r4;
        if ((r9 & TJ.FLAG_FORCESSE3) != 0) goto L36;
        this.h = 0;
        return;
    L36:
        this.h = r23;
        return;
    L28:
        this.f = r19;
        goto L30
    L24:
        r2 = r18;
        goto L25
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

    public l0(long r2, long r4, long r6, long r8, @NotNull String r10, long r11, long r13, int r15) {
        Intrinsics.checkNotNullParameter(r10, "topic");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r11;
        this.g = r13;
        this.h = r15;
    }

    public /* synthetic */ l0(long r16, long r18, long r20, long r22, String r24, long r25, long r27, int r29, int r30, DefaultConstructorMarker r31) {
        long r2 = 0;
        if ((r30 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r30 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r30 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r30 & 8) == 0) goto L17;
        long r10 = 0;
    L19:
        if ((r30 & 16) == 0) goto L21;
        String r1 = "";
    L23:
        if ((r30 & 32) == 0) goto L25;
        long r12 = 0;
    L27:
        if ((r30 & 64) != 0) goto L31;
        r2 = r27;
    L31:
        if ((r30 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r0 = 0;
    L34:
        this(r4, r6, r8, r10, r1, r12, r2, r0);
        return;
    L33:
        r0 = r29;
        goto L34
    L25:
        r12 = r25;
        goto L27
    L21:
        r1 = r24;
        goto L23
    L17:
        r10 = r22;
        goto L19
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
    public static final void b(@NotNull l0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.I(r10, 3, r8.d);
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
        r9.I(r10, 5, r8.f);
    L57:
        if (r9.E(r10, 6) == false) goto L60;
    L58:
        boolean r3 = true;
    L63:
        if (r3 == false) goto L66;
        r9.I(r10, 6, r8.g);
    L66:
        if (r9.E(r10, 7) == false) goto L69;
    L67:
        r0 = true;
    L71:
        if (r0 == false) goto L74;
        r9.y(r10, 7, r8.h);
        return;
    L74:
        return;
    L69:
        if (r8.h == 0) goto L71;
    L60:
        if (r8.g != 0) goto L58;
        r3 = false;
        goto L63
    L51:
        if (r8.f != 0) goto L49;
        r11 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, "") == false) goto L40;
        r7 = false;
        goto L45
    L33:
        if (r8.d != 0) goto L31;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(l0.class)), this);
    }
}
