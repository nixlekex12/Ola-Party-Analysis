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
public final class e0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;
    private final int d;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<e0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.MsgProto.GetQueueConfigResponse", r0, 4);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("queueCount", true);
            r1.r(new ProtoNumber.Impl(4));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public e0 a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            if (r0.m() == false) goto L5;
            long r6 = r0.g(r1, 0);
            int r2 = r0.h(r1, 1);
            String r4 = r0.k(r1, 2);
            int r17 = r2;
            int r19 = r0.h(r1, 3);
            String r18 = r4;
            long r15 = r6;
            int r14 = 15;
        L21:
            r0.c(r1);
            return new e0(r14, r15, r17, r18, r19, null);
        L5:
            long r10 = 0;
            int r7 = 0;
            int r9 = 0;
            boolean r12 = true;
            String r8 = null;
            int r3 = 0;
        L6:
            if (r12 == false) goto L20;
            int r13 = r0.S(r1);
            if (r13 != (-1)) goto L9;
            r12 = false;
            goto L6
        L9:
            if (r13 != 0) goto L10;
            r10 = r0.g(r1, 0);
            r9 = r9 | 1;
            goto L6
        L10:
            if (r13 != 1) goto L11;
            r3 = r0.h(r1, 1);
            r9 = r9 | 2;
            goto L6
        L11:
            if (r13 != 2) goto L12;
            r8 = r0.k(r1, 2);
            r9 = r9 | 4;
            goto L6
        L12:
            if (r13 != 3) goto L15;
            r7 = r0.h(r1, 3);
            r9 = r9 | 8;
            goto L6
        L15:
            throw new UnknownFieldException(r13);
        L20:
            r17 = r3;
            r19 = r7;
            r18 = r8;
            r14 = r9;
            r15 = r10;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull e0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            e0.d(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.p0 r1 = kotlinx.serialization.internal.p0.a;
            return new kotlinx.serialization.c[]{kotlinx.serialization.internal.z0.a, r1, z1.a, r1};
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
            b(r1, (e0) r2);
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
        private int d;

        @Nullable
        private e0 e;

        public b() {
            this.c = "";
        }

        @NotNull
        public final e0 a() {
            e0 r0 = this.e;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new e0(this.a, this.b, this.c, this.d);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.e = (e0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(e0.class)), r4);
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
        public final kotlinx.serialization.c<e0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public e0() {
        this(0, 0, null, 0, 15, null);
    }

    @Deprecated
    public /* synthetic */ e0(int r2, @ProtoNumber(number = 1) long r3, @ProtoNumber(number = 2) int r5, @ProtoNumber(number = 3) String r6, @ProtoNumber(number = 4) int r7, u1 r8) {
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
        this.d = 0;
        return;
    L19:
        this.d = r7;
        return;
    L15:
        this.c = r6;
        goto L17
    L11:
        this.b = r5;
        goto L13
    }

    public e0(long r2, int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    public /* synthetic */ e0(long r7, int r9, String r10, int r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = 0;
    L5:
        long r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        int r3 = 0;
    L10:
        if ((r12 & 4) == 0) goto L12;
        r10 = "";
    L12:
        String r4 = r10;
        if ((r12 & 8) == 0) goto L15;
        int r5 = 0;
    L16:
        this(r1, r3, r4, r5);
        return;
    L15:
        r5 = r11;
        goto L16
    L8:
        r3 = r9;
        goto L10
    }

    @JvmStatic
    public static final void d(@NotNull e0 r7, @NotNull kotlinx.serialization.encoding.d r8, @NotNull kotlinx.serialization.descriptors.f r9) {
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
        r0 = true;
    L35:
        if (r0 == false) goto L38;
        r8.y(r9, 3, r7.d);
        return;
    L38:
        return;
    L33:
        if (r7.d == 0) goto L35;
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
        return this.d;
    }
}
