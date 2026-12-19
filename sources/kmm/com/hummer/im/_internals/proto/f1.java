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
public final class f1 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;

    @NotNull
    private final String d;
    private final int e;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<f1> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.UserProto.GetMaxAcquiredSeqIDRequest", r0, 5);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("topic", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("queueId", true);
            r1.r(new ProtoNumber.Impl(5));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public f1 a(@NotNull kotlinx.serialization.encoding.e r29) {
            Intrinsics.checkNotNullParameter(r29, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r29.b(r1);
            if (r0.m() == false) goto L5;
            long r8 = r0.g(r1, 0);
            long r6 = r0.g(r1, 1);
            long r10 = r0.g(r1, 2);
            String r25 = r0.k(r1, 3);
            int r26 = r0.h(r1, 4);
            long r21 = r6;
            long r19 = r8;
            long r23 = r10;
            int r18 = 31;
        L25:
            r0.c(r1);
            return new f1(r18, r19, r21, r23, r25, r26, null);
        L5:
            String r2 = null;
            long r11 = 0;
            long r12 = 0;
            long r14 = 0;
            int r9 = 0;
            int r13 = 0;
            boolean r16 = true;
        L6:
            if (r16 == false) goto L24;
            int r7 = r0.S(r1);
            if (r7 != (-1)) goto L9;
            r16 = false;
            goto L6
        L9:
            if (r7 != 0) goto L10;
            r12 = r0.g(r1, 0);
            r13 = r13 | 1;
            goto L6
        L10:
            if (r7 != 1) goto L12;
            r11 = r0.g(r1, 1);
            r13 = r13 | 2;
            goto L6
        L12:
            if (r7 == 2) goto L19;
            if (r7 == 3) goto L18;
            if (r7 != 4) goto L17;
            r9 = r0.h(r1, 4);
            r13 = r13 | 16;
            goto L6
        L17:
            throw new UnknownFieldException(r7);
        L18:
            r2 = r0.k(r1, 3);
            r13 = r13 | 8;
            goto L6
        L19:
            r14 = r0.g(r1, 2);
            r13 = r13 | 4;
            goto L6
        L24:
            r25 = r2;
            r26 = r9;
            r18 = r13;
            r21 = r11;
            r19 = r12;
            r23 = r14;
            goto L25
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull f1 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            f1.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, z1.a, kotlinx.serialization.internal.p0.a};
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
            b(r1, (f1) r2);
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
        private int e;

        @Nullable
        private f1 f;

        public b() {
            this.d = "";
        }

        @NotNull
        public final f1 a() {
            f1 r0 = this.f;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new f1(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final b b(long r1) {
            this.b = r1;
            return this;
        }

        @NotNull
        public final b c(long r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final b d(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final b f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "topic");
            this.d = r2;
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
        public final kotlinx.serialization.c<f1> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public f1() {
        this(0, 0, 0, null, 0, 31, null);
    }

    @Deprecated
    public /* synthetic */ f1(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) long r7, @ProtoNumber(number = 3) long r9, @ProtoNumber(number = 4) String r11, @ProtoNumber(number = 5) int r12, u1 r13) {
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
        this.d = "";
    L22:
        if ((r4 & 16) != 0) goto L24;
        this.e = 0;
        return;
    L24:
        this.e = r12;
        return;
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

    public f1(long r2, long r4, long r6, @NotNull String r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "topic");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r9;
    }

    public /* synthetic */ f1(long r9, long r11, long r13, String r15, int r16, int r17, DefaultConstructorMarker r18) {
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
        String r0 = "";
    L19:
        if ((r17 & 16) == 0) goto L21;
        int r7 = 0;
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
    public static final void b(@NotNull f1 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.C(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        r9.y(r10, 4, r8.e);
        return;
    L47:
        return;
    L42:
        if (r8.e == 0) goto L44;
    L33:
        if (Intrinsics.c(r8.d, "") == false) goto L31;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(f1.class)), this);
    }
}
