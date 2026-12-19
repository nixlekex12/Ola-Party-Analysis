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
public final class g0 {

    @NotNull
    public static final c Companion = null;
    private final long a;
    private final long b;
    private final long c;
    private final long d;

    @NotNull
    private final byte[] e;

    @NotNull
    private final List<String> f;

    @NotNull
    private final String g;

    @Metadata
    @Deprecated
    public static final class a implements kotlinx.serialization.internal.g0<g0> {

        @NotNull
        public static final a a = null;
        public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

        static {
            a r0 = new a();
            a = r0;
            PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.proto.NotifyProto.GroupNotifyRequest", r0, 7);
            r1.l("logId", true);
            r1.r(new ProtoNumber.Impl(1));
            r1.l("appId", true);
            r1.r(new ProtoNumber.Impl(2));
            r1.l("fromUid", true);
            r1.r(new ProtoNumber.Impl(3));
            r1.l("groupId", true);
            r1.r(new ProtoNumber.Impl(4));
            r1.l(RemoteMessageConst.Notification.CONTENT, true);
            r1.r(new ProtoNumber.Impl(5));
            r1.l("targetUserTags", true);
            r1.r(new ProtoNumber.Impl(6));
            r1.l("uuid", true);
            r1.r(new ProtoNumber.Impl(7));
            b = r1;
        }

        private a() {
        }

        @NotNull
        public g0 a(@NotNull kotlinx.serialization.encoding.e r23) {
            Intrinsics.checkNotNullParameter(r23, "decoder");
            kotlinx.serialization.descriptors.f r1 = getDescriptor();
            kotlinx.serialization.encoding.c r0 = r23.b(r1);
            int r3 = 6;
            String r8 = null;
            if (r0.m() == false) goto L5;
            long r11 = r0.g(r1, 0);
            long r9 = r0.g(r1, 1);
            long r13 = r0.g(r1, 2);
            long r15 = r0.g(r1, 3);
            Object r2 = r0.z(r1, 4, kotlinx.serialization.internal.k.c, null);
            Object r4 = r0.z(r1, 5, new kotlinx.serialization.internal.f(z1.a), null);
            long r7 = r9;
            long r5 = r11;
            long r10 = r13;
            long r19 = r15;
            String r16 = r0.k(r1, 6);
            Object r12 = r4;
            int r6 = 127;
        L22:
            r0.c(r1);
            return new g0(r6, r5, r7, r10, r19, (byte[]) r2, (List) r12, r16, null);
        L5:
            long r14 = 0;
            long r17 = 0;
            long r18 = 0;
            r19 = 0;
            int r20 = 0;
            boolean r21 = true;
            Object r110 = null;
            r12 = null;
        L6:
            if (r21 == false) goto L21;
            int r22 = r0.S(r1);
            switch(r22) {
                case -1: goto L20;
                case 0: goto L17;
                case 1: goto L16;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L13;
                case 5: goto L12;
                case 6: goto L11;
                default: goto L10;
            };
        L10:
            throw new UnknownFieldException(r22);
        L20:
            r3 = 6;
            r21 = false;
            goto L6
        L11:
            r8 = r0.k(r1, r3);
            r20 = r20 | 64;
            goto L6
        L12:
            r12 = r0.z(r1, 5, new kotlinx.serialization.internal.f(z1.a), r12);
            r20 = r20 | 32;
        L18:
            r3 = 6;
            goto L6
        L13:
            r110 = r0.z(r1, 4, kotlinx.serialization.internal.k.c, r110);
            r20 = r20 | 16;
            goto L18
        L14:
            r19 = r0.g(r1, 3);
            r20 = r20 | 8;
            goto L18
        L15:
            r18 = r0.g(r1, 2);
            r20 = r20 | 4;
            goto L18
        L16:
            r14 = r0.g(r1, 1);
            r20 = r20 | 2;
            goto L18
        L17:
            r17 = r0.g(r1, 0);
            r20 = r20 | 1;
            goto L18
        L21:
            r6 = r20;
            r2 = r110;
            r5 = r17;
            r10 = r18;
            r16 = r8;
            r7 = r14;
            goto L22
        }

        public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull g0 r3) {
            Intrinsics.checkNotNullParameter(r2, "encoder");
            Intrinsics.checkNotNullParameter(r3, "value");
            kotlinx.serialization.descriptors.f r0 = getDescriptor();
            kotlinx.serialization.encoding.d r4 = r2.b(r0);
            g0.e(r3, r4, r0);
            r4.c(r0);
        }

        @Override // kotlinx.serialization.internal.g0
        @NotNull
        public kotlinx.serialization.c<?>[] childSerializers() {
            kotlinx.serialization.internal.z0 r1 = kotlinx.serialization.internal.z0.a;
            z1 r2 = z1.a;
            return new kotlinx.serialization.c[]{r1, r1, r1, r1, kotlinx.serialization.internal.k.c, new kotlinx.serialization.internal.f(r2), r2};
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
            b(r1, (g0) r2);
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
        private byte[] e;

        @NotNull
        private List<String> f;

        @NotNull
        private String g;

        @Nullable
        private g0 h;

        public b() {
            this.e = new byte[0];
            this.f = kotlin.collections.r.m();
            this.g = "";
        }

        @NotNull
        public final g0 a() {
            g0 r0 = this.h;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return new g0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }

        @NotNull
        public final b b(@NotNull byte[] r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            kotlinx.serialization.protobuf.a.C2804a r0 = kotlinx.serialization.protobuf.a.c;
            this.h = (g0) r0.e(kotlinx.serialization.h.b(r0.a(), kotlin.jvm.internal.z.m(g0.class)), r4);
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

        @JvmStatic
        @NotNull
        public final b a() {
            return new b();
        }

        @NotNull
        public final kotlinx.serialization.c<g0> serializer() {
            return a.a;
        }
    }

    static {
        Companion = new c(null);
    }

    public g0() {
        this(0, 0, 0, 0, null, null, null, 127, null);
    }

    @Deprecated
    public /* synthetic */ g0(int r9, @ProtoNumber(number = 1) long r10, @ProtoNumber(number = 2) long r12, @ProtoNumber(number = 3) long r14, @ProtoNumber(number = 4) long r16, @ProtoNumber(number = 5) byte[] r18, @ProtoNumber(number = 6) List r19, @ProtoNumber(number = 7) String r20, u1 r21) {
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
        this.e = new byte[0];
    L26:
        if ((r9 & 32) != 0) goto L28;
        List r2 = kotlin.collections.r.m();
    L29:
        this.f = r2;
        if ((r9 & 64) != 0) goto L32;
        String r1 = "";
    L33:
        this.g = r1;
        return;
    L32:
        r1 = r20;
        goto L33
    L28:
        r2 = r19;
        goto L29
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

    public g0(long r2, long r4, long r6, long r8, @NotNull byte[] r10, @NotNull List<String> r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r11, "targetUserTags");
        Intrinsics.checkNotNullParameter(r12, "uuid");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r8;
        this.e = r10;
        this.f = r11;
        this.g = r12;
    }

    public /* synthetic */ g0(long r12, long r14, long r16, long r18, byte[] r20, List r21, String r22, int r23, DefaultConstructorMarker r24) {
        long r1 = 0;
        if ((r23 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r23 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r23 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r23 & 8) != 0) goto L19;
        r1 = r18;
    L19:
        if ((r23 & 16) == 0) goto L21;
        byte[] r0 = new byte[0];
    L23:
        if ((r23 & 32) == 0) goto L25;
        List r9 = kotlin.collections.r.m();
    L27:
        if ((r23 & 64) == 0) goto L29;
        String r10 = "";
    L30:
        this(r3, r5, r7, r1, r0, r9, r10);
        return;
    L29:
        r10 = r22;
        goto L30
    L25:
        r9 = r21;
        goto L27
    L21:
        r0 = r20;
        goto L23
    L13:
        r7 = r16;
        goto L15
    L9:
        r5 = r14;
        goto L11
    L5:
        r3 = r12;
        goto L7
    }

    @JvmStatic
    public static final void e(@NotNull g0 r8, @NotNull kotlinx.serialization.encoding.d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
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
        r9.h0(r10, 4, kotlinx.serialization.internal.k.c, r8.e);
    L48:
        if (r9.E(r10, 5) == false) goto L51;
    L49:
        boolean r6 = true;
    L54:
        if (r6 == false) goto L57;
        r9.h0(r10, 5, new kotlinx.serialization.internal.f(z1.a), r8.f);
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
        if (Intrinsics.c(r8.f, kotlin.collections.r.m()) == false) goto L49;
        r6 = false;
        goto L54
    L42:
        if (Intrinsics.c(r8.e, new byte[0]) == false) goto L40;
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
        return this.e;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.g;
    }
}
