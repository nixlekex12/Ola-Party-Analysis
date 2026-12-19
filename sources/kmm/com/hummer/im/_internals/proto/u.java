package kmm.com.hummer.im._internals.proto;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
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
public final class u {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final Map<String, String> e;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<u> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.ChatProto.P2PChatResponse", r0, 5);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("timestamp", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("scenesExtension", true);
            r1.r(new ProtoNumber.Impl(5));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public u a(@NotNull kotlinx.serialization.encoding.e r27) {
            Intrinsics.checkNotNullParameter(r27, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r27.b(r1);
            String r3 = null;
            int r8 = 1;
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            int r2 = r0.h(r1, 1);
            String r6 = r0.k(r1, 2);
            long r7 = r0.g(r1, 3);
            z1 r11 = z1.a;
            Object r4 = r0.z(r1, 4, new kotlinx.serialization.internal.t0(r11, r11), null);
            int r20 = r2;
            String r21 = r6;
            long r22 = r7;
            long r18 = r9;
            int r17 = 31;
        L25:
            r0.c(r1);
            return new u(r17, r18, r20, r21, r22, (Map) r4, null);
        L5:
            long r12 = 0;
            long r13 = 0;
            int r5 = 0;
            int r10 = 0;
            boolean r15 = true;
            Object r14 = null;
        L6:
            if (r15 == false) goto L24;
            int r16 = r0.S(r1);
            if (r16 != (-1)) goto L9;
            r8 = 1;
            r15 = false;
            goto L6
        L9:
            if (r16 == 0) goto L21;
            if (r16 != r8) goto L12;
            r5 = r0.h(r1, 1);
            r10 = r10 | 2;
        L22:
            r8 = 1;
            goto L6
        L12:
            if (r16 == 2) goto L19;
            if (r16 == 3) goto L18;
            if (r16 != 4) goto L17;
            z1 r19 = z1.a;
            r14 = r0.z(r1, 4, new kotlinx.serialization.internal.t0(r19, r19), r14);
            r10 = r10 | 16;
            goto L22
        L17:
            throw new UnknownFieldException(r16);
        L18:
            r12 = r0.g(r1, 3);
            r10 = r10 | 8;
            goto L22
        L19:
            r3 = r0.k(r1, 2);
            r10 = r10 | 4;
            goto L22
        L21:
            r13 = r0.g(r1, 0);
            r10 = r10 | 1;
            goto L22
        L24:
            r20 = r5;
            r21 = r3;
            r4 = r14;
            r17 = r10;
            r22 = r12;
            r18 = r13;
            goto L25
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull u r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            u.e(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.p0.a, r2, r1, new kotlinx.serialization.internal.t0(r2, r2)};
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
            b(r1, (u) r2);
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

        @NotNull
        private Map<String, String> e;

        @Nullable
        private u f;

        public b() {
            this.c = "";
            this.e = kotlin.collections.j0.h();
        }

        @NotNull
        public final u a() {
            u r0 = this.f;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new u(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.f = (u) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(u.class)), r4);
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
        public final kotlinx.serialization.c<u> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public u() {
        this(0, 0, null, 0, null, 31, null);
    }

    @Deprecated
    public /* synthetic */ u(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) int r7, @ProtoNumber(number = 3) String r8, @ProtoNumber(number = 4) long r9, @ProtoNumber(number = 5) Map r11, u1 r12) {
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
    L22:
        if ((r4 & 16) != 0) goto L24;
        this.e = kotlin.collections.j0.h();
        return;
    L24:
        this.e = r11;
        return;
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

    public u(long r2, int r4, @NotNull String r5, long r6, @NotNull Map<String, String> r8) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r8, "scenesExtension");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r8;
    }

    public /* synthetic */ u(long r6, int r8, String r9, long r10, Map r12, int r13, DefaultConstructorMarker r14) {
        long r0 = 0;
        if ((r13 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r13 & 2) == 0) goto L9;
        int r15 = 0;
    L11:
        if ((r13 & 4) == 0) goto L13;
        r9 = "";
    L13:
        String r4 = r9;
        if ((r13 & 8) != 0) goto L18;
        r0 = r10;
    L18:
        if ((r13 & 16) == 0) goto L20;
        r12 = kotlin.collections.j0.h();
    L20:
        this(r2, r15, r4, r0, r12);
        return;
    L9:
        r15 = r8;
        goto L11
    L5:
        r2 = r6;
        goto L7
    }

    @JvmStatic
    public static final void e(@NotNull u r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        boolean r3 = true;
    L36:
        if (r3 == false) goto L39;
        r9.I(r10, 3, r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        r0 = true;
    L44:
        if (r0 == false) goto L47;
        z1 r4 = z1.a;
        r9.h0(r10, 4, new kotlinx.serialization.internal.t0(r4, r4), r8.e);
        return;
    L47:
        return;
    L42:
        if (Intrinsics.c(r8.e, kotlin.collections.j0.h()) == true) goto L44;
    L33:
        if (r8.d != 0) goto L31;
        r3 = false;
        goto L36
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

    @NotNull
    public final Map<String, String> c() {
        return this.e;
    }

    public final long d() {
        return this.d;
    }
}
