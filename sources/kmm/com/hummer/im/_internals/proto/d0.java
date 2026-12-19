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
public final class d0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;

    @NotNull
    private final String c;
    private final long d;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<d0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.MsgProto.GetQueueConfigRequest", r0, 4);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("region", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("selfUid", true);
            r1.r(new ProtoNumber.Impl(4));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public d0 a(@NotNull kotlinx.serialization.encoding.e r26) {
            Intrinsics.checkNotNullParameter(r26, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r26.b(r1);
            if (r0.m() == false) goto L5;
            long r7 = r0.g(r1, 0);
            long r5 = r0.g(r1, 1);
            String r21 = r0.k(r1, 2);
            long r22 = r0.g(r1, 3);
            long r19 = r5;
            long r17 = r7;
            int r16 = 15;
        L22:
            r0.c(r1);
            return new d0(r16, r17, r19, r21, r22, null);
        L5:
            long r8 = 0;
            String r2 = null;
            long r9 = 0;
            long r11 = 0;
            int r13 = 0;
            boolean r14 = true;
        L6:
            if (r14 == false) goto L21;
            int r15 = r0.S(r1);
            if (r15 != (-1)) goto L9;
            r14 = false;
            goto L6
        L9:
            if (r15 != 0) goto L10;
            r11 = r0.g(r1, 0);
            r13 = r13 | 1;
            goto L6
        L10:
            if (r15 == 1) goto L17;
            if (r15 == 2) goto L16;
            if (r15 != 3) goto L15;
            r8 = r0.g(r1, 3);
            r13 = r13 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r15);
        L16:
            r2 = r0.k(r1, 2);
            r13 = r13 | 4;
            goto L6
        L17:
            r9 = r0.g(r1, 1);
            r13 = r13 | 2;
            goto L6
        L21:
            r21 = r2;
            r22 = r8;
            r19 = r9;
            r17 = r11;
            r16 = r13;
            goto L22
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            d0.b(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, r1, z1.a, r1};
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
            b(r1, (d0) r2);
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

        @NotNull
        private String c;
        private long d;

        @Nullable
        private d0 e;

        public b() {
            this.c = "";
        }

        @NotNull
        public final d0 a() {
            d0 r0 = this.e;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new d0(this.a, this.b, this.c, this.d);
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
        public final b d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "region");
            this.c = r2;
            return this;
        }

        @NotNull
        public final b e(long r1) {
            this.d = r1;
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
        public final kotlinx.serialization.c<d0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public d0() {
        this(0, 0, null, 0, 15, null);
    }

    @Deprecated
    public /* synthetic */ d0(int r3, @ProtoNumber(number = 1) long r4, @ProtoNumber(number = 2) long r6, @ProtoNumber(number = 3) String r8, @ProtoNumber(number = 4) long r9, u1 r11) {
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
        this.c = "";
    L18:
        if ((r3 & 8) != 0) goto L20;
        this.d = 0;
        return;
    L20:
        this.d = r9;
        return;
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

    public d0(long r2, long r4, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r6, "region");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
    }

    public /* synthetic */ d0(long r7, long r9, String r11, long r12, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r14 & 2) == 0) goto L9;
        long r4 = 0;
    L11:
        if ((r14 & 4) == 0) goto L13;
        r11 = "";
    L13:
        String r16 = r11;
        if ((r14 & 8) == 0) goto L16;
        long r13 = 0;
    L17:
        this(r2, r4, r16, r13);
        return;
    L16:
        r13 = r12;
        goto L17
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    @JvmStatic
    public static final void b(@NotNull d0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.C(r10, 2, r8.c);
    L30:
        if (r9.E(r10, 3) == false) goto L33;
    L31:
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r9.I(r10, 3, r8.d);
        return;
    L38:
        return;
    L33:
        if (r8.d == 0) goto L35;
    L24:
        if (Intrinsics.c(r8.c, "") == false) goto L22;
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
        return r0.b(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(d0.class)), this);
    }
}
