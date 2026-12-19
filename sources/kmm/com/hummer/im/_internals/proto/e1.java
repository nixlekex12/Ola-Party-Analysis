package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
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
public final class e1 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;
    private final long d;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<e1> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.UserProto.GetMaxAcquiredGroupSeqIDResponse", r0, 4);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("seqId", true);
            r1.r(new ProtoNumber.Impl(4));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e1 a(@NotNull kotlinx.serialization.encoding.e r24) {
            Intrinsics.checkNotNullParameter(r24, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r24.b(r1);
            if (r0.m() == false) goto L5;
            long r7 = r0.g(r1, 0);
            int r2 = r0.h(r1, 1);
            int r18 = r2;
            String r19 = r0.k(r1, 2);
            long r20 = r0.g(r1, 3);
            long r16 = r7;
            int r15 = 15;
        L21:
            r0.c(r1);
            return new e1(r15, r16, r18, r19, r20, null);
        L5:
            long r9 = 0;
            long r11 = 0;
            int r8 = 0;
            boolean r13 = true;
            String r10 = null;
            int r3 = 0;
        L6:
            if (r13 == false) goto L20;
            int r14 = r0.S(r1);
            if (r14 != (-1)) goto L9;
            r13 = false;
            goto L6
        L9:
            if (r14 != 0) goto L10;
            r11 = r0.g(r1, 0);
            r8 = r8 | 1;
            goto L6
        L10:
            if (r14 != 1) goto L11;
            r3 = r0.h(r1, 1);
            r8 = r8 | 2;
            goto L6
        L11:
            if (r14 != 2) goto L12;
            r10 = r0.k(r1, 2);
            r8 = r8 | 4;
            goto L6
        L12:
            if (r14 != 3) goto L15;
            r9 = r0.g(r1, 3);
            r8 = r8 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r14);
        L20:
            r18 = r3;
            r15 = r8;
            r19 = r10;
            r20 = r9;
            r16 = r11;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e1 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            e1.d(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.p0.a, z1.a, r1};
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
            b(r1, (e1) r2);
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
        private long d;

        @Nullable
        private e1 e;

        public b() {
            this.c = "";
        }

        @NotNull
        public final e1 a() {
            e1 r0 = this.e;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new e1(this.a, this.b, this.c, this.d);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.e = (e1) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(e1.class)), r4);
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
        public final kotlinx.serialization.c<e1> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public e1() {
        this(0, 0, null, 0, 15, null);
    }

    @Deprecated
    public /* synthetic */ e1(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) int r7, @ProtoNumber(number = 3) String r8, @ProtoNumber(number = 4) long r9, u1 r11) {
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
        this.c = "";
    L18:
        if ((r4 & 8) != 0) goto L20;
        this.d = 0;
        return;
    L20:
        this.d = r9;
        return;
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

    public e1(long r2, int r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    public /* synthetic */ e1(long r6, int r8, String r9, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r12 & 2) == 0) goto L9;
        int r14 = 0;
    L11:
        if ((r12 & 4) == 0) goto L13;
        r9 = "";
    L13:
        String r4 = r9;
        if ((r12 & 8) == 0) goto L16;
        long r11 = 0;
    L17:
        this(r2, r14, r4, r11);
        return;
    L16:
        r11 = r10;
        goto L17
    L9:
        r14 = r8;
        goto L11
    L5:
        r2 = r6;
        goto L7
    }

    @JvmStatic
    public static final void d(@NotNull e1 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.y(r10, 1, r8.b);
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

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }
}
