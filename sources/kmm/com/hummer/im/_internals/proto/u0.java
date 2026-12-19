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
public final class u0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final List<ImProto.c> d;
    private final long e;
    private final boolean f;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<u0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.PullProto.PullGroupSysMsgResponse", r0, 6);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("code", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l(RemoteMessageConst.MessageBody.MSG, true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("msgs", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l("maxSeqId", true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("hasMore", true);
            r1.r(new ProtoNumber.Impl(6));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public u0 a(@NotNull kotlinx.serialization.encoding.e r22) {
            Intrinsics.checkNotNullParameter(r22, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r22.b(r1);
            int r3 = 5;
            if (r0.m() == false) goto L5;
            long r9 = r0.g(r1, 0);
            int r2 = r0.h(r1, 1);
            String r7 = r0.k(r1, 2);
            Object r4 = r0.z(r1, 3, new kotlinx.serialization.internal.f(ImProto.c.a.a), null);
            long r5 = r0.g(r1, 4);
            int r14 = r2;
            boolean r19 = r0.d0(r1, 5);
            long r17 = r5;
            String r15 = r7;
            long r12 = r9;
            int r11 = 63;
        L21:
            r0.c(r1);
            return new u0(r11, r12, r14, r15, (List) r4, r17, r19, null);
        L5:
            long r13 = 0;
            long r16 = 0;
            int r6 = 0;
            int r18 = 0;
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
            r8 = r0.d0(r1, r3);
            r18 = r18 | 32;
            goto L6
        L12:
            r13 = r0.g(r1, 4);
            r18 = r18 | 16;
            goto L6
        L13:
            r111 = r0.z(r1, 3, new kotlinx.serialization.internal.f(ImProto.c.a.a), r111);
            r18 = r18 | 8;
        L17:
            r3 = 5;
            goto L6
        L14:
            r10 = r0.k(r1, 2);
            r18 = r18 | 4;
            goto L17
        L15:
            r6 = r0.h(r1, 1);
            r18 = r18 | 2;
            goto L17
        L16:
            r16 = r0.g(r1, 0);
            r18 = r18 | 1;
            goto L17
        L20:
            r19 = r8;
            r4 = r111;
            r17 = r13;
            r11 = r18;
            r12 = r16;
            r14 = r6;
            r15 = r10;
            goto L21
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull u0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            u0.f(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            return new kotlinx.serialization.c[]{r1, kotlinx.serialization.internal.p0.a, z1.a, new kotlinx.serialization.internal.f(ImProto.c.a.a), r1, kotlinx.serialization.internal.i.a};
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
            b(r1, (u0) r2);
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
        private List<ImProto.c> d;
        private long e;
        private boolean f;

        @Nullable
        private u0 g;

        public b() {
            this.c = "";
            this.d = kotlin.collections.r.m();
        }

        @NotNull
        public final u0 a() {
            u0 r0 = this.g;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new u0(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.g = (u0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(u0.class)), r4);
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
        public final kotlinx.serialization.c<u0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public u0() {
        this(0, 0, null, null, 0, false, 63, null);
    }

    @Deprecated
    public /* synthetic */ u0(int r4, @ProtoNumber(number = 1) long r5, @ProtoNumber(number = 2) int r7, @ProtoNumber(number = 3) String r8, @ProtoNumber(number = 4) List r9, @ProtoNumber(number = 5) long r10, @ProtoNumber(number = 6) boolean r12, u1 r13) {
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
        this.d = kotlin.collections.r.m();
    L22:
        if ((r4 & 16) != 0) goto L24;
        this.e = 0;
    L26:
        if ((r4 & 32) != 0) goto L28;
        this.f = false;
        return;
    L28:
        this.f = r12;
        return;
    L24:
        this.e = r10;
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

    public u0(long r2, int r4, @NotNull String r5, @NotNull List<ImProto.c> r6, long r7, boolean r9) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r6, "msgs");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r9;
    }

    public /* synthetic */ u0(long r10, int r12, String r13, List r14, long r15, boolean r17, int r18, DefaultConstructorMarker r19) {
        long r1 = 0;
        if ((r18 & 1) == 0) goto L5;
        long r3 = 0;
    L6:
        boolean r5 = false;
        if ((r18 & 2) == 0) goto L9;
        int r0 = 0;
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r6 = "";
    L15:
        if ((r18 & 8) == 0) goto L17;
        List r7 = kotlin.collections.r.m();
    L19:
        if ((r18 & 16) != 0) goto L23;
        r1 = r15;
    L23:
        if ((r18 & 32) != 0) goto L26;
        r5 = r17;
    L26:
        this(r3, r0, r6, r7, r1, r5);
        return;
    L17:
        r7 = r14;
        goto L19
    L13:
        r6 = r13;
        goto L15
    L9:
        r0 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L6
    }

    @JvmStatic
    public static final void f(@NotNull u0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        boolean r6 = true;
    L36:
        if (r6 == false) goto L39;
        r9.h0(r10, 3, new kotlinx.serialization.internal.f(ImProto.c.a.a), r8.d);
    L39:
        if (r9.E(r10, 4) == false) goto L42;
    L40:
        boolean r3 = true;
    L45:
        if (r3 == false) goto L48;
        r9.I(r10, 4, r8.e);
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
        if (r8.e != 0) goto L40;
        r3 = false;
        goto L45
    L33:
        if (Intrinsics.c(r8.d, kotlin.collections.r.m()) == false) goto L31;
        r6 = false;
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

    public final boolean b() {
        return this.f;
    }

    public final long c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final List<ImProto.c> e() {
        return this.d;
    }
}
